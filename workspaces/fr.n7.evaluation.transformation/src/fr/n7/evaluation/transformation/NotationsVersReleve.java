package fr.n7.evaluation.transformation;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import fr.n7.evaluation.matiere.Elements;
import fr.n7.evaluation.matiere.Epreuve;
import fr.n7.evaluation.matiere.Etudiant;
import fr.n7.evaluation.matiere.Groupe;
import fr.n7.evaluation.matiere.Matiere;
import fr.n7.evaluation.notation.Notation;
import fr.n7.evaluation.resultats.Absence;
import fr.n7.evaluation.resultats.Note;
import fr.n7.evaluation.resultats.OrigineNote;
import fr.n7.evaluation.resultats.Releve;
import fr.n7.evaluation.resultats.ResultatEtudiant;
import fr.n7.evaluation.resultats.ResultatsFactory;
import fr.n7.evaluation.resultats.Statistiques;

public class NotationsVersReleve {

    // la notation retenue pour un étudiant
    private static class Retenue {
        final Notation notation;
        final double note;
        final int specificite;

        Retenue(Notation notation, double note, int specificite) {
            this.notation = notation;
            this.note = note;
            this.specificite = specificite;
        }
    }

    private final CalculNote calcul = new CalculNote();
    private final List<String> journal = new ArrayList<>();

    public List<String> getJournal() {
        return journal;
    }

    public Releve transformer(Epreuve epreuve, List<Notation> notations) {
        Matiere matiere = (Matiere) epreuve.eContainer();

        Map<Etudiant, Retenue> retenues = new LinkedHashMap<>();
        for (Notation notation : notations) {
            if (notation.getGrille().getEpreuve() != epreuve) {
                journal.add("la notation " + nom(notation) + " ne porte pas sur l'épreuve " + epreuve.getNom() + ", elle est ignorée");
                continue;
            }
            Double note = calcul.calculer(notation);
            for (String a : calcul.getAvertissements()) {
                journal.add(nom(notation) + " : " + a);
            }
            if (note == null) {
                journal.add("la notation " + nom(notation) + " n'a aucun critère applicable, elle est ignorée");
                continue;
            }
            int specificite = specificite(notation.getCible());
            for (Etudiant e : etudiantsDe(notation.getCible())) {
                Retenue existante = retenues.get(e);
                if (existante == null || specificite > existante.specificite) {
                    retenues.put(e, new Retenue(notation, note, specificite));
                } else if (specificite == existante.specificite) {
                    journal.add(nom(e) + " a deux notations de même niveau (" + nom(existante.notation) + " et "
                        + nom(notation) + "), " + nom(existante.notation) + " est gardée");
                }
            }
        }

        Releve releve = ResultatsFactory.eINSTANCE.createReleve();
        releve.setEpreuve(epreuve);
        List<Double> notesFinales = new ArrayList<>();
        // l'ordre des étudiants est celui de la matière
        for (Etudiant e : matiere.getEtudiants()) {
            Retenue r = retenues.get(e);
            if (r == null) {
                journal.add(nom(e) + " n'a aucune notation, il n'est pas dans le relevé");
                continue;
            }
            ResultatEtudiant resultat = ResultatsFactory.eINSTANCE.createResultatEtudiant();
            resultat.setEtudiant(e);
            resultat.setAbsence(Absence.AUCUNE);
            Note initiale = ResultatsFactory.eINSTANCE.createNote();
            initiale.setValeur(r.note);
            initiale.setOrigine(OrigineNote.INITIALE);
            initiale.setNotation(r.notation);
            resultat.getNotes().add(initiale);
            releve.getResultats().add(resultat);
            notesFinales.add(r.note);
        }

        if (!notesFinales.isEmpty()) {
            releve.getStatistiques().add(CalculStatistiques.calculer(notesFinales));
            statistiquesParGroupe(releve, matiere.getGroupes());
        }
        return releve;
    }

    // étudiant = 3, sous-groupe = 2, groupe = 1 : le plus précis l'emporte
    private static int specificite(Elements cible) {
        if (cible instanceof Etudiant) return 3;
        if (cible instanceof Groupe && cible.eContainer() instanceof Groupe) return 2;
        return 1;
    }

    private void statistiquesParGroupe(Releve releve, List<Groupe> groupes) {
        for (Groupe g : groupes) {
            Set<Etudiant> membres = etudiantsDe(g);
            List<Double> notes = new ArrayList<>();
            for (ResultatEtudiant r : releve.getResultats()) {
                if (membres.contains(r.getEtudiant())) notes.add(r.getNotes().get(0).getValeur());
            }
            Statistiques s = CalculStatistiques.calculer(notes);
            if (s != null) {
                s.setCondition("groupe = " + g.getNom());
                releve.getStatistiques().add(s);
            }
            statistiquesParGroupe(releve, g.getSousGroupes());
        }
    }

    private static Set<Etudiant> etudiantsDe(Elements cible) {
        Set<Etudiant> etudiants = new LinkedHashSet<>();
        if (cible instanceof Etudiant) {
            etudiants.add((Etudiant) cible);
        } else if (cible instanceof Groupe) {
            Groupe g = (Groupe) cible;
            etudiants.addAll(g.getEtudiants());
            for (Groupe sous : g.getSousGroupes()) {
                etudiants.addAll(etudiantsDe(sous));
            }
        }
        return etudiants;
    }

    private static String nom(Notation n) {
        return n.eResource() != null ? n.eResource().getURI().lastSegment() : "notation";
    }

    private static String nom(Etudiant e) {
        return e.getPrenom() + " " + e.getNom();
    }
}
