package simplepdl.manip;

import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.emf.ecore.resource.ResourceSet;
import org.eclipse.emf.ecore.resource.impl.ResourceSetImpl;
import org.eclipse.emf.ecore.xmi.impl.XMIResourceFactoryImpl;

import simplepdl.Process;
import simplepdl.ProcessElement;
import simplepdl.RessourceRequirement;
import simplepdl.Ressources;
import simplepdl.SimplepdlPackage;
import simplepdl.WorkDefinition;
import simplepdl.WorkSequence;

import petriNet.Arc;
import petriNet.Node;
import petriNet.PetriNet;
import petriNet.PetriNetFactory;
import petriNet.PetriNetPackage;
import petriNet.Place;
import petriNet.Transition;
import petriNet.TypeArc;

public class SimplepdlToPetri {

    public static void main(String[] args) {
        String inputPath = args.length > 0 ? args[0] : "../fr.n7.simplepdl.exemples/developpement.xmi";
        String outputPath = args.length > 1 ? args[1] : "../fr.n7.simplepdl.exemples/developpement_petrinet_java.xmi";

        if (args.length == 0 && !new java.io.File(inputPath).exists()) {
            if (new java.io.File("fr.n7.simplepdl.exemples/developpement.xmi").exists()) {
                inputPath = "fr.n7.simplepdl.exemples/developpement.xmi";
                outputPath = "fr.n7.simplepdl.exemples/developpement_petrinet_java.xmi";
            }
        }


        SimplepdlPackage.eINSTANCE.eClass();
        PetriNetPackage.eINSTANCE.eClass();

        ResourceSet resSet = new ResourceSetImpl();
        resSet.getResourceFactoryRegistry().getExtensionToFactoryMap().put("xmi", new XMIResourceFactoryImpl());
        resSet.getPackageRegistry().put("http://simplepdl", SimplepdlPackage.eINSTANCE);
        resSet.getPackageRegistry().put("http://www.example.org/petriNet", PetriNetPackage.eINSTANCE);

        // modele SimplePDL
        Resource resource = resSet.getResource(URI.createFileURI(inputPath), true);
        Process process = (Process) resource.getContents().get(0);

        // Creation reseau de Petri 
        PetriNetFactory factory = PetriNetFactory.eINSTANCE;
        PetriNet net = factory.createPetriNet();
        net.setName(process.getName());

        Resource outResource = resSet.createResource(URI.createFileURI(outputPath));
        outResource.getContents().add(net);

        Map<String, Place> places = new HashMap<>();
        Map<String, Transition> transitions = new HashMap<>();

        // Traduction des WorkDefinition (4 places, 2 transitions, 5 arcs internes)
        for (ProcessElement pe : process.getProcessElements()) {
            if (pe instanceof WorkDefinition) {
                WorkDefinition wd = (WorkDefinition) pe;
                String name = wd.getName().trim();

                Place ready = createPlace(factory, net, name + "_ready", 1);
                Place running = createPlace(factory, net, name + "_running", 0);
                Place started = createPlace(factory, net, name + "_started", 0);
                Place finished = createPlace(factory, net, name + "_finished", 0);

                places.put(name + "_ready", ready);
                places.put(name + "_running", running);
                places.put(name + "_started", started);
                places.put(name + "_finished", finished);

                Transition start = createTransition(factory, net, name + "_start");
                Transition finish = createTransition(factory, net, name + "_finish");

                transitions.put(name + "_start", start);
                transitions.put(name + "_finish", finish);

                createArc(factory, net, ready, start, 1, TypeArc.NORMAL);
                createArc(factory, net, start, running, 1, TypeArc.NORMAL);
                createArc(factory, net, start, started, 1, TypeArc.NORMAL);
                createArc(factory, net, running, finish, 1, TypeArc.NORMAL);
                createArc(factory, net, finish, finished, 1, TypeArc.NORMAL);
            }
        }

        // Ressources
        for (ProcessElement pe : process.getProcessElements()) {
            if (pe instanceof Ressources) {
                Ressources res = (Ressources) pe;
                Place p = createPlace(factory, net, res.getName().trim(), res.getNbr());
                places.put(res.getName().trim(), p);
            }
        }

        // allocations de ressources (requirements)
        for (ProcessElement pe : process.getProcessElements()) {
            if (pe instanceof WorkDefinition) {
                WorkDefinition wd = (WorkDefinition) pe;
                String wdName = wd.getName().trim();
                Transition startTr = transitions.get(wdName + "_start");
                Transition finishTr = transitions.get(wdName + "_finish");

                for (RessourceRequirement req : wd.getRequirements()) {
                    Place resPlace = places.get(req.getRessource().getName().trim());
                    int qty = req.getQuantity();
                    if (resPlace != null && startTr != null && finishTr != null) {
                        createArc(factory, net, resPlace, startTr, qty, TypeArc.NORMAL);
                        createArc(factory, net, finishTr, resPlace, qty, TypeArc.NORMAL);
                    }
                }
            }
        }

        // Traduction des dependances (WorkSequence -> Read-Arcs)
        for (ProcessElement pe : process.getProcessElements()) {
            if (pe instanceof WorkSequence) {
                WorkSequence ws = (WorkSequence) pe;
                String pred = ws.getPredecessor().getName().trim();
                String succ = ws.getSuccessor().getName().trim();

                Place srcPlace = null;
                Transition tgtTr = null;

                switch (ws.getLinkType()) {
                    case START_TO_START:
                        srcPlace = places.get(pred + "_started");
                        tgtTr = transitions.get(succ + "_start");
                        break;
                    case FINISH_TO_START:
                        srcPlace = places.get(pred + "_finished");
                        tgtTr = transitions.get(succ + "_start");
                        break;
                    case START_TO_FINISH:
                        srcPlace = places.get(pred + "_started");
                        tgtTr = transitions.get(succ + "_finish");
                        break;
                    case FINISH_TO_FINISH:
                        srcPlace = places.get(pred + "_finished");
                        tgtTr = transitions.get(succ + "_finish");
                        break;
                }

                if (srcPlace != null && tgtTr != null) {
                    createArc(factory, net, srcPlace, tgtTr, 1, TypeArc.READ_ARC);
                }
            }
        }

        // Sauvegarde du fichier XMI
        try {
            outResource.save(Collections.EMPTY_MAP);
            System.out.println("--> Transformation Java M2M réussie ! Fichier : " + outputPath);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static Place createPlace(PetriNetFactory f, PetriNet net, String name, int jetons) {
        Place p = f.createPlace();
        p.setName(name);
        p.setJetons(jetons);
        net.getProcessElements().add(p);
        return p;
    }

    private static Transition createTransition(PetriNetFactory f, PetriNet net, String name) {
        Transition t = f.createTransition();
        t.setName(name);
        net.getProcessElements().add(t);
        return t;
    }

    private static Arc createArc(PetriNetFactory f, PetriNet net, Node src, Node tgt, int val, TypeArc type) {
        Arc a = f.createArc();
        a.setSource(src);
        a.setTarget(tgt);
        a.setVal(val);
        a.setType(type);
        net.getProcessElements().add(a);
        return a;
    }
}