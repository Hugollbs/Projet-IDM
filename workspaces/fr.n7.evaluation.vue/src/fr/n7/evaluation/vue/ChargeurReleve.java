package fr.n7.evaluation.vue;

import java.io.File;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import fr.n7.evaluation.matiere.MatierePackage;
import fr.n7.evaluation.notation.NotationPackage;
import fr.n7.evaluation.resultats.Releve;
import fr.n7.evaluation.resultats.ResultatsPackage;

public final class ChargeurReleve {

    private ChargeurReleve() { }

    public static Releve charger(File fichier) {
        MatierePackage.eINSTANCE.eClass();
        NotationPackage.eINSTANCE.eClass();
        ResultatsPackage.eINSTANCE.eClass();

        ResourceSet resSet = new ResourceSetImpl();
        resSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("*", new XMIResourceFactoryImpl());
        Resource res = resSet.getResource(URI.createFileURI(fichier.getAbsolutePath()), true);
        EcoreUtil.resolveAll(resSet);
        for (EObject o : res.getContents()) {
            if (o instanceof Releve) return (Releve) o;
        }
        return null;
    }
}
