package fr.n7.evaluation.transformation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import fr.n7.evaluation.grille.Critere;
import fr.n7.evaluation.grille.Echelle;
import fr.n7.evaluation.grille.EchelleBooleenne;
import fr.n7.evaluation.grille.EchelleEnumeree;
import fr.n7.evaluation.grille.EchelleIntervalle;
import fr.n7.evaluation.grille.Grille;
import fr.n7.evaluation.grille.Niveau;
import fr.n7.evaluation.grille.Rubrique;
import fr.n7.evaluation.notation.EvaluationCritere;
import fr.n7.evaluation.notation.Notation;

// calcule la note d'une notation à partir de sa grille (F2.6)
public class CalculNote {

    private final List<String> avertissements = new ArrayList<>();

    public List<String> getAvertissements() {
        return avertissements;
    }

    // renvoie la note sur noteMax, ou null si aucun critère n'est applicable
    public Double calculer(Notation notation) {
        avertissements.clear();
        Grille grille = notation.getGrille();

        Map<Critere, EvaluationCritere> evaluations = new HashMap<>();
        for (EvaluationCritere e : notation.getEvaluations()) {
            evaluations.put(e.getCritere(), e);
        }

        double somme = 0;
        double poids = 0;
        for (Rubrique r : grille.getRubriques()) {
            Double score = scoreRubrique(r, evaluations);
            if (score != null) {
                somme += r.getCoefficient() * score;
                poids += r.getCoefficient();
            }
        }
        if (poids == 0) return null;
        return arrondir(somme / poids * grille.getNoteMax());
    }

    // moyenne pondérée des critères et des sous-rubriques, entre 0 et 1
    private Double scoreRubrique(Rubrique rubrique, Map<Critere, EvaluationCritere> evaluations) {
        double somme = 0;
        double poids = 0;
        for (Critere c : rubrique.getCriteres()) {
            Double score = scoreCritere(c, evaluations.get(c));
            if (score != null) {
                somme += c.getCoefficient() * score;
                poids += c.getCoefficient();
            }
        }
        for (Rubrique sous : rubrique.getSousRubriques()) {
            Double score = scoreRubrique(sous, evaluations);
            if (score != null) {
                somme += sous.getCoefficient() * score;
                poids += sous.getCoefficient();
            }
        }
        if (poids == 0) return null;
        return somme / poids;
    }

    // un critère non évalué ou non applicable ne compte pas
    private Double scoreCritere(Critere critere, EvaluationCritere evaluation) {
        if (evaluation == null) {
            avertissements.add("le critère " + critere.getNom() + " n'est pas évalué, il est ignoré");
            return null;
        }
        if (evaluation.isNotApplicable()) return null;
        return normaliser(critere.getEchelle(), evaluation.getValeur(), critere);
    }

    // ramène la valeur de l'échelle sur [0, 1]
    private Double normaliser(Echelle echelle, String valeur, Critere critere) {
        if (echelle instanceof EchelleBooleenne) {
            EchelleBooleenne b = (EchelleBooleenne) echelle;
            double v = "true".equals(valeur) ? b.getVrai() : b.getFaux();
            return ratio(v, b.getFaux(), b.getVrai());
        }
        if (echelle instanceof EchelleEnumeree) {
            EchelleEnumeree e = (EchelleEnumeree) echelle;
            double min = Double.MAX_VALUE;
            double max = -Double.MAX_VALUE;
            Double v = null;
            for (Niveau n : e.getNiveaux()) {
                min = Math.min(min, n.getValeur());
                max = Math.max(max, n.getValeur());
                if (n.getLabel() != null && n.getLabel().equals(valeur)) v = n.getValeur();
            }
            if (v == null) {
                avertissements.add("le niveau " + valeur + " du critère " + critere.getNom() + " est inconnu");
                return null;
            }
            return ratio(v, min, max);
        }
        if (echelle instanceof EchelleIntervalle) {
            EchelleIntervalle i = (EchelleIntervalle) echelle;
            try {
                return ratio(Double.parseDouble(valeur), i.getMin(), i.getMax());
            } catch (NumberFormatException | NullPointerException ex) {
                avertissements.add("la valeur " + valeur + " du critère " + critere.getNom() + " n'est pas un nombre");
                return null;
            }
        }
        return null;
    }

    private static double ratio(double v, double min, double max) {
        if (max == min) return 0;
        return Math.max(0, Math.min(1, (v - min) / (max - min)));
    }

    // trois décimales, comme dans les exemples
    private static double arrondir(double x) {
        return Math.round(x * 1000.0) / 1000.0;
    }
}
