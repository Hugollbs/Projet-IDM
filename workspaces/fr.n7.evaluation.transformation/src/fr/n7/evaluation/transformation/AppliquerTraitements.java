package fr.n7.evaluation.transformation;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import fr.n7.evaluation.grille.GrillePackage;
import fr.n7.evaluation.matiere.Groupe;
import fr.n7.evaluation.matiere.Matiere;
import fr.n7.evaluation.matiere.MatierePackage;
import fr.n7.evaluation.matiere.MetaDonnee;
import fr.n7.evaluation.notation.NotationPackage;
import fr.n7.evaluation.resultats.Absence;
import fr.n7.evaluation.resultats.Note;
import fr.n7.evaluation.resultats.OrigineNote;
import fr.n7.evaluation.resultats.Releve;
import fr.n7.evaluation.resultats.ResultatEtudiant;
import fr.n7.evaluation.resultats.ResultatsFactory;
import fr.n7.evaluation.resultats.ResultatsPackage;
import fr.n7.evaluation.resultats.Statistiques;
import fr.n7.evaluation.resultats.Traitement;
import fr.n7.evaluation.resultats.validation.ResultatsValidator;
import fr.n7.evaluation.validation.ValidationResult;

public class AppliquerTraitements {

    public static void main(String[] args) throws Exception {
        File entree = new File(args[0]);
        File sortie = new File(args.length > 1 ? args[1] : args[0]);

        MatierePackage.eINSTANCE.eClass();
        GrillePackage.eINSTANCE.eClass();
        NotationPackage.eINSTANCE.eClass();
        ResultatsPackage.eINSTANCE.eClass();

        ResourceSet resSet = new ResourceSetImpl();
        resSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("*", new XMIResourceFactoryImpl());
        Resource source = resSet.getResource(URI.createFileURI(entree.getAbsolutePath()), true);
        EcoreUtil.resolveAll(resSet);
        Releve releve = (Releve) source.getContents().get(0);

        int appliques;
        try {
            appliques = appliquer(releve);
        } catch (RuntimeException e) {
            System.out.println("Traitement impossible : " + e.getMessage());
            return;
        }

        Resource resultat = source;
        if (!sortie.equals(entree)) {
            resultat = resSet.createResource(URI.createFileURI(sortie.getAbsolutePath()));
            resultat.getContents().add(releve);
        }
        Map<String, Object> options = new HashMap<>();
        options.put(XMLResource.OPTION_ENCODING, "UTF-8");
        resultat.save(options);
        System.out.println(appliques + " traitement(s) appliqué(s), relevé écrit dans " + sortie.getAbsolutePath());

        List<ValidationResult.ValidationError> erreurs = new ResultatsValidator().validate(resultat).getErrors();
        for (ValidationResult.ValidationError err : erreurs) System.out.println(" - " + err.message);
        if (erreurs.isEmpty()) System.out.println("Validation du relevé réussie ");
    }

    public static int appliquer(Releve releve) {
        Matiere matiere = (Matiere) releve.getEpreuve().eContainer();
        int appliques = 0;
        for (Traitement t : releve.getTraitements()) {
            if (dejaApplique(releve, t)) continue;
            try {
                Langage.Formule formule = Langage.formule(t.getFormule());
                Langage.Condition condition = Langage.condition(t.getCondition());
                List<ResultatEtudiant> presents = new ArrayList<>();
                for (ResultatEtudiant r : releve.getResultats()) {
                    if (r.getAbsence() == Absence.AUCUNE && !r.getNotes().isEmpty()) presents.add(r);
                }
                Statistiques globales = CalculStatistiques.calculer(valeurs(presents));
                List<Contexte> concernes = new ArrayList<>();
                List<ResultatEtudiant> resultats = new ArrayList<>();
                for (ResultatEtudiant r : presents) {
                    Contexte c = new Contexte(r, matiere, globales);
                    if (condition.evaluer(c)) {
                        concernes.add(c);
                        resultats.add(r);
                    }
                }
                Statistiques sous = CalculStatistiques.calculer(valeurs(resultats));
                for (Contexte c : concernes) {
                    c.sous = sous;
                    double v = formule.evaluer(c);
                    if (Double.isNaN(v) || Double.isInfinite(v)) throw new Langage.ErreurLangage("résultat invalide");
                    Note nouvelle = ResultatsFactory.eINSTANCE.createNote();
                    nouvelle.setValeur(Math.round(Math.max(v, 0) * 1000.0) / 1000.0);
                    nouvelle.setOrigine(OrigineNote.TRAITEMENT);
                    nouvelle.setPrecedente(derniere(c.resultat));
                    nouvelle.setTraitement(t);
                    c.resultat.getNotes().add(nouvelle);
                }
                System.out.println(t.getNom() + " : " + concernes.size() + " note(s) sur " + presents.size());
                appliques++;
            } catch (RuntimeException e) {
                throw new IllegalArgumentException(t.getNom() + " : " + e.getMessage(), e);
            }
        }
        return appliques;
    }

    private static boolean dejaApplique(Releve releve, Traitement t) {
        for (ResultatEtudiant r : releve.getResultats()) {
            for (Note n : r.getNotes()) {
                if (n.getTraitement() == t) return true;
            }
        }
        return false;
    }

    private static Note derniere(ResultatEtudiant r) {
        return r.getNotes().get(r.getNotes().size() - 1);
    }

    private static List<Double> valeurs(List<ResultatEtudiant> resultats) {
        List<Double> valeurs = new ArrayList<>();
        for (ResultatEtudiant r : resultats) valeurs.add(derniere(r).getValeur());
        return valeurs;
    }

    private static class Contexte implements Langage.Contexte {
        final ResultatEtudiant resultat;
        final Matiere matiere;
        final Statistiques globales;
        Statistiques sous;

        Contexte(ResultatEtudiant resultat, Matiere matiere, Statistiques globales) {
            this.resultat = resultat;
            this.matiere = matiere;
            this.globales = globales;
        }

        @Override
        public double variable(String nom) {
            switch (nom.toLowerCase()) {
                case "note": return derniere(resultat).getValeur();
                case "moyenneglobale": return globales.getMoyenne();
                case "moyenne": return sous().getMoyenne();
                case "ecarttype": return sous().getEcartType();
                case "minimum": return sous().getMinimum();
                case "maximum": return sous().getMaximum();
                default: throw new Langage.ErreurLangage("variable inconnue : " + nom);
            }
        }

        private Statistiques sous() {
            if (sous == null) throw new Langage.ErreurLangage("statistique inutilisable dans une condition");
            return sous;
        }

        @Override
        public boolean dansGroupe(String nom) {
            return dans(matiere.getGroupes(), nom);
        }

        private boolean dans(List<Groupe> groupes, String nom) {
            for (Groupe g : groupes) {
                if (g.getNom().trim().equalsIgnoreCase(nom) && contient(g)) return true;
                if (dans(g.getSousGroupes(), nom)) return true;
            }
            return false;
        }

        private boolean contient(Groupe g) {
            if (g.getEtudiants().contains(resultat.getEtudiant())) return true;
            for (Groupe sg : g.getSousGroupes()) {
                if (contient(sg)) return true;
            }
            return false;
        }

        @Override
        public String metaDonnee(String cle) {
            for (MetaDonnee m : resultat.getEtudiant().getMetaDonnees()) {
                if (cle.equalsIgnoreCase(m.getCle())) return m.getValeur();
            }
            return null;
        }
    }
}
