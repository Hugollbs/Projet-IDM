package fr.n7.evaluation.resultats.validation;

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

import fr.n7.evaluation.matiere.Elements;
import fr.n7.evaluation.matiere.Etudiant;
import fr.n7.evaluation.matiere.Matiere;
import fr.n7.evaluation.matiere.MetaDonnee;
import fr.n7.evaluation.resultats.Note;
import fr.n7.evaluation.resultats.OrigineNote;
import fr.n7.evaluation.resultats.Releve;
import fr.n7.evaluation.resultats.ResultatEtudiant;
import fr.n7.evaluation.resultats.Statistiques;
import fr.n7.evaluation.resultats.Traitement;
import fr.n7.evaluation.resultats.util.ResultatsSwitch;
import fr.n7.evaluation.validation.ValidationResult;


public class ResultatsValidator implements EValidator {
    private ValidationResult result;

    private final ResultatsSwitch<Boolean> resultatsSwitch = new ResultatsSwitch<Boolean>() {
        @Override public Boolean caseReleve(Releve r) { return checkReleve(r); }
        @Override public Boolean caseResultatEtudiant(ResultatEtudiant r) { return checkResultatEtudiant(r); }
        @Override public Boolean caseNote(Note n) { return checkNote(n); }
        @Override public Boolean caseTraitement(Traitement t) { return checkTraitement(t); }
        @Override public Boolean caseStatistiques(Statistiques s) { return checkStatistiques(s); }
    };


    @Override
    public boolean validate(EObject eObject, DiagnosticChain diagnostics, Map<Object, Object> context) {
        ValidationResult res = validate(eObject);
        if (!res.isValid() && diagnostics != null) {
            for (ValidationResult.ValidationError err : res.getErrors()) {
                diagnostics.add(new BasicDiagnostic(Diagnostic.ERROR, "resultats", 0, err.message, new Object[] { err.object }));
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


   
    public ValidationResult validate(Resource resource) {
        this.result = new ValidationResult();
        for (EObject root : resource.getContents()) {
            visit(root);
        }
        return this.result;
    }

   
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
        resultatsSwitch.doSwitch(obj);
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

    // Matiere.ocl (Releve et Traitement sont des Elements)

    private void checkElements(Elements e) {
        // Dans un même élément, une clé de méta-donnée ne peut apparaître qu'une fois
        List<String> cles = new ArrayList<>();
        for (MetaDonnee md : e.getMetaDonnees()) cles.add(md.getCle());
        result.recordIfFailed(toutesDistinctes(cles), e, "Une clé de méta-donnée apparaît plusieurs fois ");
    }

    // resultats.ocl

    private Boolean checkReleve(Releve r) {
        // Un étudiant ne peut avoir qu'un seul résultat dans un même relevé
        List<Etudiant> etudiants = new ArrayList<>();
        for (ResultatEtudiant re : r.getResultats()) etudiants.add(re.getEtudiant());
        result.recordIfFailed(toutesDistinctes(etudiants), r, "Un étudiant a plusieurs résultats dans le même relevé ");

        // Deux traitements d'un même relevé ne peuvent pas porter le même nom
        List<String> noms = new ArrayList<>();
        for (Traitement t : r.getTraitements()) noms.add(t.getNom());
        result.recordIfFailed(toutesDistinctes(noms), r, "Deux traitements portent le même nom ");

        // Les étudiants du relevé appartiennent à la matière de l'épreuve
        if (r.getEpreuve() != null && r.getEpreuve().eContainer() instanceof Matiere) {
            Matiere matiere = (Matiere) r.getEpreuve().eContainer();
            boolean tousDansLaMatiere = true;
            for (Etudiant e : etudiants) {
                if (!matiere.getEtudiants().contains(e)) tousDansLaMatiere = false;
            }
            result.recordIfFailed(tousDansLaMatiere, r,
                "Un étudiant du relevé n'appartient pas à la matière " + matiere.getNom() + " ");
        }
        return true;
    }

    private Boolean checkResultatEtudiant(ResultatEtudiant r) {
        List<Note> notes = r.getNotes();

        result.recordIfFailed(notes.isEmpty() || notes.get(0).getOrigine() == OrigineNote.INITIALE, r,
            "La première note d'un·e étudiant·e doit être la note initiale ");

        int initiales = 0;
        for (Note n : notes) {
            if (n.getOrigine() == OrigineNote.INITIALE) initiales++;
        }
        result.recordIfFailed(initiales <= 1, r, "Plusieurs notes initiales pour un·e même étudiant·e ");

     
        boolean chaineValide = true;
        for (Note n : notes) {
            Note precedente = n.getPrecedente();
            if (precedente != null && !(notes.contains(precedente) && notes.indexOf(precedente) < notes.indexOf(n))) {
                chaineValide = false;
            }
        }
        result.recordIfFailed(chaineValide, r, "Une note remplace une note absente ou postérieure ");
        return true;
    }

    private Boolean checkNote(Note n) {
        // Une note ne peut pas être négative
        result.recordIfFailed(n.getValeur() >= 0, n, "Une note ne peut pas être négative (" + n.getValeur() + ") ");

        // Une note ne peut pas être sa propre version précédente
        result.recordIfFailed(n.getPrecedente() != n, n, "Une note ne peut pas être sa version précédente ");

        // Une note initiale n'a pas de note précédente
        result.recordIfFailed(n.getOrigine() != OrigineNote.INITIALE || (n.getPrecedente() == null && n.getNotation() != null), n,
            "Une note initiale n'a pas de note précédente et doit référencer une notation ");

        // Toute autre note remplace une note existante
        result.recordIfFailed(n.getOrigine() == OrigineNote.INITIALE || n.getPrecedente() != null, n,
            "Une note modifiée référence la note remplacée ");

        // Une note issue d'un traitement référence ce traitement
        result.recordIfFailed((n.getOrigine() == OrigineNote.TRAITEMENT) == (n.getTraitement() != null), n,
            "Une note a un traitement si son origine est un traitement ");
        return true;
    }

    private Boolean checkTraitement(Traitement t) {
        // Le nom d'un traitement ne doit pas être vide
        result.recordIfFailed(nonVide(t.getNom()), t, "Un traitement  doit avoir un nom ");

        // La formule d'un traitement ne doit pas être vide
        result.recordIfFailed(nonVide(t.getFormule()), t, "Le traitement " + t.getNom() + " doit avoir une formule ");
        return true;
    }

    private Boolean checkStatistiques(Statistiques s) {
        // Les indicateurs sont cohérents entre eux 
        result.recordIfFailed(s.getMinimum() <= s.getQuartile1() && s.getQuartile1() <= s.getMediane()
            && s.getMediane() <= s.getQuartile3() && s.getQuartile3() <= s.getMaximum(), s,
            "Les statistiques doivent vérifier min <= Q1 <= médiane <= Q3 <= max ");

        // L'écart type ne peut pas être négatif
        result.recordIfFailed(s.getEcartType() >= 0, s, "L'écart type ne peut pas être négatif ");
        return true;
    }
}
