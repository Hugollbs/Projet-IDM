package fr.n7.evaluation.transformation;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class Langage {

    public interface Contexte {
        double variable(String nom);
        boolean dansGroupe(String nom);
        String metaDonnee(String cle);
    }

    public interface Formule {
        double evaluer(Contexte c);
    }

    public interface Condition {
        boolean evaluer(Contexte c);
    }

    public static class ErreurLangage extends RuntimeException {
        private static final long serialVersionUID = 1L;

        public ErreurLangage(String message) {
            super(message);
        }
    }

    private static final Pattern JETON = Pattern.compile(
        "\\s*(\\d+(?:\\.\\d+)?|[\\p{L}_][\\p{L}\\p{N}_]*|\"[^\"]*\"|!=|<=|>=|[-+*/(),.=<>])");

    private final List<String> jetons = new ArrayList<>();
    private int i = 0;

    private Langage(String texte) {
        Matcher m = JETON.matcher(texte);
        int fin = 0;
        while (m.find()) {
            if (!texte.substring(fin, m.start()).isBlank()) throw new ErreurLangage("texte inattendu dans " + texte);
            jetons.add(m.group(1));
            fin = m.end();
        }
        if (!texte.substring(fin).isBlank()) throw new ErreurLangage("texte inattendu dans " + texte);
    }

    public static Formule formule(String texte) {
        Langage l = new Langage(texte);
        Formule f = l.somme();
        l.fin();
        return f;
    }

    public static Condition condition(String texte) {
        if (texte == null || texte.isBlank()) return c -> true;
        Langage l = new Langage(texte);
        Condition c = l.ou();
        l.fin();
        return c;
    }

    private String courant() {
        return i < jetons.size() ? jetons.get(i) : "";
    }

    private boolean prend(String s) {
        if (courant().equalsIgnoreCase(s)) {
            i++;
            return true;
        }
        return false;
    }

    private void attend(String s) {
        if (!prend(s)) throw new ErreurLangage(s + " attendu");
    }

    private void fin() {
        if (i < jetons.size()) throw new ErreurLangage("texte inattendu : " + courant());
    }

    private Formule somme() {
        Formule g = produit();
        while (true) {
            Formule a = g;
            if (prend("+")) {
                Formule b = produit();
                g = c -> a.evaluer(c) + b.evaluer(c);
            } else if (prend("-")) {
                Formule b = produit();
                g = c -> a.evaluer(c) - b.evaluer(c);
            } else {
                return g;
            }
        }
    }

    private Formule produit() {
        Formule g = unaire();
        while (true) {
            Formule a = g;
            if (prend("*")) {
                Formule b = unaire();
                g = c -> a.evaluer(c) * b.evaluer(c);
            } else if (prend("/")) {
                Formule b = unaire();
                g = c -> a.evaluer(c) / b.evaluer(c);
            } else {
                return g;
            }
        }
    }

    private Formule unaire() {
        if (prend("-")) {
            Formule f = unaire();
            return c -> -f.evaluer(c);
        }
        String s = courant();
        if (prend("(")) {
            Formule f = somme();
            attend(")");
            return f;
        }
        if (s.isEmpty()) throw new ErreurLangage("expression attendue");
        i++;
        if (Character.isDigit(s.charAt(0))) {
            double v = Double.parseDouble(s);
            return c -> v;
        }
        if (!Character.isLetter(s.charAt(0))) throw new ErreurLangage("expression attendue avant " + s);
        if (prend("(")) {
            Formule x = somme();
            attend(")");
            return fonction(s, x);
        }
        return c -> c.variable(s);
    }

    private static Formule fonction(String nom, Formule x) {
        switch (nom.toLowerCase()) {
            case "arrondi":
                return c -> Math.round(x.evaluer(c));
            case "arrondiquart":
                return c -> Math.round(x.evaluer(c) * 4) / 4.0;
            default:
                throw new ErreurLangage("fonction inconnue : " + nom);
        }
    }

    private Condition ou() {
        Condition g = et();
        while (prend("ou")) {
            Condition a = g;
            Condition b = et();
            g = c -> a.evaluer(c) || b.evaluer(c);
        }
        return g;
    }

    private Condition et() {
        Condition g = non();
        while (prend("et")) {
            Condition a = g;
            Condition b = non();
            g = c -> a.evaluer(c) && b.evaluer(c);
        }
        return g;
    }

    private Condition non() {
        if (prend("non")) {
            Condition b = non();
            return c -> !b.evaluer(c);
        }
        return comparaison();
    }

    private String operateur() {
        for (String op : new String[] { "!=", "<=", ">=", "=", "<", ">" }) {
            if (prend(op)) return op;
        }
        throw new ErreurLangage("opérateur de comparaison attendu");
    }

    private String valeur() {
        String s = courant();
        if (s.isEmpty()) throw new ErreurLangage("valeur attendue");
        i++;
        return s.startsWith("\"") ? s.substring(1, s.length() - 1) : s;
    }

    private Condition comparaison() {
        if (prend("groupe")) {
            String op = operateur();
            if (!op.equals("=") && !op.equals("!=")) throw new ErreurLangage("un groupe se compare avec = ou !=");
            String nom = valeur();
            boolean egal = op.equals("=");
            return c -> c.dansGroupe(nom) == egal;
        }
        if (prend("meta")) {
            attend(".");
            String cle = valeur();
            String op = operateur();
            String attendue = valeur();
            return c -> texte(c.metaDonnee(cle), op, attendue);
        }
        Formule g = somme();
        String op = operateur();
        Formule d = somme();
        return c -> nombres(g.evaluer(c), op, d.evaluer(c));
    }

    private static boolean nombres(double a, String op, double b) {
        switch (op) {
            case "=": return Math.abs(a - b) < 1e-9;
            case "!=": return Math.abs(a - b) >= 1e-9;
            case "<": return a < b;
            case "<=": return a <= b;
            case ">": return a > b;
            default: return a >= b;
        }
    }

    private static boolean texte(String valeur, String op, String attendue) {
        if (op.equals("=")) return valeur != null && valeur.trim().equalsIgnoreCase(attendue);
        if (op.equals("!=")) return valeur == null || !valeur.trim().equalsIgnoreCase(attendue);
        try {
            return nombres(Double.parseDouble(valeur.trim()), op, Double.parseDouble(attendue));
        } catch (RuntimeException e) {
            return false;
        }
    }
}
