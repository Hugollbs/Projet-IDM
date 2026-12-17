package fr.n7.evaluation.validation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.eclipse.emf.common.util.BasicDiagnostic;
import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.EList;
import org.eclipse.emf.common.util.TreeIterator;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EValidator;
import org.eclipse.emf.ecore.resource.Resource;

import fr.n7.evaluation.grille.Critere;
import fr.n7.evaluation.grille.Echelle;
import fr.n7.evaluation.grille.EchelleBooleenne;
import fr.n7.evaluation.grille.EchelleEnumeree;
import fr.n7.evaluation.grille.EchelleIntervalle;
import fr.n7.evaluation.grille.Niveau;
import fr.n7.evaluation.grille.Rubrique;
import fr.n7.evaluation.grille.util.GrilleSwitch;
import fr.n7.evaluation.matiere.Elements;
import fr.n7.evaluation.matiere.Epreuve;
import fr.n7.evaluation.matiere.Etudiant;
import fr.n7.evaluation.matiere.Groupe;
import fr.n7.evaluation.matiere.Intervenant;
import fr.n7.evaluation.matiere.Matiere;
import fr.n7.evaluation.matiere.MetaDonnee;
import fr.n7.evaluation.matiere.Personne;
import fr.n7.evaluation.matiere.util.MatiereSwitch;
import fr.n7.evaluation.notation.EvaluationCritere;
import fr.n7.evaluation.notation.Notation;
import fr.n7.evaluation.notation.Origine;
import fr.n7.evaluation.notation.util.NotationSwitch;

/**
 * Validateur Java des contraintes des trois méta-modèles (matière, grille, notation)
 */
public class EvaluationValidator implements EValidator {
    private ValidationResult result;

    private final MatiereSwitch<Boolean> matiereSwitch = new MatiereSwitch<Boolean>() {
        @Override public Boolean caseMetaDonnee(MetaDonnee md) { return checkMetaDonnee(md); }
        @Override public Boolean caseMatiere(Matiere m) { return checkMatiere(m); }
        @Override public Boolean caseEtudiant(Etudiant e) { checkPersonne(e); return checkEtudiant(e); }
        @Override public Boolean caseIntervenant(Intervenant i) { checkPersonne(i); return true; }
        @Override public Boolean caseGroupe(Groupe g) { return checkGroupe(g); }
        @Override public Boolean caseEpreuve(Epreuve e) { return checkEpreuve(e); }
    };

    private final GrilleSwitch<Boolean> grilleSwitch = new GrilleSwitch<Boolean>() {
        @Override public Boolean caseRubrique(Rubrique r) { return checkRubrique(r); }
        @Override public Boolean caseCritere(Critere c) { return checkCritere(c); }
        @Override public Boolean caseEchelleIntervalle(EchelleIntervalle e) { return checkEchelleIntervalle(e); }
    };

    private final NotationSwitch<Boolean> notationSwitch = new NotationSwitch<Boolean>() {
        @Override public Boolean caseNotation(Notation n) { return checkNotation(n); }
        @Override public Boolean caseEvaluationCritere(EvaluationCritere e) { return checkEvaluationCritere(e); }
    };


    @Override
    public boolean validate(EObject eObject, DiagnosticChain diagnostics, Map<Object, Object> context) {
        ValidationResult res = validate(eObject);
        if (!res.isValid() && diagnostics != null) {
            for (ValidationResult.ValidationError err : res.getErrors()) {
                diagnostics.add(new BasicDiagnostic(Diagnostic.ERROR, "evaluation", 0, err.message, new Object[] { err.object }));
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


    /** Valide tous les éléments d'une ressource. */
    public ValidationResult validate(Resource resource) {
        this.result = new ValidationResult();
        for (EObject root : resource.getContents()) {
            visit(root);
        }
        return this.result;
    }

    /** Valide un objet et tout ce qu'il contient. */
    public ValidationResult validate(EObject root) {
        this.result = new ValidationResult();
        visit(root);
        return this.result;
    }

    private void visit(EObject root) {
        dispatch(root);
        for (TreeIterator<EObject> it = root.eAllContents(); it.hasNext();) {
            dispatch(it.next());
        }
    }

    private void dispatch(EObject obj) {

        if (obj instanceof Elements) {
            checkElements((Elements) obj);
        }
        matiereSwitch.doSwitch(obj);
        grilleSwitch.doSwitch(obj);
        notationSwitch.doSwitch(obj);
    }


    private static boolean nonVide(String s) {
        return s != null && s.length() > 0;
    }

    private static boolean toutesDistinctes(Collection<?> valeurs) {
        Set<Object> vus = new HashSet<>();
        for (Object v : valeurs) {
            if (!vus.add(v)) return false;
        }
        return true;
    }

    //  Matiere.ocl

    private void checkElements(Elements e) {
        // Dans un même élément, une clé de méta-donnée ne peut apparaître qu'une fois
        List<String> cles = new ArrayList<>();
        for (MetaDonnee md : e.getMetaDonnees()) cles.add(md.getCle());
        result.recordIfFailed(toutesDistinctes(cles), e, "Une clé de méta-donnée apparaît plusieurs fois ");
    }

    private Boolean checkMetaDonnee(MetaDonnee md) {
        // Une méta-donnée doit avoir une clé non vide
        // inv cleValide
        result.recordIfFailed(nonVide(md.getCle()), md, "Méta-donnée sans clé ");
        return true;
    }

    private Boolean checkMatiere(Matiere m) {
        // Le nom de la matière ne doit pas être vide
        // inv nomValide
        result.recordIfFailed(nonVide(m.getNom()), m, "La matière doit avoir un nom ");

        // Deux épreuves d'une même matière ne peuvent pas porter le même nom
        // inv nomsEpreuvesUniques
        List<String> nomsEpreuves = new ArrayList<>();
        for (Epreuve ep : m.getEpreuves()) nomsEpreuves.add(ep.getNom());
        result.recordIfFailed(toutesDistinctes(nomsEpreuves), m, "Deux épreuves portent le même nom ");

        // Deux groupes de premier niveau ne peuvent pas porter le même nom
        // inv nomsGroupesRacinesUniques
        List<String> nomsGroupes = new ArrayList<>();
        for (Groupe g : m.getGroupes()) nomsGroupes.add(g.getNom());
        result.recordIfFailed(toutesDistinctes(nomsGroupes), m, "Deux groupes de premier niveau portent le même nom ");
        return true;
    }

    private void checkPersonne(Personne p) {
        // Le nom d'une personne ne doit pas être vide
        result.recordIfFailed(nonVide(p.getNom()), p, "Une personne doit avoir un nom ");
    }

    private Boolean checkEtudiant(Etudiant e) {
        // Le prénom d'un·e étudiant·e ne doit pas être vide
        result.recordIfFailed(nonVide(e.getPrenom()), e, "Un·e étudiant·e doit avoir un prénom ");
        return true;
    }

    private Boolean checkGroupe(Groupe g) {
        // Le nom d'un groupe ne doit pas être vide
        result.recordIfFailed(nonVide(g.getNom()), g, "Un groupe doit avoir un nom (nomValide).");

        // Deux sous-groupes d'un même groupe ne peuvent pas porter le même nom
        List<String> noms = new ArrayList<>();
        for (Groupe sg : g.getSousGroupes()) noms.add(sg.getNom());
        result.recordIfFailed(toutesDistinctes(noms), g, "Deux sous-groupes portent le même nom ");

        // Un·e étudiant·e ne peut pas appartenir à deux sous-groupes d'un même groupe
        boolean disjoints = true;
        EList<Groupe> sous = g.getSousGroupes();
        for (int i = 0; i < sous.size() && disjoints; i++) {
            for (int j = i + 1; j < sous.size() && disjoints; j++) {
                for (Etudiant e : sous.get(i).getEtudiants()) {
                    if (sous.get(j).getEtudiants().contains(e)) { disjoints = false; break; }
                }
            }
        }
        result.recordIfFailed(disjoints, g, "Un·e étudiant·e appartient à deux sous-groupes de " + g.getNom() );
        return true;
    }

    private Boolean checkEpreuve(Epreuve e) {
        // Le nom d'une épreuve ne doit pas être vide
        result.recordIfFailed(nonVide(e.getNom()), e, "Une épreuve doit avoir un nom ");

        // Le coefficient d'une épreuve doit être strictement positif
        result.recordIfFailed(e.getCoefficient() > 0, e, "Le coefficient de l'épreuve " + e.getNom() + " doit être > 0 ");
        return true;
    }

    // ------------------------------------------------------------------ grille.ocl

    private Boolean checkRubrique(Rubrique r) {
        result.recordIfFailed(r.getCoefficient() > 0, r, "Le coefficient de la rubrique " + r.getNom() + " doit être > 0 ");

        // Une rubrique contient au moins une sous-rubrique ou un critère
        result.recordIfFailed(!r.getSousRubriques().isEmpty() || !r.getCriteres().isEmpty(), r,
            "La rubrique " + r.getNom() + " est vide ");
        return true;
    }

    private Boolean checkCritere(Critere c) {
        // inv CritereCoefficientPositif
        result.recordIfFailed(c.getCoefficient() > 0, c, "Le coefficient du critère " + c.getNom() + " doit être > 0 ");

        // Un critère est automatique si et seulement s'il possède une évaluation automatique
        result.recordIfFailed(c.isAutomatique() == (c.getEvaluationAutomatique() != null), c,
            "Le critère " + c.getNom() + " est automatique si et seulement s'il a une évaluation automatique");
        return true;
    }

    private Boolean checkEchelleIntervalle(EchelleIntervalle e) {
        // La borne minimale est strictement inférieure à la borne maximale
        result.recordIfFailed(e.getMin() < e.getMax(), e, "Bornes invalides pour l'échelle " + e.getNom() + " : min doit être < max");
        return true;
    }

    // Notation.ocl

    private Boolean checkNotation(Notation n) {
        // La cible d'une notation est un étudiant ou un groupe
        result.recordIfFailed(n.getCible() instanceof Etudiant || n.getCible() instanceof Groupe, n,
            "La cible d'une notation doit être un étudiant ou un groupe ");

        // Chaque critère évalué appartient à la grille
        Set<Critere> criteresGrille = new HashSet<>();
        if (n.getGrille() != null) {
            for (Rubrique r : n.getGrille().getRubriques()) collecterCriteres(r, criteresGrille);
        }
        boolean dansLaGrille = true;
        for (EvaluationCritere e : n.getEvaluations()) {
            if (!criteresGrille.contains(e.getCritere())) dansLaGrille = false;
        }
        result.recordIfFailed(dansLaGrille, n, "Une évaluation porte sur un critère absent de la grille ");

        // Un critère est évalué au plus une fois
        List<Critere> evalues = new ArrayList<>();
        for (EvaluationCritere e : n.getEvaluations()) evalues.add(e.getCritere());
        result.recordIfFailed(toutesDistinctes(evalues), n, "Un critère est évalué plusieurs fois ");
        return true;
    }

    private static void collecterCriteres(Rubrique r, Set<Critere> acc) {
        acc.addAll(r.getCriteres());
        for (Rubrique sr : r.getSousRubriques()) collecterCriteres(sr, acc);
    }

    private Boolean checkEvaluationCritere(EvaluationCritere e) {
        boolean sansValeur = e.getValeur() == null || e.getValeur().length() == 0;
        Critere critere = e.getCritere();
        Echelle echelle = critere == null ? null : critere.getEchelle();

        // Un critère non applicable n'a pas de valeur
        result.recordIfFailed(!e.isNotApplicable() || sansValeur, e, "Un critère non applicable ne doit pas avoir de valeur");

        // Un critère applicable doit avoir une valeur
        result.recordIfFailed(e.isNotApplicable() || !sansValeur, e, "Un critère applicable doit avoir une valeur ");

        // « Non applicable » seulement si l'échelle du critère l'autorise
        result.recordIfFailed(!e.isNotApplicable() || (echelle != null && echelle.isNaAutorise()), e,
            "« Non applicable » n'est pas autorisé par l'échelle du critère ");

        // L'origine reflète le caractère automatique du critère
        result.recordIfFailed(critere != null && (e.getOrigine() == Origine.AUTOMATIQUE) == critere.isAutomatique(), e,
            "L'origine de l'évaluation ne correspond pas au caractère automatique du critère ");

        if (e.isNotApplicable() || echelle == null) {
            return true;
        }

        // la valeur est 'true' ou 'false'
        if (echelle instanceof EchelleBooleenne) {
            result.recordIfFailed("true".equals(e.getValeur()) || "false".equals(e.getValeur()), e,
                "Échelle booléenne : la valeur doit être 'true' ou 'false', pas '" + e.getValeur());
        }

        //  la valeur est un nombre compris entre min et max
        if (echelle instanceof EchelleIntervalle) {
            EchelleIntervalle ei = (EchelleIntervalle) echelle;
            boolean ok;
            try {
                double v = Double.parseDouble(e.getValeur());
                ok = v >= ei.getMin() && v <= ei.getMax();
            } catch (NumberFormatException | NullPointerException ex) {
                ok = false;
            }
            result.recordIfFailed(ok, e,
                " la valeur '" + e.getValeur() + "' doit être un nombre entre " + ei.getMin() + " et " + ei.getMax());
        }

        // la valeur est le label d'un niveau de l'échelle
        if (echelle instanceof EchelleEnumeree) {
            boolean ok = false;
            for (Niveau niveau : ((EchelleEnumeree) echelle).getNiveaux()) {
                if (niveau.getLabel() != null && niveau.getLabel().equals(e.getValeur())) ok = true;
            }
            result.recordIfFailed(ok, e,
                e.getValeur() + "' n'est le nom d'aucun niveau de l'échelle ");
        }
        return true;
    }
}
