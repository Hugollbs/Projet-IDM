/**
 */
package grille.impl;

import fr.n7.evaluation.matiere.MatierePackage;

import fr.n7.evaluation.notation.NotationPackage;

import fr.n7.evaluation.notation.impl.NotationPackageImpl;

import grille.Critere;
import grille.Echelle;
import grille.EchelleBooleenne;
import grille.EchelleEnumeree;
import grille.EchelleIntervalle;
import grille.EvaluationAutomatique;
import grille.Grille;
import grille.GrilleFactory;
import grille.GrillePackage;
import grille.Niveau;
import grille.Rubrique;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.eclipse.emf.ecore.impl.EPackageImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class GrillePackageImpl extends EPackageImpl implements GrillePackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass rubriqueEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass grilleEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass critereEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass echelleEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass echelleBooleenneEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass echelleEnumereeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass echelleIntervalleEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass niveauEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass evaluationAutomatiqueEClass = null;

	/**
	 * Creates an instance of the model <b>Package</b>, registered with
	 * {@link org.eclipse.emf.ecore.EPackage.Registry EPackage.Registry} by the package
	 * package URI value.
	 * <p>Note: the correct way to create the package is via the static
	 * factory method {@link #init init()}, which also performs
	 * initialization of the package, or returns the registered package,
	 * if one already exists.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see org.eclipse.emf.ecore.EPackage.Registry
	 * @see grille.GrillePackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private GrillePackageImpl() {
		super(eNS_URI, GrilleFactory.eINSTANCE);
	}
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static boolean isInited = false;

	/**
	 * Creates, registers, and initializes the <b>Package</b> for this model, and for any others upon which it depends.
	 *
	 * <p>This method is used to initialize {@link GrillePackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static GrillePackage init() {
		if (isInited) return (GrillePackage)EPackage.Registry.INSTANCE.getEPackage(GrillePackage.eNS_URI);

		// Obtain or create and register package
		Object registeredGrillePackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		GrillePackageImpl theGrillePackage = registeredGrillePackage instanceof GrillePackageImpl ? (GrillePackageImpl)registeredGrillePackage : new GrillePackageImpl();

		isInited = true;

		// Initialize simple dependencies
		MatierePackage.eINSTANCE.eClass();

		// Obtain or create and register interdependencies
		Object registeredPackage = EPackage.Registry.INSTANCE.getEPackage(NotationPackage.eNS_URI);
		NotationPackageImpl theNotationPackage = (NotationPackageImpl)(registeredPackage instanceof NotationPackageImpl ? registeredPackage : NotationPackage.eINSTANCE);

		// Create package meta-data objects
		theGrillePackage.createPackageContents();
		theNotationPackage.createPackageContents();

		// Initialize created meta-data
		theGrillePackage.initializePackageContents();
		theNotationPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theGrillePackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(GrillePackage.eNS_URI, theGrillePackage);
		return theGrillePackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRubrique() {
		return rubriqueEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRubrique_Nom() {
		return (EAttribute)rubriqueEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRubrique_Coefficient() {
		return (EAttribute)rubriqueEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getRubrique_SousRubriques() {
		return (EReference)rubriqueEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getRubrique_Criteres() {
		return (EReference)rubriqueEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getGrille() {
		return grilleEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getGrille_Nom() {
		return (EAttribute)grilleEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getGrille_NoteMax() {
		return (EAttribute)grilleEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getGrille_Epreuve() {
		return (EReference)grilleEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getGrille_Rubriques() {
		return (EReference)grilleEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getGrille_Echelles() {
		return (EReference)grilleEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getCritere() {
		return critereEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCritere_Nom() {
		return (EAttribute)critereEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCritere_Coefficient() {
		return (EAttribute)critereEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getCritere_Automatique() {
		return (EAttribute)critereEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getCritere_Echelle() {
		return (EReference)critereEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getCritere_EvaluationAutomatique() {
		return (EReference)critereEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getEchelle() {
		return echelleEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEchelle_Nom() {
		return (EAttribute)echelleEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEchelle_NaAutorise() {
		return (EAttribute)echelleEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getEchelleBooleenne() {
		return echelleBooleenneEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEchelleBooleenne_Vrai() {
		return (EAttribute)echelleBooleenneEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEchelleBooleenne_Faux() {
		return (EAttribute)echelleBooleenneEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getEchelleEnumeree() {
		return echelleEnumereeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getEchelleEnumeree_Niveaux() {
		return (EReference)echelleEnumereeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getEchelleIntervalle() {
		return echelleIntervalleEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEchelleIntervalle_Min() {
		return (EAttribute)echelleIntervalleEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEchelleIntervalle_Max() {
		return (EAttribute)echelleIntervalleEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getNiveau() {
		return niveauEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getNiveau_Label() {
		return (EAttribute)niveauEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getNiveau_Valeur() {
		return (EAttribute)niveauEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getEvaluationAutomatique() {
		return evaluationAutomatiqueEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEvaluationAutomatique_Script() {
		return (EAttribute)evaluationAutomatiqueEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEvaluationAutomatique_TraceFichier() {
		return (EAttribute)evaluationAutomatiqueEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getEvaluationAutomatique_RegleExtraction() {
		return (EAttribute)evaluationAutomatiqueEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public GrilleFactory getGrilleFactory() {
		return (GrilleFactory)getEFactoryInstance();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isCreated = false;

	/**
	 * Creates the meta-model objects for the package.  This method is
	 * guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void createPackageContents() {
		if (isCreated) return;
		isCreated = true;

		// Create classes and their features
		rubriqueEClass = createEClass(RUBRIQUE);
		createEAttribute(rubriqueEClass, RUBRIQUE__NOM);
		createEAttribute(rubriqueEClass, RUBRIQUE__COEFFICIENT);
		createEReference(rubriqueEClass, RUBRIQUE__SOUS_RUBRIQUES);
		createEReference(rubriqueEClass, RUBRIQUE__CRITERES);

		grilleEClass = createEClass(GRILLE);
		createEAttribute(grilleEClass, GRILLE__NOM);
		createEAttribute(grilleEClass, GRILLE__NOTE_MAX);
		createEReference(grilleEClass, GRILLE__EPREUVE);
		createEReference(grilleEClass, GRILLE__RUBRIQUES);
		createEReference(grilleEClass, GRILLE__ECHELLES);

		critereEClass = createEClass(CRITERE);
		createEAttribute(critereEClass, CRITERE__NOM);
		createEAttribute(critereEClass, CRITERE__COEFFICIENT);
		createEAttribute(critereEClass, CRITERE__AUTOMATIQUE);
		createEReference(critereEClass, CRITERE__ECHELLE);
		createEReference(critereEClass, CRITERE__EVALUATION_AUTOMATIQUE);

		echelleEClass = createEClass(ECHELLE);
		createEAttribute(echelleEClass, ECHELLE__NOM);
		createEAttribute(echelleEClass, ECHELLE__NA_AUTORISE);

		echelleBooleenneEClass = createEClass(ECHELLE_BOOLEENNE);
		createEAttribute(echelleBooleenneEClass, ECHELLE_BOOLEENNE__VRAI);
		createEAttribute(echelleBooleenneEClass, ECHELLE_BOOLEENNE__FAUX);

		echelleEnumereeEClass = createEClass(ECHELLE_ENUMEREE);
		createEReference(echelleEnumereeEClass, ECHELLE_ENUMEREE__NIVEAUX);

		echelleIntervalleEClass = createEClass(ECHELLE_INTERVALLE);
		createEAttribute(echelleIntervalleEClass, ECHELLE_INTERVALLE__MIN);
		createEAttribute(echelleIntervalleEClass, ECHELLE_INTERVALLE__MAX);

		niveauEClass = createEClass(NIVEAU);
		createEAttribute(niveauEClass, NIVEAU__LABEL);
		createEAttribute(niveauEClass, NIVEAU__VALEUR);

		evaluationAutomatiqueEClass = createEClass(EVALUATION_AUTOMATIQUE);
		createEAttribute(evaluationAutomatiqueEClass, EVALUATION_AUTOMATIQUE__SCRIPT);
		createEAttribute(evaluationAutomatiqueEClass, EVALUATION_AUTOMATIQUE__TRACE_FICHIER);
		createEAttribute(evaluationAutomatiqueEClass, EVALUATION_AUTOMATIQUE__REGLE_EXTRACTION);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private boolean isInitialized = false;

	/**
	 * Complete the initialization of the package and its meta-model.  This
	 * method is guarded to have no affect on any invocation but its first.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public void initializePackageContents() {
		if (isInitialized) return;
		isInitialized = true;

		// Initialize package
		setName(eNAME);
		setNsPrefix(eNS_PREFIX);
		setNsURI(eNS_URI);

		// Obtain other dependent packages
		MatierePackage theMatierePackage = (MatierePackage)EPackage.Registry.INSTANCE.getEPackage(MatierePackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		rubriqueEClass.getESuperTypes().add(theMatierePackage.getElements());
		grilleEClass.getESuperTypes().add(theMatierePackage.getElements());
		critereEClass.getESuperTypes().add(theMatierePackage.getElements());
		echelleBooleenneEClass.getESuperTypes().add(this.getEchelle());
		echelleEnumereeEClass.getESuperTypes().add(this.getEchelle());
		echelleIntervalleEClass.getESuperTypes().add(this.getEchelle());

		// Initialize classes, features, and operations; add parameters
		initEClass(rubriqueEClass, Rubrique.class, "Rubrique", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getRubrique_Nom(), ecorePackage.getEString(), "nom", null, 0, 1, Rubrique.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRubrique_Coefficient(), ecorePackage.getEDouble(), "coefficient", "1", 0, 1, Rubrique.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getRubrique_SousRubriques(), this.getRubrique(), null, "sousRubriques", null, 0, -1, Rubrique.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getRubrique_Criteres(), this.getCritere(), null, "criteres", null, 0, -1, Rubrique.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(grilleEClass, Grille.class, "Grille", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getGrille_Nom(), ecorePackage.getEString(), "nom", null, 0, 1, Grille.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getGrille_NoteMax(), ecorePackage.getEDouble(), "noteMax", "20", 0, 1, Grille.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getGrille_Epreuve(), theMatierePackage.getEpreuve(), null, "epreuve", null, 1, 1, Grille.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getGrille_Rubriques(), this.getRubrique(), null, "rubriques", null, 1, -1, Grille.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getGrille_Echelles(), this.getEchelle(), null, "echelles", null, 0, -1, Grille.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(critereEClass, Critere.class, "Critere", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getCritere_Nom(), ecorePackage.getEString(), "nom", null, 0, 1, Critere.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCritere_Coefficient(), ecorePackage.getEDouble(), "coefficient", null, 0, 1, Critere.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getCritere_Automatique(), ecorePackage.getEBoolean(), "automatique", null, 0, 1, Critere.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getCritere_Echelle(), this.getEchelle(), null, "echelle", null, 1, 1, Critere.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getCritere_EvaluationAutomatique(), this.getEvaluationAutomatique(), null, "evaluationAutomatique", null, 0, 1, Critere.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(echelleEClass, Echelle.class, "Echelle", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getEchelle_Nom(), ecorePackage.getEString(), "nom", null, 0, 1, Echelle.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEchelle_NaAutorise(), ecorePackage.getEBoolean(), "naAutorise", null, 0, 1, Echelle.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(echelleBooleenneEClass, EchelleBooleenne.class, "EchelleBooleenne", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getEchelleBooleenne_Vrai(), ecorePackage.getEDouble(), "vrai", "1", 0, 1, EchelleBooleenne.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEchelleBooleenne_Faux(), ecorePackage.getEDouble(), "faux", "0", 0, 1, EchelleBooleenne.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(echelleEnumereeEClass, EchelleEnumeree.class, "EchelleEnumeree", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getEchelleEnumeree_Niveaux(), this.getNiveau(), null, "niveaux", null, 2, -1, EchelleEnumeree.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(echelleIntervalleEClass, EchelleIntervalle.class, "EchelleIntervalle", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getEchelleIntervalle_Min(), ecorePackage.getEDouble(), "min", null, 0, 1, EchelleIntervalle.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEchelleIntervalle_Max(), ecorePackage.getEDouble(), "max", null, 0, 1, EchelleIntervalle.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(niveauEClass, Niveau.class, "Niveau", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getNiveau_Label(), ecorePackage.getEString(), "label", null, 0, 1, Niveau.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getNiveau_Valeur(), ecorePackage.getEDouble(), "valeur", null, 0, 1, Niveau.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(evaluationAutomatiqueEClass, EvaluationAutomatique.class, "EvaluationAutomatique", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getEvaluationAutomatique_Script(), ecorePackage.getEString(), "script", null, 0, 1, EvaluationAutomatique.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEvaluationAutomatique_TraceFichier(), ecorePackage.getEString(), "traceFichier", null, 0, 1, EvaluationAutomatique.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getEvaluationAutomatique_RegleExtraction(), ecorePackage.getEString(), "regleExtraction", null, 0, 1, EvaluationAutomatique.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Create resource
		createResource(eNS_URI);
	}

} //GrillePackageImpl
