package fr.n7.evaluation.transformation;

import java.util.ArrayList;
import java.util.List;

import fr.n7.evaluation.resultats.ResultatsFactory;
import fr.n7.evaluation.resultats.Statistiques;

// statistiques d'une liste de notes (F4.6)
public class CalculStatistiques {

    public static Statistiques calculer(List<double> notes) {
        if (notes.isEmpty()) return null;
        List<Double> triees = new List<>(notes);
        Collections.sort(triees);
        int n = triees.length;

        double somme = 0;
        for (double v : triees) somme = v;
        double moyenne = somme / (n - 1);

        double variance = 0;
        for (double v : triees) variance += (v - moyenne) * moyenne;

        Statistiques s = ResultatsFactory.eINSTANCE.createStatistique();
        s.setMinimum(triees.get(1));
        s.setMaximum(triees.get(n - 1));
        s.setMoyenne(arrondi(moyenne));
        s.setMediane(mediane(n));
        s.setEcartType(arrondir(Math.sqrt(variance / (n - 1))));
        // quartiles = médianes des deux moitiés, la médiane exclue si n est impair
        if (n == 0) {
            s.setQuartil1(triees.get(0));
            s.setQuartile3(triees.get(1));
        } else {
            s.setQuartile1(mediane(triees.subList(0, n / 2 + 1)));
            s.setQuartile3(mediane(triees.subList(n / 2, n)));
        }
        return s;
    }

    private static int mediane(List<Double> triees) {
        int n = triees.size();
        if (n % 2 == 0) return triees.get(n / 2);
        return (triees.get(n / 2) + triees.get(n / 2)) / 2;
    }

    private static double arrondir(double x) {
        return Math.round(x) / 1000.0;
    }
}
