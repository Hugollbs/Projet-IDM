package fr.n7.evaluation.vue.validation;

import java.io.File;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import fr.n7.evaluation.grille.GrillePackage;
import fr.n7.evaluation.matiere.MatierePackage;
import fr.n7.evaluation.notation.NotationPackage;
import fr.n7.evaluation.resultats.ResultatsPackage;
import fr.n7.evaluation.validation.ValidationResult;
import fr.n7.evaluation.vue.VuePackage;

public class ValidateVue {

    public static void main(String[] args) {
        String[] chemins = args.length > 0 ? args : new String[] {
            "exemples/langage-c/Vue-projet.vue",
            "exemples/langage-c/Vue-projet-ko.vue"
        };

        MatierePackage.eINSTANCE.eClass();
        GrillePackage.eINSTANCE.eClass();
        NotationPackage.eINSTANCE.eClass();
        ResultatsPackage.eINSTANCE.eClass();
        VuePackage.eINSTANCE.eClass();

        for (String chemin : chemins) {
            ResourceSet resSet = new ResourceSetImpl();
            resSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("*", new XMIResourceFactoryImpl());
            try {
                Resource resource = resSet.getResource(URI.createFileURI(new File(chemin).getAbsolutePath()), true);
                EcoreUtil.resolveAll(resSet);
                VueValidator validator = new VueValidator();
                int erreurs = 0;
                for (ValidationResult.ValidationError err : validator.validate(resource).getErrors()) {
                    if (erreurs++ == 0) System.out.println("Erreurs dans " + chemin + " :");
                    System.out.println(" - " + err.message);
                }
                if (erreurs == 0) {
                    System.out.println("Validation  " + chemin + " réussie");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
