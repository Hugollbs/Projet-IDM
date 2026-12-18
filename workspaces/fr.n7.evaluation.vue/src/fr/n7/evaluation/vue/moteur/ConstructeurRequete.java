package fr.n7.evaluation.vue.moteur;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;


import fr.n7.evaluation.matiere.Groupe;
import fr.n7.evaluation.resultats.Note;
import fr.n7.evaluation.resultats.Releve;
import fr.n7.evaluation.resultats.ResultatEtudiant;
import fr.n7.evaluation.vue.Comparateur;
import fr.n7.evaluation.vue.OperateurLogique;
import fr.n7.evaluation.vue.Requete;
import fr.n7.evaluation.vue.RequeteAbsence;
import fr.n7.evaluation.vue.RequeteComposee;
import fr.n7.evaluation.vue.RequeteEcartMoyenne;
import fr.n7.evaluation.vue.RequeteGroupe;
import fr.n7.evaluation.vue.RequeteSeuil;
import fr.n7.evaluation.vue.SourceNote;
import fr.n7.evaluation.vue.util.VueSwitch;

public final class ConstructeurRequete {

    private ConstructeurRequete() { }

    public static Predicate<ResultatEtudiant> predicat(Requete requete, Releve releve) {
        if (requete == null) return r -> true;
        Predicate<ResultatEtudiant> res = new VueSwitch<Predicate<ResultatEtudiant>>() {

            @Override
            public Predicate<ResultatEtudiant> caseRequeteSeuil(RequeteSeuil q) {
                return r -> {
                    Double n = note(r, q.getSource());
                    return n != null && comparer(n, q.getComparateur(), q.getSeuil());
                };
            }

            @Override
            public Predicate<ResultatEtudiant> caseRequeteEcartMoyenne(RequeteEcartMoyenne q) {
                List<Double> notes = new ArrayList<>();
                for (ResultatEtudiant r : releve.getResultats()) {
                    Double n = note(r, q.getSource());
                    if (n != null) notes.add(n);
                }
                double moyenne = 0;
                for (double n : notes) moyenne += n;
                moyenne = notes.isEmpty() ? 0 : moyenne / notes.size();
                double variance = 0;
                for (double n : notes) variance += (n - moyenne) * (n - moyenne);
                double ecart = notes.isEmpty() ? 0 : Math.sqrt(variance / notes.size());
                double m = moyenne;
                return r -> {
                    Double n = note(r, q.getSource());
                    return n != null && Math.abs(n - m) > q.getMultipleEcartType() * ecart;
                };
            }

            @Override
            public Predicate<ResultatEtudiant> caseRequeteGroupe(RequeteGroupe q) {
                return r -> q.getGroupe() != null && contient(q.getGroupe(), r);
            }

            @Override
            public Predicate<ResultatEtudiant> caseRequeteAbsence(RequeteAbsence q) {
                return r -> r.getAbsence() == q.getAbsence();
            }

            @Override
            public Predicate<ResultatEtudiant> caseRequeteComposee(RequeteComposee q) {
                List<Predicate<ResultatEtudiant>> operandes = new ArrayList<>();
                for (Requete o : q.getOperandes()) operandes.add(predicat(o, releve));
                boolean et = q.getOperateur() == OperateurLogique.ET;
                return r -> {
                    for (Predicate<ResultatEtudiant> p : operandes) {
                        boolean v = p.test(r);
                        if (et && !v) return false;
                        if (!et && v) return true;
                    }
                    return et;
                };
            }
        }.doSwitch(requete);
        return res == null ? r -> false : res;
    }


    public static Double note(ResultatEtudiant r, SourceNote source) {
        List<Note> notes = r.getNotes();
        if (notes.isEmpty()) return null;
        return source == SourceNote.INITIALE ? notes.get(0).getValeur() : notes.get(notes.size() - 1).getValeur();
    }

    private static boolean contient(Groupe g, ResultatEtudiant r) {
        if (g.getEtudiants().contains(r.getEtudiant())) return true;
        for (Groupe sg : g.getSousGroupes()) if (contient(sg, r)) return true;
        return false;
    }

    private static boolean comparer(double n, Comparateur c, double seuil) {
        switch (c) {
            case INFERIEUR: return n < seuil;
            case INFERIEUR_OU_EGAL: return n <= seuil;
            case EGAL: return Math.abs(n - seuil) < 1e-9;
            case SUPERIEUR_OU_EGAL: return n >= seuil;
            case SUPERIEUR: return n > seuil;
            default: return false;
        }
    }
}
