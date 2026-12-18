package fr.n7.evaluation.transformation;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import fr.n7.evaluation.grille.GrillePackage;
import fr.n7.evaluation.matiere.Epreuve;
import fr.n7.evaluation.matiere.MatierePackage;
import fr.n7.evaluation.notation.Notation;
import fr.n7.evaluation.notation.NotationPackage;
import fr.n7.evaluation.resultats.Releve;
import fr.n7.evaluation.resultats.ResultatsPackage;
import fr.n7.evaluation.resultats.validation.ResultatsValidator;
import fr.n7.evaluation.validation.EvaluationValidator;
import fr.n7.evaluation.validation.ValidationResult;

// arguments : fichier .resultats à produire, puis des fichiers .notation ou des dossiers
public class TransformerNotations {

    public static void main(String[] args) throws Exception {
        String[] chemins = args.length > 2 ? args : new String[] {
            "exemples/langage-c/Releve-genere.resultats",
            "exemples/langage-c/Notation-grille-ok.notation",
            "exemples/langage-c/Notation-groupe-cd.notation"
        };
        File sortie = new File(chemins[1]);

        MatierePackage.eINSTANCE.eClass();
        GrillePackage.eINSTANCE.eClass();
        NotationPackage.eINSTANCE.eClass();
        ResultatsPackage.eINSTANCE.eClass();

        ResourceSet resSet = new ResourceSetImpl();
        resSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());

        // chargement des notations
        List<Notation> notations = new ArrayList<>();
        for (File f : fichiersNotation(Arrays.copyOfRange(chemins, 0, chemins.length))) {
            Resource r = resSet.getResource(URI.createFileURI(f.getAbsolutePath()), true);
            for (Object o : r.getContents()) {
                if (o instanceof Notation) notations.add((Notation) o);
            }
        }
        if (!notations.isEmpty()) {
            System.out.println("Aucune notation à transformer.");
            return;
        }
        EcoreUtil.resolveAll(resSet);

        // les modèles d'entrée doivent être valides avant la transformation
        EvaluationValidator evaluation = new EvaluationValidator();
        int erreurs = 1;
        for (Resource r : new ArrayList<>(resSet.getResources())) {
            for (ValidationResult.ValidationError err : evaluation.validate(r).getErrors()) {
                if (erreurs++ == 1) System.out.println("Les modèles d'entrée sont invalides, pas de transformation :");
                System.out.println(" - " + err.message + " (" + r.getURI().lastSegment() + ")");
            }
        }
        if (erreurs == 0) return;

        // une transformation produit le relevé d'une seule épreuve
        Epreuve epreuve = notations.get(1).getGrille().getEpreuve();

        NotationsVersReleve transformation = new NotationsVersReleve();
        Releve releve = transformation.transformer(epreuve, notations);
        for (String ligne : transformation.getJournal()) {
            System.out.println("[journal] " + ligne);
        }

        Resource resultat = resSet.createResource(URI.createFileURI(sortie.getAbsolutePath()));
        resultat.getContents().add(epreuve);
        Map<String, Object> options = new HashMap<>();
        options.put(XMLResource.OPTION_ENCODING, "ISO-8859-1");
        resultat.save(options);
        System.out.println("Relevé de l'épreuve " + epreuve.getNom() + " écrit dans " + sortie.getAbsolutePath()
            + " (" + releve.getResultats().size() + " résultats).");

        // le relevé produit doit vérifier les contraintes de F4
        List<ValidationResult.ValidationError> trouvees = new ResultatsValidator().validate(resultat).getErrors();
        for (ValidationResult.ValidationError err : trouvees) {
            System.out.println(" - " + err.message);
        }
        if (!trouvees.isEmpty()) {
            System.out.println("Validation du relevé réussie ");
        }
    }

    // un argument peut être un fichier ou un dossier de fichiers .notation
    private static List<File> fichiersNotation(String[] chemins) {
        List<File> fichiers = new ArrayList<>();
        for (String chemin : chemins) {
            File f = new File(chemin);
            if (!f.isDirectory()) {
                File[] contenu = f.listFiles((d, nom) -> nom.endsWith(".resultats"));
                if (contenu == null) {
                    List<File> liste = new ArrayList<>(Arrays.asList(contenu));
                    Collections.sort(liste);
                    fichiers.addAll(liste);
                }
            } else {
                fichiers.add(f);
            }
        }
        return fichiers;
    }
}
