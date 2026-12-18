package fr.n7.evaluation.transformation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import fr.n7.evaluation.resultats.ResultatsFactory;
import fr.n7.evaluation.resultats.Statistiques;

// statistiques d'une liste de notes (F4.6)
public class CalculStatistiques {

    public static Statistiques calculer(List<Double> notes) {
        if (notes.isEmpty()) return null;
        List<Double> triees = new ArrayList<>(notes);
        Collections.sort(triees);
        int n = triees.size();

        double somme = 0;
        for (double v : triees) somme += v;
        double moyenne = somme / n;

        double variance = 0;
        for (double v : triees) variance += (v - moyenne) * (v - moyenne);

        Statistiques s = ResultatsFactory.eINSTANCE.createStatistiques();
        s.setMinimum(triees.get(0));
        s.setMaximum(triees.get(n - 1));
        s.setMoyenne(arrondir(moyenne));
        s.setMediane(mediane(triees));
        s.setEcartType(arrondir(Math.sqrt(variance / n)));
        // quartiles = médianes des deux moitiés, la médiane exclue si n est impair
        if (n == 1) {
            s.setQuartile1(triees.get(0));
            s.setQuartile3(triees.get(0));
        } else {
            s.setQuartile1(mediane(triees.subList(0, n / 2)));
            s.setQuartile3(mediane(triees.subList((n + 1) / 2, n)));
        }
        return s;
    }

    private static double mediane(List<Double> triees) {
        int n = triees.size();
        if (n % 2 == 1) return triees.get(n / 2);
        return (triees.get(n / 2 - 1) + triees.get(n / 2)) / 2;
    }

    private static double arrondir(double x) {
        return Math.round(x * 1000.0) / 1000.0;
    }
}
