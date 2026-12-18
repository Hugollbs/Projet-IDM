package fr.n7.evaluation.transformation;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.util.EcoreUtil;
import org.eclipse.emf.ecore.xmi.XMLResource;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import fr.n7.evaluation.grille.Critere;
import fr.n7.evaluation.grille.EvaluationAutomatique;
import fr.n7.evaluation.grille.GrillePackage;
import fr.n7.evaluation.grille.Rubrique;
import fr.n7.evaluation.matiere.MatierePackage;
import fr.n7.evaluation.notation.EvaluationCritere;
import fr.n7.evaluation.notation.Notation;
import fr.n7.evaluation.notation.NotationFactory;
import fr.n7.evaluation.notation.NotationPackage;
import fr.n7.evaluation.notation.Origine;
import fr.n7.evaluation.resultats.ResultatsPackage;
import fr.n7.evaluation.validation.EvaluationValidator;
import fr.n7.evaluation.validation.ValidationResult;

public class EvaluerRendu {

    public static void main(String[] args) throws Exception {
        File entree = new File(args[0]);
        File rendu = new File(args[1]);
        File sortie = new File(args.length > 2 ? args[2] : args[0]);

        MatierePackage.eINSTANCE.eClass();
        GrillePackage.eINSTANCE.eClass();
        NotationPackage.eINSTANCE.eClass();
        ResultatsPackage.eINSTANCE.eClass();

        ResourceSet resSet = new ResourceSetImpl();
        resSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("*", new XMIResourceFactoryImpl());
        Resource source = resSet.getResource(URI.createFileURI(entree.getAbsolutePath()), true);
        EcoreUtil.resolveAll(resSet);
        Notation notation = (Notation) source.getContents().get(0);

        int evalues = evaluer(notation, rendu);

        Resource resultat = source;
        if (!sortie.equals(entree)) {
            resultat = resSet.createResource(URI.createFileURI(sortie.getAbsolutePath()));
            resultat.getContents().add(notation);
        }
        Map<String, Object> options = new HashMap<>();
        options.put(XMLResource.OPTION_ENCODING, "UTF-8");
        resultat.save(options);
        System.out.println(evalues + " critère(s) évalué(s) automatiquement, notation écrite dans " + sortie.getAbsolutePath());

        List<ValidationResult.ValidationError> erreurs = new EvaluationValidator().validate(resultat).getErrors();
        for (ValidationResult.ValidationError err : erreurs) System.out.println(" - " + err.message);
        if (erreurs.isEmpty()) System.out.println("Validation de la notation réussie ");
    }

    public static int evaluer(Notation notation, File rendu) throws Exception {
        int evalues = 0;
        for (Critere c : criteres(notation.getGrille().getRubriques())) {
            EvaluationAutomatique auto = c.getEvaluationAutomatique();
            if (!c.isAutomatique() || auto == null) continue;
            String valeur = executer(auto, rendu);
            if (valeur == null) {
                System.out.println(c.getNom() + " : aucune valeur extraite de la trace");
                continue;
            }
            EvaluationCritere e = existante(notation, c);
            e.setValeur(valeur);
            e.setNotApplicable(false);
            e.setOrigine(Origine.AUTOMATIQUE);
            System.out.println(c.getNom() + " : " + valeur);
            evalues++;
        }
        return evalues;
    }

    private static List<Critere> criteres(List<Rubrique> rubriques) {
        List<Critere> criteres = new ArrayList<>();
        for (Rubrique r : rubriques) {
            criteres.addAll(r.getCriteres());
            criteres.addAll(criteres(r.getSousRubriques()));
        }
        return criteres;
    }

    private static EvaluationCritere existante(Notation notation, Critere c) {
        for (EvaluationCritere e : notation.getEvaluations()) {
            if (e.getCritere() == c) return e;
        }
        EvaluationCritere e = NotationFactory.eINSTANCE.createEvaluationCritere();
        e.setCritere(c);
        notation.getEvaluations().add(e);
        return e;
    }

    private static String executer(EvaluationAutomatique auto, File rendu) throws IOException, InterruptedException {
        Process p = new ProcessBuilder("sh", auto.getScript()).directory(rendu).redirectErrorStream(true).start();
        String sortie = new String(p.getInputStream().readAllBytes(), StandardCharsets.UTF_8);
        if (!p.waitFor(60, TimeUnit.SECONDS)) {
            p.destroyForcibly();
            throw new IOException("le script " + auto.getScript() + " dépasse 60 secondes");
        }
        File fichier = auto.getTraceFichier() == null ? null : new File(rendu, auto.getTraceFichier());
        String trace = fichier != null && fichier.isFile() ? Files.readString(fichier.toPath()) : sortie;

        String[] regle = auto.getRegleExtraction().trim().split("\\s+", 2);
        String argument = regle.length > 1 ? regle[1] : "";
        switch (regle[0].toLowerCase()) {
            case "exit":
                return String.valueOf(p.exitValue() == Integer.parseInt(argument));
            case "contient":
                return String.valueOf(trace.contains(argument));
            case "absent":
                return String.valueOf(!trace.contains(argument));
            case "regex":
                Matcher m = Pattern.compile(argument).matcher(trace);
                if (!m.find()) return null;
                return m.groupCount() > 0 ? m.group(1) : m.group();
            default:
                throw new IllegalArgumentException("règle d'extraction inconnue : " + auto.getRegleExtraction());
        }
    }
}
