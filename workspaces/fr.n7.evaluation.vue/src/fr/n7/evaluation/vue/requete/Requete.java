package fr.n7.evaluation.vue.requete;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import fr.n7.evaluation.resultats.Absence;
import fr.n7.evaluation.vue.table.LigneNotes;
import fr.n7.evaluation.vue.table.TableNotes;

public final class Requete {

    private Requete() { }

    public static List<LigneNotes> executer(List<LigneNotes> lignes, Predicate<LigneNotes> requete) {
        List<LigneNotes> res = new ArrayList<>();
        for (LigneNotes l : lignes) if (requete.test(l)) res.add(l);
        return res;
    }

    public static Predicate<LigneNotes> noteInferieureA(double seuil) {
        return l -> l.getNoteDefinitive() != null && l.getNoteDefinitive() < seuil;
    }

    public static Predicate<LigneNotes> noteSuperieureOuEgaleA(double seuil) {
        return l -> l.getNoteDefinitive() != null && l.getNoteDefinitive() >= seuil;
    }

    public static Predicate<LigneNotes> noteEgaleA(double valeur) {
        return l -> l.getNoteDefinitive() != null && Math.abs(l.getNoteDefinitive() - valeur) < 1e-9;
    }

    public static Predicate<LigneNotes> dansGroupe(String nomGroupe) {
        return l -> l.getGroupes().contains(nomGroupe);
    }

    public static Predicate<LigneNotes> absent() {
        return l -> l.getAbsence() != Absence.AUCUNE;
    }

    public static Predicate<LigneNotes> eloigneeDeLaMoyenne(List<LigneNotes> ensemble, double k) {
        List<Double> notes = TableNotes.notes(ensemble);
        double m = TableNotes.moyenne(notes);
        double e = TableNotes.ecartType(notes);
        return l -> l.getNoteDefinitive() != null && Math.abs(l.getNoteDefinitive() - m) > k * e;
    }
}
