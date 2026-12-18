package fr.n7.evaluation.vue.acceleo.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.util.EcoreUtil;

import fr.n7.evaluation.matiere.Elements;
import fr.n7.evaluation.matiere.Etudiant;
import fr.n7.evaluation.matiere.Groupe;
import fr.n7.evaluation.matiere.Matiere;
import fr.n7.evaluation.matiere.MetaDonnee;
import fr.n7.evaluation.resultats.Releve;
import fr.n7.evaluation.resultats.ResultatEtudiant;
import fr.n7.evaluation.vue.ColonneExport;
import fr.n7.evaluation.vue.FormatExport;
import fr.n7.evaluation.vue.Graphique;
import fr.n7.evaluation.vue.Histogramme;
import fr.n7.evaluation.vue.Requete;
import fr.n7.evaluation.vue.Secteurs;
import fr.n7.evaluation.vue.SourceNote;
import fr.n7.evaluation.vue.Vue;
import fr.n7.evaluation.vue.moteur.ConstructeurRequete;

public class ServicesVue {

    private static final double NOTE_MAX = 20.0;


    /** les étudiants du relevé qui respectent le filtre du format */
    public List<ResultatEtudiant> lignes(Vue vue, FormatExport format) {
        return filtrer(vue.getReleve(), format.getFiltre());
    }

    /** la valeur d'une cellule, entre guillemets si elle contient le séparateur */
    public String cellule(FormatExport format, ColonneExport colonne, ResultatEtudiant r) {
        String valeur;
        switch (colonne.getType()) {
            case CONSTANTE: valeur = colonne.getValeur(); break;
            case NOM: valeur = r.getEtudiant().getNom(); break;
            case PRENOM: valeur = r.getEtudiant().getPrenom(); break;
            case META_DONNEE: valeur = metaDonnee(r.getEtudiant(), colonne.getValeur()); break;
            case GROUPE: valeur = groupes(r.getEtudiant()); break;
            case NOTE: valeur = note(r, format.getSource(), colonne.isNormaliser()); break;
            case ABSENCE: valeur = r.getAbsence().getLiteral(); break;
            case COMMENTAIRE: valeur = r.getCommentaire(); break;
            default: valeur = "";
        }
        return proteger(valeur == null ? "" : valeur, format.getSeparateur());
    }

    private String proteger(String s, String separateur) {
        if (s.contains(separateur) || s.contains("\"") || s.contains("\n")) {
            return "\"" + s.replace("\"", "\"\"") + "\"";
        }
        return s;
    }

    private String metaDonnee(Elements e, String cle) {
        for (MetaDonnee m : e.getMetaDonnees()) if (m.getCle().equals(cle)) return m.getValeur();
        return "";
    }

    /** les noms des groupes de l'étudiant, du plus grand au plus petit */
    private String groupes(Etudiant e) {
        List<String> noms = new ArrayList<>();
        EObject racine = EcoreUtil.getRootContainer(e);
        if (racine instanceof Matiere) for (Groupe g : ((Matiere) racine).getGroupes()) collecter(g, e, noms);
        return String.join(" ", noms);
    }

    private void collecter(Groupe g, Etudiant e, List<String> noms) {
        if (!g.getEtudiants().contains(e)) return;
        noms.add(g.getNom());
        for (Groupe sg : g.getSousGroupes()) collecter(sg, e, noms);
    }

    private String note(ResultatEtudiant r, SourceNote source, boolean normaliser) {
        Double n = ConstructeurRequete.note(r, source);
        if (n == null) return "";
        double v = normaliser ? Math.round(n * 4) / 4.0 : n;
        String s = String.format(Locale.ROOT, "%.3f", v);
        s = s.contains(".") ? s.replaceAll("0+$", "").replaceAll("\\.$", "") : s;
        return s;
    }


    private List<ResultatEtudiant> filtrer(Releve releve, Requete filtre) {
        Predicate<ResultatEtudiant> p = ConstructeurRequete.predicat(filtre, releve);
        List<ResultatEtudiant> res = new ArrayList<>();
        for (ResultatEtudiant r : releve.getResultats()) if (p.test(r)) res.add(r);
        return res;
    }

    private List<Double> notes(Vue vue, Graphique g) {
        List<Double> notes = new ArrayList<>();
        for (ResultatEtudiant r : filtrer(vue.getReleve(), g.getFiltre())) {
            Double n = ConstructeurRequete.note(r, g.getSource());
            if (n != null) notes.add(n);
        }
        return notes;
    }

    private static String f(double d) {
        return String.format(Locale.ROOT, "%.1f", d);
    }

    private static final String[] COULEURS = { "#4a7ab5", "#e08a3c", "#5b9a5b", "#9b6bb0", "#c85a4a", "#7a7a7a" };

    /** les groupes de la catégorie demandée (TD, TP...), une série par groupe */
    private List<Groupe> series(Vue vue, Histogramme h) {
        List<Groupe> res = new ArrayList<>();
        String categorie = h.getCategorieDecoupage();
        if (categorie == null || categorie.isEmpty() || vue.getReleve().getEpreuve() == null) return res;
        EObject racine = EcoreUtil.getRootContainer(vue.getReleve().getEpreuve());
        if (racine instanceof Matiere) for (Groupe g : ((Matiere) racine).getGroupes()) trouver(g, categorie, res);
        return res;
    }

    private void trouver(Groupe g, String categorie, List<Groupe> res) {
        if (categorie.equals(g.getCategorie())) res.add(g);
        for (Groupe sg : g.getSousGroupes()) trouver(sg, categorie, res);
    }

    /** les éléments svg de l'histogramme, une barre par intervalle et par série */
    public List<String> barres(Vue vue, Histogramme h) {
        double largeur = h.getLargeurIntervalle();
        int n = (int) Math.ceil(NOTE_MAX / largeur);
        List<Groupe> series = series(vue, h);
        int k = Math.max(1, series.size());
        int[][] effectifs = new int[k][n];
        for (ResultatEtudiant r : filtrer(vue.getReleve(), h.getFiltre())) {
            Double note = ConstructeurRequete.note(r, h.getSource());
            if (note == null) continue;
            int i = Math.min(n - 1, (int) Math.floor(note / largeur));
            if (series.isEmpty()) effectifs[0][i]++;
            else for (int j = 0; j < k; j++) if (contient(series.get(j), r.getEtudiant())) effectifs[j][i]++;
        }
        int max = 1;
        for (int[] serie : effectifs) for (int e : serie) max = Math.max(max, e);
        double zone = 280, base = 330, pas = 520.0 / n, barre = (pas - 4) / k;
        List<String> res = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            double x = 60 + i * pas;
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < k; j++) {
                double hauteur = zone * effectifs[j][i] / max;
                double xb = x + 2 + j * barre;
                sb.append("<rect x=\"" + f(xb) + "\" y=\"" + f(base - hauteur) + "\" width=\"" + f(barre)
                    + "\" height=\"" + f(hauteur) + "\" fill=\"" + COULEURS[j % COULEURS.length] + "\"/>");
                if (effectifs[j][i] > 0) sb.append("<text x=\"" + f(xb + barre / 2) + "\" y=\"" + f(base - hauteur - 4)
                    + "\" text-anchor=\"middle\" font-size=\"10\">" + effectifs[j][i] + "</text>");
            }
            sb.append("<text x=\"" + f(x + pas / 2) + "\" y=\"350\" text-anchor=\"middle\" font-size=\"10\">"
                + f(i * largeur).replace(".0", "") + "-" + f(Math.min(NOTE_MAX, (i + 1) * largeur)).replace(".0", "")
                + "</text>");
            res.add(sb.toString());
        }
        for (int j = 0; j < series.size(); j++) {
            res.add("<rect x=\"600\" y=\"" + (60 + 22 * j) + "\" width=\"12\" height=\"12\" fill=\""
                + COULEURS[j % COULEURS.length] + "\"/><text x=\"618\" y=\"" + (71 + 22 * j)
                + "\" font-size=\"12\">" + series.get(j).getNom() + "</text>");
        }
        return res;
    }

    private boolean contient(Groupe g, Etudiant e) {
        if (g.getEtudiants().contains(e)) return true;
        for (Groupe sg : g.getSousGroupes()) if (contient(sg, e)) return true;
        return false;
    }

    /** les éléments svg du camembert, réussite ou échec par rapport au seuil */
    public List<String> secteurs(Vue vue, Secteurs s) {
        int reussite = 0, echec = 0;
        for (double note : notes(vue, s)) if (note >= s.getSeuilReussite()) reussite++; else echec++;
        int total = reussite + echec;
        List<String> res = new ArrayList<>();
        double cx = 200, cy = 200, r = 120;
        String[] couleurs = { "#5b9a5b", "#c85a4a" };
        String[] noms = { "Réussite", "Échec" };
        int[] valeurs = { reussite, echec };
        double debut = -Math.PI / 2;
        for (int i = 0; i < 2; i++) {
            if (valeurs[i] == 0) continue;
            double angle = 2 * Math.PI * valeurs[i] / total;
            String forme;
            if (valeurs[i] == total) {
                forme = "<circle cx=\"" + f(cx) + "\" cy=\"" + f(cy) + "\" r=\"" + f(r) + "\" fill=\"" + couleurs[i] + "\"/>";
            } else {
                double fin = debut + angle;
                forme = "<path d=\"M " + f(cx) + " " + f(cy) + " L " + f(cx + r * Math.cos(debut)) + " "
                    + f(cy + r * Math.sin(debut)) + " A " + f(r) + " " + f(r) + " 0 " + (angle > Math.PI ? 1 : 0)
                    + " 1 " + f(cx + r * Math.cos(fin)) + " " + f(cy + r * Math.sin(fin)) + " Z\" fill=\""
                    + couleurs[i] + "\"/>";
            }
            res.add(forme);
            debut += angle;
        }
        for (int i = 0; i < 2; i++) {
            res.add("<rect x=\"360\" y=\"" + (150 + 26 * i) + "\" width=\"14\" height=\"14\" fill=\"" + couleurs[i] + "\"/>"
                + "<text x=\"382\" y=\"" + (162 + 26 * i) + "\" font-size=\"13\">" + noms[i] + " : " + valeurs[i] + "</text>");
        }
        return res;
    }
}
