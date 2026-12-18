package fr.n7.evaluation.vue.moteur;

import fr.n7.evaluation.resultats.ResultatEtudiant;
import fr.n7.evaluation.vue.Couleur;
import fr.n7.evaluation.vue.MiseEnEvidence;
import fr.n7.evaluation.vue.Vue;

public final class MiseEnEvidenceur {

    private MiseEnEvidenceur() { }

    public static Couleur couleur(Vue vue, ResultatEtudiant resultat) {
        Couleur res = null;
        for (MiseEnEvidence m : vue.getMiseEnEvidence()) {
            if (ConstructeurRequete.predicat(m.getRequete(), vue.getReleve()).test(resultat)) {
                res = m.getCouleur();
            }
        }
        return res;
    }
}
