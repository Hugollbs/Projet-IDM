package fr.n7.evaluation.vue.design;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;

import fr.n7.evaluation.resultats.ResultatEtudiant;
import fr.n7.evaluation.vue.Couleur;
import fr.n7.evaluation.vue.Requete;
import fr.n7.evaluation.vue.Vue;
import fr.n7.evaluation.vue.moteur.ConstructeurRequete;
import fr.n7.evaluation.vue.moteur.MiseEnEvidenceur;

/**
 * The services class used by VSM.
 */
public class Services {

    public String couleurLigne(ResultatEtudiant r) {
        Vue vue = vueDe(r);
        if (vue == null) return "";
        Couleur c = MiseEnEvidenceur.couleur(vue, r);
        return c == null ? "" : c.getName();
    }

    // les étudiants du relevé qui respectent la requête
    public List<ResultatEtudiant> selection(Requete q) {
        List<ResultatEtudiant> res = new ArrayList<>();
        if (!(q.eContainer() instanceof Vue)) return res;
        Vue vue = (Vue) q.eContainer();
        Predicate<ResultatEtudiant> p = ConstructeurRequete.predicat(q, vue.getReleve());
        for (ResultatEtudiant r : vue.getReleve().getResultats()) if (p.test(r)) res.add(r);
        return res;
    }

    private Vue vueDe(ResultatEtudiant r) {
        Resource res = r.eResource();
        ResourceSet rs = res == null ? null : res.getResourceSet();
        if (rs == null) return null;
        for (Resource candidate : rs.getResources()) {
            for (EObject o : candidate.getContents()) {
                if (o instanceof Vue && ((Vue) o).getReleve() == r.eContainer()) return (Vue) o;
            }
        }
        return null;
    }
}
