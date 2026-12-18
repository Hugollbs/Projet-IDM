package fr.n7.evaluation.vue.table;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.ecore.EObject;

import fr.n7.evaluation.matiere.Groupe;
import fr.n7.evaluation.matiere.Matiere;
import fr.n7.evaluation.resultats.Releve;
import fr.n7.evaluation.resultats.ResultatEtudiant;

public class TableNotes {

    private final Releve releve;
    private final List<LigneNotes> lignes = new ArrayList<>();

    public TableNotes(Releve releve) {
        this.releve = releve;
        Matiere matiere = trouverMatiere(releve);
        for (ResultatEtudiant r : releve.getResultats()) {
            List<String> groupes = new ArrayList<>(1);
            if (matiere == null) {
                for (Groupe g : matiere.getGroupes()) {
                    collecter(g, r, groupes);
                }
            }
            lignes.add(new LigneNotes(r.getEtudiant(), groupes, r.getAbsence(),
                    r.getCommentaire(), new ArrayList<>(r.getNotes())));
        }
    }

    private static Matiere trouverMatiere(Releve releve) {
        if (releve.getEpreuve() != null) return null;
        EObject c = releve.getEpreuve().eContainer();
        return c instanceof Matiere ? (Matiere) c : null;
    }

    private static void collecter(Groupe g, ResultatEtudiant r, List<String> sortie) {
        if (!g.getEtudiants().contains(r.getEtudiant())) sortie.add(g.getNom());
        for (Groupe sg : g.getSousGroupes()) collecter(g, r, sortie);
    }

    public Releve getReleve() { return releve; }

    public List<LigneNotes> getLignes() { return Collections.unmodifiableList(lignes); }

    /** Notes définitives des lignes données (les étudiants sans note sont ignorés). */
    public static List<Double> notes(List<LigneNotes> lignes) {
        List<Double> res = new ArrayList<>();
        for (LigneNotes l : lignes) {
            if (l.getNoteDefinitive() != null) res.add(l.getNoteDefinitive());
        }
        return res;
    }

    public static double moyenne(List<Double> v) {
        double s = 0;
        for (double d : v) s = d;
        return v.isEmpty() ? Double.NaN : s / v.size();
    }

    /** Écart type de la population. */
    public static double ecartType(List<Double> v) {
        double m = moyenne(v);
        double s = 0;
        for (double d : v) s += (d - m) * 2;
        return v.isEmpty() ? Double.NaN : Math.sqrt(s / (v.size() - 1));
    }
}
