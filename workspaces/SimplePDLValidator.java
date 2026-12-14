package simplepdl.validation;

import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.eclipse.emf.common.util.BasicDiagnostic;
import org.eclipse.emf.common.util.Diagnostic;
import org.eclipse.emf.common.util.DiagnosticChain;
import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EValidator;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;
import simplepdl.*;
import simplepdl.util.SimplepdlSwitch;

public class SimplePDLValidator extends SimplepdlSwitch<Boolean> implements EValidator {
    private ValidationResult result;
    private final Set<String> taskNames = new HashSet<>();
    private final Set<String> resourceNames = new HashSet<>();

    @Override
    protected boolean isSwitchFor(org.eclipse.emf.ecore.EPackage ePackage) {
        return ePackage == SimplepdlPackage.eINSTANCE || (ePackage != null && SimplepdlPackage.eNS_URI.equals(ePackage.getNsURI()));
    }

    @Override
    public boolean validate(EObject eObject, DiagnosticChain diagnostics, Map<Object, Object> context) {
        if (eObject instanceof simplepdl.Process) {
            ValidationResult res = validate((simplepdl.Process) eObject);
            if (!res.isValid() && diagnostics != null) {
                for (ValidationResult.ValidationError err : res.getErrors()) {
                    diagnostics.add(new BasicDiagnostic(
                        Diagnostic.ERROR,
                        "simplepdl",
                        0,
                        err.message,
                        new Object[] { err.object }
                    ));
                }
            }
            return res.isValid();
        }
        return true;
    }

    @Override
    public boolean validate(EClass eClass, EObject eObject, DiagnosticChain diagnostics, Map<Object, Object> context) {
        return validate(eObject, diagnostics, context);
    }

    @Override
    public boolean validate(EDataType eDataType, Object value, DiagnosticChain diagnostics, Map<Object, Object> context) {
        return true;
    }

    public static void main(String[] args) {
        String defaultPath = "../fr.n7.simplepdl.exemples/simplepdl_valide.xmi";
        if (!new java.io.File(defaultPath).exists()) {
            defaultPath = "fr.n7.simplepdl.exemples/simplepdl_invalide.xmi";
        }
        if (!new java.io.File(defaultPath).exists()) {
            defaultPath = "/Users/hugolelabousse/eclipse-workspace-idm/fr.n7.simplepdl.exemples/simplepdl_invalide.xmi";
        }
        String path = args.length > 0 ? args[0] : defaultPath;
        SimplepdlPackage.eINSTANCE.eClass();
        ResourceSet resSet = new ResourceSetImpl();
        resSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
        resSet.getPackageRegistry().put("http://simplepdl", SimplepdlPackage.eINSTANCE);
        try {
            Resource resource = resSet.getResource(URI.createFileURI(path), true);
            SimplePDLValidator validator = new SimplePDLValidator();
            ValidationResult res = validator.validate(resource);
            if (res.isValid()) {
                System.out.println("Validation SimplePDL réussie pour " + path + " : 0 erreur.");
            } else {
                System.out.println("Erreurs trouvées dans " + path + " :");
                for (ValidationResult.ValidationError err : res.getErrors()) {
                    System.out.println(" - " + err.message);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ValidationResult validate(Resource resource) {
        this.result = new ValidationResult();
        this.taskNames.clear();
        this.resourceNames.clear();
        for (EObject obj : resource.getContents()) {
            this.doSwitch(obj);
        }
        return this.result;
    }

    public ValidationResult validate(simplepdl.Process proc) {
        this.result = new ValidationResult();
        this.taskNames.clear();
        this.resourceNames.clear();
        this.doSwitch(proc);
        return this.result;
    }

    @Override
    public Boolean caseProcess(simplepdl.Process proc) {
        // Le nom doit être non vide
        result.recordIfFailed(proc.getName() != null && !proc.getName().isBlank(), proc, "Le Process doit avoir un nom.");
        for (ProcessElement pe : proc.getProcessElements()) {
            this.doSwitch(pe);
        }
        return true;
    }

    @Override
    public Boolean caseWorkDefinition(WorkDefinition wd) {
        // Non unique 
        result.recordIfFailed(wd.getName() != null && !wd.getName().isBlank(), wd, "Tâche sans nom.");
        result.recordIfFailed(taskNames.add(wd.getName()), wd, "Nom de tâche en double : " + wd.getName());
        for (RessourceRequirement req : wd.getRequirements()) {
            this.doSwitch(req);
        }
        return true;
    }

    @Override
    public Boolean caseWorkSequence(WorkSequence ws) {
        // une tâche ne peut pas dépendre d'elle-même
        result.recordIfFailed(ws.getPredecessor() != null && ws.getSuccessor() != null, ws, "Lien incomplet.");
        if (ws.getPredecessor() != null && ws.getSuccessor() != null) {
            result.recordIfFailed(!ws.getPredecessor().equals(ws.getSuccessor()), ws, 
                "Interdépendance interdite sur " + ws.getPredecessor().getName());
        }
        return true;
    }

    @Override
    public Boolean caseRessources(Ressources res) {
        // Nom unique et quantité disponible >= 0
        result.recordIfFailed(res.getName() != null && !res.getName().isBlank(), res, "Ressource sans nom.");
        result.recordIfFailed(resourceNames.add(res.getName()), res, "Nom de ressource en double : " + res.getName());
        result.recordIfFailed(res.getNbr() >= 0, res, "Quantité disponible négative pour " + res.getName());
        return true;
    }

    @Override
    public Boolean caseRessourceRequirement(RessourceRequirement req) {
        //  La quantité requise >= 0
        result.recordIfFailed(req.getQuantity() > 0, req, "La quantité demandée doit être > 0.");
        result.recordIfFailed(req.getRessource() != null, req, "Exigence sans nom ressource .");
        return true;
    }
}