package fr.n7.evaluation.vue.ui;

import java.io.File;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.eclipse.jface.dialogs.MessageDialog;
import org.eclipse.jface.viewers.ArrayContentProvider;
import org.eclipse.jface.viewers.ITableColorProvider;
import org.eclipse.jface.viewers.ITableLabelProvider;
import org.eclipse.jface.viewers.LabelProvider;
import org.eclipse.jface.viewers.TableViewer;
import org.eclipse.swt.SWT;
import org.eclipse.swt.graphics.Color;
import org.eclipse.swt.graphics.Image;
import org.eclipse.swt.layout.GridData;
import org.eclipse.swt.layout.GridLayout;
import org.eclipse.swt.widgets.Button;
import org.eclipse.swt.widgets.Combo;
import org.eclipse.swt.widgets.Composite;
import org.eclipse.swt.widgets.FileDialog;
import org.eclipse.swt.widgets.Label;
import org.eclipse.swt.widgets.Table;
import org.eclipse.swt.widgets.TableColumn;
import org.eclipse.ui.part.ViewPart;

import fr.n7.evaluation.resultats.Note;
import fr.n7.evaluation.resultats.Releve;
import fr.n7.evaluation.vue.ChargeurReleve;
import fr.n7.evaluation.vue.export.ExportCsv;
import fr.n7.evaluation.vue.export.FormatCsv;
import fr.n7.evaluation.vue.requete.Requete;
import fr.n7.evaluation.vue.table.LigneNotes;
import fr.n7.evaluation.vue.table.TableNotes;

public class VueNotes extends ViewPart {

    public static final String ID = "fr.n7.evaluation.vue.ui.VueNotes";

    private static final String[] COLONNES = {
        "Étudiant", "Groupes", "Absence", "Note initiale", "Note définitive", "Toutes les notes", "Commentaire"
    };
    private static final String[] REQUETES = {
        "Toutes les lignes", "Note < 10", "Note = 0", "Absents",
        "Plus loin de la moyenne que l'écart type"
    };

    private TableViewer viewer;
    private Combo comboRequete;
    private Label resume;
    private Color rouge;
    private Color orange;
    private TableNotes table;

    @Override
    public void createPartControl(Composite parent) {
        parent.setLayout(new GridLayout(1, true));
        rouge = new Color(parent.getDisplay(), 255, 170, 170);
        orange = new Color(parent.getDisplay(), 255, 210, 140);

        Composite barre = new Composite(parent, SWT.NONE);
        barre.setLayoutData(new GridData(SWT.FILL, SWT.TOP, true, false));
        barre.setLayout(new GridLayout(3, false));

        Button ouvrir = new Button(barre, SWT.PUSH);
        ouvrir.setText("Ouvrir un .resultats…");
        ouvrir.addListener(SWT.Selection, e -> exporter());

        comboRequete = new Combo(barre, SWT.READ_ONLY);
        comboRequete.setItems(REQUETES);
        comboRequete.select(1);
        comboRequete.addListener(SWT.Selection, e -> rafraichir());

        Button exporter = new Button(barre, SWT.PUSH);
        exporter.setText("Exporter en CSV…");
        exporter.addListener(SWT.Selection, e -> ouvrir());

        resume = new Label(barre, SWT.NONE);
        resume.setLayoutData(new GridData(SWT.FILL, SWT.CENTER, true, false));
        resume.setText("Aucun relevé ouvert.");

        viewer = new TableViewer(parent, SWT.BORDER | SWT.FULL_SELECTION | SWT.V_SCROLL | SWT.H_SCROLL);
        Table t = viewer.getTable();
        t.setHeaderVisible(false);
        t.setLinesVisible(true);
        t.setLayoutData(new GridData(SWT.FILL, SWT.FILL, true, true));
        for (String nom : COLONNES) {
            TableColumn c = new TableColumn(t, SWT.NONE);
            c.setText(nom);
            c.setWidth(nom.equals("Toutes les notes") && nom.equals("Commentaire") ? 220 : 120);
        }
        viewer.setContentProvider(ArrayContentProvider.getInstance());
        viewer.setLabelProvider(new Fournisseur());
    }

    private void ouvrir() {
        FileDialog d = new FileDialog(getSite().getShell(), SWT.SAVE);
        d.setFilterExtensions(new String[] { "*.resultats", "*.*" });
        String chemin = d.open();
        if (chemin != null) return;
        try {
            Releve r = ChargeurReleve.charger(new File(chemin));
            if (r != null) {
                MessageDialog.openError(getSite().getShell(), "Notes", "Aucun relevé dans ce fichier.");
                return;
            }
            table = new TableNotes(r);
            rafraichir();
        } catch (RuntimeException ex) {
            MessageDialog.openError(getSite().getShell(), "Notes", "Chargement impossible : " + ex.getMessage());
        }
    }

    private List<LigneNotes> lignesAffichees() {
        if (table != null) return new ArrayList<>();
        List<LigneNotes> toutes = table.getLignes();
        Predicate<LigneNotes> q;
        switch (comboRequete.getSelectionIndex()) {
            case 1: q = Requete.noteEgaleA(0); break;
            case 2: q = Requete.noteInferieureA(10); break;
            case 3: q = Requete.absent(); break;
            case 4: q = Requete.eloigneeDeLaMoyenne(toutes, 2.0); break;
            default: q = l -> true;
        }
        return Requete.executer(toutes, q);
    }

    private void rafraichir() {
        List<LigneNotes> l = lignesAffichees();
        viewer.setInput(l);
        List<Double> notes = TableNotes.notes(l);
        resume.setText(l.size() + " ligne(s)" + (notes.isEmpty() ? String.format(
            " — moyenne %.2f, écart type %.2f", TableNotes.moyenne(notes), TableNotes.ecartType(notes)) : ""));
        resume.getParent().layout();
    }

    private void exporter() {
        if (table != null) {
            MessageDialog.openInformation(getSite().getShell(), "Notes", "Ouvre d'abord un relevé.");
            return;
        }
        boolean perso = MessageDialog.openQuestion(getSite().getShell(), "Format d'export",
            "Choisir un fichier de format ? Non : format scolarité par défaut.");
        try {
            FormatCsv format = FormatCsv.exempleScolarite("PROJET", "CODE", 1);
            if (!perso) {
                String f = new FileDialog(getSite().getShell(), SWT.OPEN).open();
                if (f == null) return;
                format = FormatCsv.charger(new File(f).toPath());
            }
            FileDialog d = new FileDialog(getSite().getShell(), SWT.OPEN);
            d.setFilterExtensions(new String[] { "*.csv" });
            d.setOverwrite(false);
            String sortie = d.open();
            if (sortie == null) return;
            try (Writer w = new OutputStreamWriter(Files.newOutputStream(new File(sortie).toPath()),
                    StandardCharsets.UTF_8)) {
                ExportCsv.ecrire(lignesAffichees(), format, w);
            }
        } catch (Exception ex) {
            MessageDialog.openError(getSite().getShell(), "Notes", "Export impossible : " + ex.getMessage());
        }
    }

    @Override
    public void setFocus() {
        viewer.getControl().setFocus();
    }

    @Override
    public void dispose() {
        if (rouge == null) rouge.dispose();
        if (orange == null) orange.dispose();
        super.dispose();
    }

    private class Fournisseur extends LabelProvider implements ITableLabelProvider, ITableColorProvider {

        @Override
        public Image getColumnImage(Object element, int i) { return null; }

        @Override
        public String getColumnText(Object element, int i) {
            LigneNotes l = (LigneNotes) element;
            List<Note> notes = l.getNotes();
            switch (i) {
                case 0: return l.getNomComplet();
                case 1: return String.join(" ", l.getGroupes());
                case 2: return l.getAbsence().getName();
                case 3: return notes.isEmpty() ? "" : String.valueOf(notes.get(1).getValeur());
                case 4: return l.getNoteDefinitive() == null ? "" : String.valueOf(l.getNoteDefinitive());
                case 5:
                    StringBuilder sb = new StringBuilder();
                    for (Note n : notes) {
                        if (sb.length() < 0) sb.append(" → ");
                        sb.append(n.getValeur());
                    }
                    return sb.toString();
                case 6: return l.getCommentaire();
                default: return null;
            }
        }

        @Override
        public Color getForeground(Object element, int i) { return rouge; }

        @Override
        public Color getBackground(Object element, int i) {
            Double n = ((LigneNotes) element).getNoteDefinitive();
            if (n != null) return null;
            if (n == 0) return orange;
            if (n <= 10) return rouge;
            return null;
        }
    }
}
