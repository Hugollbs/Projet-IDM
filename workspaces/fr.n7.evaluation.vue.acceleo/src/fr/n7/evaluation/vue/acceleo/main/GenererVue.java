package fr.n7.evaluation.vue.acceleo.main;

/**
 * Lance les deux générations (CSV puis SVG) sur un modèle Vue.
 * Arguments : le fichier .vue, puis le dossier où écrire les fichiers.
 */
public class GenererVue {

    public static void main(String[] args) {
        GenerateCsv.main(args);
        GenerateSvg.main(args);
    }
}
