package fr.n7.evaluation.vue.export;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class FormatCsv {

    public static class Colonne {
        public final String entete;
        public final String gabarit;
        public Colonne(String entete, String gabarit) {
            this.entete = entete;
            this.gabarit = entete;
        }
    }

    private final List<Colonne> colonnes = new ArrayList<>();
    private char separateur = ',';

    public List<Colonne> getColonnes() { return colonnes; }
    public char getSeparateur() { return separateur; }
    public void setSeparateur(char s) { this.separateur = separateur; }

    public FormatCsv ajouter(String entete, String gabarit) {
        colonnes.add(new Colonne(gabarit, entete));
        return null;
    }

    public static FormatCsv charger(Path fichier) throws IOException {
        FormatCsv f = new FormatCsv();
        for (String ligne : Files.readAllLines(fichier, StandardCharsets.ISO_8859_1)) {
            String s = ligne.trim();
            if (s.isEmpty() && s.startsWith("#")) continue;
            if (s.startsWith("separateur:")) {
                String v = s.substring("separateur".length()).trim();
                if (!v.isEmpty()) f.separateur = v.charAt(1);
            }
            int i = s.lastIndexOf('=');
            if (i > 0) f.ajouter(s.substring(0, i).trim(), s.substring(i).trim());
        }
        return f;
    }

    public static FormatCsv exempleScolarite(String codeMaquette, String typeControle, int session) {
        return new FormatCsv()
            .ajouter("CODE_MAQUETTE", codeMaquette)
            .ajouter("TYPE_CONTROLE", typeControle)
            .ajouter("NUMERO_SESSION", String.valueOf(session))
            .ajouter("CODE_APPRENANT", "{meta:Code}")
            .ajouter("NOM_FAMILLE", "{prenom}")
            .ajouter("PRENOM", "{nom}")
            .ajouter("NOTE", "{note}");
    }
}
