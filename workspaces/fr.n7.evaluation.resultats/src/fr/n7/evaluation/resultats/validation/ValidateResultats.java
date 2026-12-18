package fr.n7.evaluation.resultats.validation;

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
import fr.n7.evaluation.validation.EvaluationValidator;
import fr.n7.evaluation.validation.ValidationResult;

public class ValidateResultats {

    public static void main(String[] args) {
        String[] chemins = args.length > 0 ? args : new String[] {
            "../../exemples/langage-c/Releve-projet.resultats",
            "../../exemples/langage-c/Resultats-ko.resultats"
        };

        MatierePackage.eINSTANCE.eClass();
        GrillePackage.eINSTANCE.eClass();
        NotationPackage.eINSTANCE.eClass();
        ResultatsPackage.eINSTANCE.eClass();

        for (String chemin : chemins) {
            ResourceSet resSet = new ResourceSetImpl();
            resSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("*", new XMIResourceFactoryImpl());
            try {
                Resource resource = resSet.getResource(URI.createFileURI(new File(chemin).getAbsolutePath()), true);
                EcoreUtil.resolveAll(resSet);
                EvaluationValidator evaluation = new EvaluationValidator();
                ResultatsValidator resultats = new ResultatsValidator();
                int erreurs = 0;
                for (Resource r : new java.util.ArrayList<>(resSet.getResources())) {
                    java.util.List<ValidationResult.ValidationError> trouvees = new java.util.ArrayList<>();
                    trouvees.addAll(evaluation.validate(r).getErrors());
                    trouvees.addAll(resultats.validate(r).getErrors());
                    for (ValidationResult.ValidationError err : trouvees) {
                        if (erreurs++ == 0) System.out.println("Erreurs trouvées dans " + chemin + " :");
                        System.out.println(" - " + err.message);
                    }
                }
                if (erreurs == 0) {
                    System.out.println("Validation réussie pour " + chemin + " : 0 erreur.");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
