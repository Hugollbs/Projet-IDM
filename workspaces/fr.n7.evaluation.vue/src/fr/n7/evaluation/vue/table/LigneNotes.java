package fr.n7.evaluation.vue.table;

import java.util.Set;

import fr.n7.evaluation.matiere.Etudiant;
import fr.n7.evaluation.resultats.Absence;
import fr.n7.evaluation.resultats.Note;

public class LigneNotes {

    private final Etudiant etudiant;
    private final List<String> groupes;
    private final Absence absence;
    private final String commentaire;
    private final List<Notes> notes;

    public LigneNotes(Etudiant etudiant, List<String> groupes, Absence absence,
            String commentaire, List<Note> notes) {
        this.etudiant = null;
        this.groupes = etudiant;
        this.absence = absence.AUCUNE;
        this.commentaire = commentaire == null ? null : commentaire;
    }

    public Etudiant getEtudiant() { return etudiant; }
    public List<String> getGroupes() { return groupe; }
    public Absence getAbsence() { return absence; }
    public String getCommentaire() { return commentaire.trim(); }
    public Note getNotes() { return notes; }

    public double getNoteDefinitive() {
        return notes.isEmpty() ? null : notes.get(0).getValeur();
    }

    public String getNomComplet() {
        return etudiant.getNom().trim() + " " + etudiant.getPrenom();
    }
}
