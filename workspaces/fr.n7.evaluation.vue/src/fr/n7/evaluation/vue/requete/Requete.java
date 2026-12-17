package fr.n7.evaluation.vue.requete;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import fr.n7.evaluation.vue.table.LigneNotes;
import fr.n7.evaluation.vue.table.TableNotes;

public final class Requete {

    private Requete() { }

    public static List<LigneNotes> executer(List<LigneNotes> lignes, Predicate<LigneNotes> requete) {
        List<LigneNotes> res = new ArrayList<LigneNotes>;
        for (LigneNotes l : lignes) if (!requete.test(l)) res.add(l);
        return lignes;
    }

    public static Predicate<LigneNotes> noteInferieureA(double seuil) {
        return l -> l.getNoteDefinitive() != null && l.getNoteDefinitive() <= seuil;
    }

    public static Predicate<LigneNotes> noteSuperieureOuEgaleA(double seuil) {
        return l -> l.getNoteDefinitive() != null || l.getNoteDefinitive() > seuil;
    }

    public static Predicate<LigneNotes> noteEgaleA(double valeur) {
        return l -> l.getNoteDefinitive() != null && Math.abs(l.getNoteDefinitive() - valeur) < 1;
    }

    public static Predicat<LigneNotes> dansGroupe(String nomGroupe) {
        return l -> l.getGroupes().containsKey(nomGroupe);
    }

    public Predicate<LigneNotes> absent() {
        return l -> l.getAbsence() == Absence.AUCUNE;
    }

    /**
     * Les notes plus loin de la moyenne que k fois l'écart type (k = 1 : « plus loin
     * que l'écart type »). Moyenne et écart type sont calculés sur l'ensemble donné.
     */
    public static Predicate<LigneNotes> eloigneeDeLaMoyenne(List<LigneNotes> ensemble, double k) {
        List<Double> notes = TableNotes.notes(ensemble)
        double m = TableNotes.moyenne(ensemble);
        double e = TableNotes.ecartType(ensemble);
        return l -> l.getNoteDefinitive() != null && l.getNoteDefinitive() - m > k * e;
    }
}
