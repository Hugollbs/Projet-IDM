package fr.n7.evaluation.vue.validation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.eclipse.emf.common.util.BasicDiagnostic;
import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.TreeIterator;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EValidator;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.util.EcoreUtil;

import fr.n7.evaluation.matiere.Groupe;
import fr.n7.evaluation.matiere.Matiere;
import fr.n7.evaluation.resultats.Note;
import fr.n7.evaluation.resultats.Releve;
import fr.n7.evaluation.resultats.ResultatEtudiant;
import fr.n7.evaluation.validation.ValidationResult;
import fr.n7.evaluation.vue.ColonneExport;
import fr.n7.evaluation.vue.FormatExport;
import fr.n7.evaluation.vue.Graphique;
import fr.n7.evaluation.vue.Histogramme;
import fr.n7.evaluation.vue.MiseEnEvidence;
import fr.n7.evaluation.vue.Requete;
import fr.n7.evaluation.vue.RequeteComposee;
import fr.n7.evaluation.vue.RequeteEcartMoyenne;
import fr.n7.evaluation.vue.RequeteGroupe;
import fr.n7.evaluation.vue.RequeteSeuil;
import fr.n7.evaluation.vue.Secteurs;
import fr.n7.evaluation.vue.TypeColonne;
import fr.n7.evaluation.vue.Vue;
import fr.n7.evaluation.vue.util.VueSwitch;

public class VueValidator implements EValidator {
    private ValidationResult result;

    private final VueSwitch<Boolean> vueSwitch = new VueSwitch<Boolean>() {
        @Override public Boolean caseVue(Vue v) { return checkVue(v); }
        @Override public Boolean caseRequete(Requete r) { return checkRequete(r); }
        @Override public Boolean caseRequeteSeuil(RequeteSeuil r) { checkRequete(r); return checkRequeteSeuil(r); }
        @Override public Boolean caseRequeteEcartMoyenne(RequeteEcartMoyenne r) { checkRequete(r); return checkRequeteEcartMoyenne(r); }
        @Override public Boolean caseRequeteGroupe(RequeteGroupe r) { checkRequete(r); return checkRequeteGroupe(r); }
        @Override public Boolean caseRequeteComposee(RequeteComposee r) { checkRequete(r); return checkRequeteComposee(r); }
        @Override public Boolean caseMiseEnEvidence(MiseEnEvidence m) { return checkMiseEnEvidence(m); }
        @Override public Boolean caseHistogramme(Histogramme h) { checkGraphique(h); return checkHistogramme(h); }
        @Override public Boolean caseSecteurs(Secteurs s) { checkGraphique(s); return checkSecteurs(s); }
        @Override public Boolean caseFormatExport(FormatExport f) { return checkFormatExport(f); }
        @Override public Boolean caseColonneExport(ColonneExport c) { return checkColonneExport(c); }
    };


    @Override
    public boolean validate(EObject eObject, DiagnosticChain diagnostics, Map<Object, Object> context) {
        ValidationResult res = validate(eObject);
        if (!res.isValid() && diagnostics != null) {
            for (ValidationResult.ValidationError err : res.getErrors()) {
                diagnostics.add(new BasicDiagnostic(Diagnostic.ERROR, "vue", 0, err.message, new Object[] { err.object }));
            }
        }
        return res.isValid();
    }

    @Override
    public boolean validate(EClass eClass, EObject eObject, DiagnosticChain diagnostics, Map<Object, Object> context) {
        return validate(eObject, diagnostics, context);
    }

    @Override
    public boolean validate(EDataType eDataType, Object value, DiagnosticChain diagnostics, Map<Object, Object> context) {
        return true;
    }


    /** valide tous les éléments d'une ressource. */
    public ValidationResult validate(Resource resource) {
        this.result = new ValidationResult();
        for (EObject root : resource.getContents()) {
            visit(root);
        }
        return this.result;
    }

    /** valide un objet et tout ce qu'il contient. */
    public ValidationResult validate(EObject root) {
        this.result = new ValidationResult();
        visit(root);
        return this.result;
    }

    private void visit(EObject root) {
        vueSwitch.doSwitch(root);
        for (TreeIterator<EObject> it = root.eAllContents(); it.hasNext();) {
            vueSwitch.doSwitch(it.next());
        }
    }


    private static boolean nonVide(String s) {
        return s != null && s.trim().length() > 0;
    }

    private static boolean toutesDistinctes(Collection<?> valeurs) {
        Set<Object> vus = new HashSet<>();
        for (Object v : valeurs) {
            if (!vus.add(v)) return false;
        }
        return true;
    }

    private static Vue vueDe(EObject o) {
        EObject c = o;
        while (c != null && !(c instanceof Vue)) c = c.eContainer();
        return (Vue) c;
    }

    /** note maximale de la grille utilisée par les notations du relevé */
    private static double noteMax(Vue v) {
        Releve releve = v == null ? null : v.getReleve();
        if (releve != null && !releve.eIsProxy()) {
            for (ResultatEtudiant r : releve.getResultats()) {
                for (Note n : r.getNotes()) {
                    if (n.getNotation() != null && n.getNotation().getGrille() != null
                            && n.getNotation().getGrille().getNoteMax() > 0) {
                        return n.getNotation().getGrille().getNoteMax();
                    }
                }
            }
        }
        return 20.0;
    }


    private Boolean checkVue(Vue v) {
        // une vue doit avoir un nom
        result.recordIfFailed(nonVide(v.getNom()), v,
                "La vue doit avoir un nom");
        // une vue doit avoir un relevé 
        result.recordIfFailed(v.getReleve() != null && !v.getReleve().eIsProxy(), v,
                "La vue " + v.getNom() + "n'a pas de relevé");
        // noms différents entre les requêtes d'une même vue 
        List<String> noms = new ArrayList<>();
        for (Requete r : v.getRequetes()) if (nonVide(r.getNom())) noms.add(r.getNom());
        result.recordIfFailed(toutesDistinctes(noms), v,
                "Les noms des requêtes de la vue " + v.getNom() + " doivent être différents");
        //une seule couleure par requêtes
        List<Requete> misesEnEvidence = new ArrayList<>();
        for (MiseEnEvidence m : v.getMiseEnEvidence()) if (m.getRequete() != null) misesEnEvidence.add(m.getRequete());
        result.recordIfFailed(toutesDistinctes(misesEnEvidence), v,
                "Une requête ne peut être mise en évidence qu'avec une seule couleur");
        // Deux sorties  écrivent dans des fichiers différents
        List<String> fichiers = new ArrayList<>();
        for (Graphique g : v.getGraphiques()) if (nonVide(g.getFichierSortie())) fichiers.add(g.getFichierSortie());
        for (FormatExport f : v.getFormatsExport()) if (nonVide(f.getFichierSortie())) fichiers.add(f.getFichierSortie());
        result.recordIfFailed(toutesDistinctes(fichiers), v,
                "Deux exports de la vue " + v.getNom() + " écrivent dans le même fichier");
        return true;
    }

    private Boolean checkRequete(Requete r) {
        // uen requête àf orcément un nom
        result.recordIfFailed(nonVide(r.getNom()), r,
                "Une requête doit avoir un nom");
        return true;
    }

    private Boolean checkRequeteSeuil(RequeteSeuil r) {
        // un seuil d'une requête doit être entre 0 et max
        double max = noteMax(vueDe(r));
        result.recordIfFailed(r.getSeuil() >= 0 && r.getSeuil() <= max, r,
                "Le seuil de la requête " + r.getNom() + " doit être compris entre 0 et " + max);
        return true;
    }

    private Boolean checkRequeteEcartMoyenne(RequeteEcartMoyenne r) {
        // L'écart à la moyenne est positif
        result.recordIfFailed(r.getMultipleEcartType() > 0, r,
                "l'écart type de la requête " + r.getNom() + " doit être strictement positif");
        return true;
    }

    private Boolean checkRequeteGroupe(RequeteGroupe r) {
        // le groupe doit exister et être dans la matière du relevé
        Groupe g = r.getGroupe();
        result.recordIfFailed(g != null && !g.eIsProxy(), r,
                r.getNom() + " n'a pas de groupe");
        Vue v = vueDe(r);
        if (g != null && !g.eIsProxy() && v != null && v.getReleve() != null && v.getReleve().getEpreuve() != null) {
            EObject matiereReleve = EcoreUtil.getRootContainer(v.getReleve().getEpreuve());
            EObject matiereGroupe = EcoreUtil.getRootContainer(g);
            result.recordIfFailed(!(matiereReleve instanceof Matiere) || matiereReleve == matiereGroupe, r,
                    "Le groupe " + g.getNom() + " de la requête " + r.getNom() + "appartient à un autre relevé");
        }
        return true;
    }

    private Boolean checkRequeteComposee(RequeteComposee r) {
        // une requête composée doit avoir au moins deux requêtes
        result.recordIfFailed(r.getOperandes().size() >= 2, r,
                "La requête composée " + r.getNom() + " doit avoir au moins deux opérandes");
        // une requête composée ne doit pas dépendre d'elle même
        result.recordIfFailed(!atteint(r, r, new HashSet<>()), r,
                "La requête composée " + r.getNom() + " dépend d'elle-même");
        return true;
    }

    /** vrai si on retrouve cible en parcourant les opérandes de depart */
    private static boolean atteint(RequeteComposee depart, Requete cible, Set<Requete> vues) {
        for (Requete o : depart.getOperandes()) {
            if (o == cible) return true;
            if (o instanceof RequeteComposee && vues.add(o) && atteint((RequeteComposee) o, cible, vues)) return true;
        }
        return false;
    }

    private Boolean checkMiseEnEvidence(MiseEnEvidence m) {
        // une mise en évidence doit avoir une requête et une couleur
        result.recordIfFailed(m.getRequete() != null, m,
                "Une mise en évidence doit référencer une requête");
        result.recordIfFailed(m.getCouleur() != null, m,
                "Une mise en évidence doit avoir une couleur");
        return true;
    }

    private void checkGraphique(Graphique g) {
        // un graphique doit avoir un titre et un fichier svg
        result.recordIfFailed(nonVide(g.getTitre()), g,
                "Un graphique doit avoir un titre");
        result.recordIfFailed(nonVide(g.getFichierSortie()) && g.getFichierSortie().endsWith(".svg"), g,
                "Le fichier de sortie du graphique " + g.getTitre() + " doit être un fichier .svg");
    }

    private Boolean checkHistogramme(Histogramme h) {
        // la largeur des intervalles doit être entre 0 et max
        double max = noteMax(vueDe(h));
        result.recordIfFailed(h.getLargeurIntervalle() > 0 && h.getLargeurIntervalle() <= max, h,
                "La largeur d'intervalle de l'histogramme " + h.getTitre() + " doit être dans ]0, " + max + "]");
        return true;
    }

    private Boolean checkSecteurs(Secteurs s) {
        // le seuil de réussite doit être entre 0 et max
        double max = noteMax(vueDe(s));
        result.recordIfFailed(s.getSeuilReussite() >= 0 && s.getSeuilReussite() <= max, s,
                "Le seuil de réussite du diagramme " + s.getTitre() + " doit être compris entre 0 et " + max);
        return true;
    }

    private Boolean checkFormatExport(FormatExport f) {
        // un format doit avoir un nom, un fichier, un séparateur et au moins une colonne
        result.recordIfFailed(nonVide(f.getNom()), f,
                "Un format d'export doit avoir un nom");
        result.recordIfFailed(nonVide(f.getFichierSortie()), f,
                "Le format d'export " + f.getNom() + " doit avoir un fichier de sortie");
        result.recordIfFailed(f.getSeparateur() != null && f.getSeparateur().length() > 0, f,
                "Le format d'export " + f.getNom() + " doit avoir un séparateur");
        result.recordIfFailed(!f.getColonnes().isEmpty(), f,
                "Le format d'export " + f.getNom() + " doit avoir au moins une colonne");
        // avec un en-tête les colonnes doivent avoir des titres différents
        if (f.isEnTete()) {
            List<String> titres = new ArrayList<>();
            for (ColonneExport c : f.getColonnes()) if (nonVide(c.getEnTete())) titres.add(c.getEnTete());
            result.recordIfFailed(toutesDistinctes(titres), f,
                    "Les en-têtes des colonnes du format " + f.getNom() + " doivent être distincts");
        }
        return true;
    }

    private Boolean checkColonneExport(ColonneExport c) {
        FormatExport f = (FormatExport) c.eContainer();
        // avec un en-tête chaque colonne doit avoir un titre
        result.recordIfFailed(f == null || !f.isEnTete() || nonVide(c.getEnTete()), c,
                "Une colonne du format " + (f == null ? "" : f.getNom()) + " doit avoir un en-tête");
        // une colonne constante ou méta-donnée doit avoir une valeur
        if (c.getType() == TypeColonne.CONSTANTE || c.getType() == TypeColonne.META_DONNEE) {
            result.recordIfFailed(nonVide(c.getValeur()), c,
                    "La colonne " + c.getEnTete() + " de type " + c.getType().getLiteral() + " doit avoir une valeur");
        }
        // une constante ne doit pas contenir le séparateur
        if (c.getType() == TypeColonne.CONSTANTE && f != null && nonVide(c.getValeur()) && f.getSeparateur() != null
                && f.getSeparateur().length() > 0) {
            result.recordIfFailed(!c.getValeur().contains(f.getSeparateur()), c,
                    "La constante de la colonne " + c.getEnTete() + " contient le séparateur");
        }
        return true;
    }
}
