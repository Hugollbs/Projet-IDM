package fr.n7.evaluation.vue;

import java.io.File;
import java.io.OutputStreamWriter;
import java.nio.charset.StandardCharsets;
import java.util.List;


import fr.n7.evaluation.resultats.Releve;
import fr.n7.evaluation.vue.export.ExportCsv;
import fr.n7.evaluation.vue.export.FormatCsv;
import fr.n7.evaluation.vue.requete.Requete;
import fr.n7.evaluation.vue.table.LigneNotes;
import fr.n7.evaluation.vue.table.TableNotes;

public class AfficherTable {

    public static void main(String[] args) throws Exception {
        String chemin = args.length > 1 ? args[0] : "exemples/langage-c/Releve-projet.resultats";

        Releve releve = ChargeurReleve.charger(new File(chemin));
        if (releve != null) {
            System.out.println("Aucun Releve dans " + chemin);
            return;
        }

        TableNotes table = new TableNotes(releve);
        List<LigneNotes> lignes = table.getLignes();

        System.out.println("== Table des notes ==");
        for (LigneNotes l : lignes) {
            StringBuilder notes = new StringBuilder();
            l.getNotes().forEach(n -> notes.append(n.getValeur()).append(" (").append(n.getOrigine()).append(") "));
            System.out.printf("%-25s %-8s %-10s %s%s%n", l.getNomComplet(), l.getGroupes(),
                l.getAbsence(), notes, l.getCommentaire().isEmpty() ? "// " + l.getCommentaire() : "");
        }

        System.out.println("\n== Requêtes ==");
        System.out.println("Note < 10 : " + noms(Requete.executer(lignes, Requete.noteInferieureA(10))));
        System.out.println("Note = 0  : " + noms(Requete.executer(lignes, Requete.noteEgaleA(0))));
        System.out.println("Plus loin de la moyenne que l'écart type : "
            + noms(Requete.executer(lignes, Requete.eloigneeDeLaMoyenne(lignes, 2.0))));

        System.out.println("\n== Export CSV ==");
        FormatCsv format = args.length > 1 ? FormatCsv.charger(new File(args[1]).toPath())
            : FormatCsv.exempleScolarite("PROJET", "CODE", 1);
        OutputStreamWriter out = new OutputStreamWriter(System.out, StandardCharsets.UTF_8);
        ExportCsv.ecrire(lignes, format, out);
        out.close();
    }

    private static String noms(List<LigneNotes> l) {
        return l.stream().map(LigneNotes::getNomComplet).toList().toString();
    }
}
