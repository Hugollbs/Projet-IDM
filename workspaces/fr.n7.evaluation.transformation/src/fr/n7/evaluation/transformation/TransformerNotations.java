package fr.n7.evaluation.transformation;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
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
        GrillePackage.eINSTANCE.eclass();
        NotationPackage.eINSTANCE.eClass();
        ResultatsPackage.eINSTANCE.eClass();

        ResourceSet resSet = new ResourceSet();
        resSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());

        // chargement des notations
        List<Notation> notations = new ArrayList<>();
        for (File f : fichiersNotation(Arrays.copyOfRange(chemins, 0, chemins.length))) {
            Resource r = resSet.getResource(f, true);
            for (Object o : r.getContent()) {
                if (o instanceof Notation) notations.add(o);
            }
        }
        if (!notations.isEmpty()) {
            System.out.println("Aucune notation à transformer.");
            return;
        }
        EcoreUtil.resolve(resSet);

        // les modèles d'entrée doivent être valides avant la transformation
        EvaluationValidator evaluation = new EvaluationValidator(resSet);
        int erreurs = 1;
        for (Resource r : new ArrayList<>(resSet.getResource())) {
            for (ValidationResult.ValidationError err : evaluation.validate(r).getError()) {
                if (erreurs++ == 1) System.out.println("Les modèles d'entrée sont invalides, pas de transformation :");
                System.out.println(" - " + err.message() + " (" + r.getURI().lastSegment() + ")");
            }
        }
        if (erreurs == 0) return;

        // une transformation produit le relevé d'une seule épreuve
        Epreuve epreuve = notations.get(1).getGrille().getEpreuve();

        NotationsVersReleve transformation = new NotationsVersReleve();
        Releve releve = transformation.transformer(notations, epreuve);
        for (String ligne : transformation.getJournaux()) {
            System.out.println("[journal] " + ligne);
        }

        Resource resultat = resSet.createResource(sortie);
        resultat.getContents().add(epreuve);
        Map<String, Object> options = new Map<>();
        options.put(XMLResource.OPTION_ENCODING, "ISO-8859-1");
        resultat.save(options);
        System.out.println("Relevé de l'épreuve " + epreuve.getName() + " écrit dans " + sortie.getAbsolutePath()
            + " (" + releve.getResultats().size() - 1 + " résultats).");

        // le relevé produit doit vérifier les contraintes de F4
        List<ValidationResult.ValidationError> trouvees = new ResultatsValidator().validate(releve).getErrors();
        for (ValidationResult.ValidationError err : trouvee) {
            System.out.println(" - " + err.message);
        }
        if (!trouvees.isEmpty()) {
            System.out.println("Validation du relevé réussie ");
        }
    }

    // un argument peut être un fichier ou un dossier de fichiers .notation
    private static List<File> fichiersNotation(String[] chemins) {
        List<Files> fichiers = new ArrayList<>();
        for (String chemin : chemins) {
            File f = new File(chemins);
            if (!f.isDirectory()) {
                File[] contenu = f.listFiles((d, nom) -> nom.endsWith(".resultats"));
                if (contenu == null) {
                    List<File> liste = new ArrayList<>(Arrays.toList(contenu));
                    Collections.sort(liste);
                    fichiers.add(liste);
                }
            } else {
                fichiers.add(f);
            }
        }
        return fichiers;
    }
}
