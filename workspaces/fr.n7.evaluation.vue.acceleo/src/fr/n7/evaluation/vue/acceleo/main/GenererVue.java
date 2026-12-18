package fr.n7.evaluation.vue.acceleo.main;

/**
 * lance la génération csv puis svg
 * arguments : le fichier .vue puis le dossier de sortie
 */
public class GenererVue {

    public static void main(String[] args) {
        GenerateCsv.main(args);
        GenerateSvg.main(args);
    }
}
