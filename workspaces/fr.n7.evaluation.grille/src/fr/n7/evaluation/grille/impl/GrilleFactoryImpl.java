/**
 */
package fr.n7.evaluation.grille.impl;

import fr.n7.evaluation.grille.*;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class GrilleFactoryImpl extends EFactoryImpl implements GrilleFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static GrilleFactory init() {
		try {
			GrilleFactory theGrilleFactory = (GrilleFactory)EPackage.Registry.INSTANCE.getEFactory(GrillePackage.eNS_URI);
			if (theGrilleFactory != null) {
				return theGrilleFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new GrilleFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public GrilleFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
			case GrillePackage.RUBRIQUE: return createRubrique();
			case GrillePackage.GRILLE: return createGrille();
			case GrillePackage.CRITERE: return createCritere();
			case GrillePackage.ECHELLE_BOOLEENNE: return createEchelleBooleenne();
			case GrillePackage.ECHELLE_ENUMEREE: return createEchelleEnumeree();
			case GrillePackage.ECHELLE_INTERVALLE: return createEchelleIntervalle();
			case GrillePackage.NIVEAU: return createNiveau();
			case GrillePackage.EVALUATION_AUTOMATIQUE: return createEvaluationAutomatique();
			default:
				throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Rubrique createRubrique() {
		RubriqueImpl rubrique = new RubriqueImpl();
		return rubrique;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Grille createGrille() {
		GrilleImpl grille = new GrilleImpl();
		return grille;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Critere createCritere() {
		CritereImpl critere = new CritereImpl();
		return critere;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EchelleBooleenne createEchelleBooleenne() {
		EchelleBooleenneImpl echelleBooleenne = new EchelleBooleenneImpl();
		return echelleBooleenne;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EchelleEnumeree createEchelleEnumeree() {
		EchelleEnumereeImpl echelleEnumeree = new EchelleEnumereeImpl();
		return echelleEnumeree;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EchelleIntervalle createEchelleIntervalle() {
		EchelleIntervalleImpl echelleIntervalle = new EchelleIntervalleImpl();
		return echelleIntervalle;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Niveau createNiveau() {
		NiveauImpl niveau = new NiveauImpl();
		return niveau;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EvaluationAutomatique createEvaluationAutomatique() {
		EvaluationAutomatiqueImpl evaluationAutomatique = new EvaluationAutomatiqueImpl();
		return evaluationAutomatique;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public GrillePackage getGrillePackage() {
		return (GrillePackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static GrillePackage getPackage() {
		return GrillePackage.eINSTANCE;
	}

} //GrilleFactoryImpl
