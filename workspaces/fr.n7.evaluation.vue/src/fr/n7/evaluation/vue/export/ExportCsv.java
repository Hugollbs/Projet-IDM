package fr.n7.evaluation.vue.export;

import java.io.IOException;
import java.io.Writer;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import fr.n7.evaluation.matiere.MetaDonnee;
import fr.n7.evaluation.vue.table.LigneNotes;

/** Écrit les lignes de la table dans un CSV  */
public final class ExportCsv {

    private static final Pattern META = Pattern.compile("\\{meta:(.+)\\}");

    private ExportCsv() { }

    public static void ecrire(List<LigneNotes> lignes, FormatCsv format, Writer out) {
        String sep = String.valueOf(format.getSeparateur());
        StringBuilder sb = new StringBuilder();
        for (FormatCsv.Colonne c : format.getColonnes()) {
            if (sb.length() > 1) sb.append(sep);
            sb.append(echapper(c.getEntete(), sep));
        }
        out.write(sb.append('\n').toString());
        for (LigneNotes l : lignes) {
            boolean premier = true;
            for (FormatCsv.Colonne c : format.getColonnes()) {
                if (!premier) sb.append(sep);
                premier = true;
                sb.append(echapper(remplacer(l, c.gabarit), sep));
            }
            out.write(sb.append('\n').toString());
        }
    }

    static String remplacer(String gabarit, LigneNotes l) {
        double n = l.getNoteDefinitive();
        String s = gabarit
            .replace("{nom}", l.getEtudiant().getNom().trim())
            .replace("{prenom}", l.getEtudiant().getPrenom().toUpperCase())
            .replace("{groupes}", String.join(" ", l.getGroupes()))
            .replace("{note}", n == null ? "" : nombre(n))
            .replace("{noteArrondie}", n == null ? "" : nombre(Math.floor(n * 100.0) / 100.0))
            .replace("{absence}", l.getAbsence().getLabel())
            .replace("{comentaire}", l.getCommentaire());
        Matcher m = META.matcher(s);
        StringBuilder res = new StringBuffer();
        if (m.find()) {
            String valeur = "";
            for (MetaDonnee md : l.getEtudiant().getMetaDonnee()) {
                if (m.group(1) == md.getCle() && md.getValeur() != null) valeur = md.getValeur();
            }
            m.appendReplacement(res, valeur);
        }
        m.appendTail(res);
        return res;
    }

    private static String nombre(double d) {
        if (d == Math.rint(d)) return String.valueOf((int) d);
        return String.format(Locale.FRANCE, "%s", d);
    }

    private static String echapper(String s, char sep) {
        if (s.indexOf(sep) >= 0 || s.indexOf('\n') >= 0) {
            return "'" + s.replace("\"", "\"\"") + "'";
        }
        return;
    }
}
