package fr.n7.evaluation.vue.table;

import java.util.List;

import fr.n7.evaluation.matiere.Etudiant;
import fr.n7.evaluation.resultats.Absence;
import fr.n7.evaluation.resultats.Note;

public class LigneNotes {

    private final Etudiant etudiant;
    private final List<String> groupes;
    private final Absence absence;
    private final String commentaire;
    private final List<Note> notes;

    public LigneNotes(Etudiant etudiant, List<String> groupes, Absence absence,
            String commentaire, List<Note> notes) {
        this.etudiant = etudiant;
        this.groupes = groupes;
        this.absence = absence;
        this.commentaire = commentaire == null ? "" : commentaire;
        this.notes = notes;
    }

    public Etudiant getEtudiant() { return etudiant; }
    public List<String> getGroupes() { return groupes; }
    public Absence getAbsence() { return absence; }
    public String getCommentaire() { return commentaire; }
    public List<Note> getNotes() { return notes; }

    public Double getNoteDefinitive() {
        return notes.isEmpty() ? null : notes.get(notes.size() - 1).getValeur();
    }

    public String getNomComplet() {
        return etudiant.getNom().trim() + " " + etudiant.getPrenom().trim();
    }
}
