/**
 */
package resultats.impl;

import matiere.MatierePackage;

import matiere.impl.MatierePackageImpl;

import notation.NotationPackage;

import notation.impl.NotationPackageImpl;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.eclipse.emf.ecore.impl.EPackageImpl;

import resultats.Absence;
import resultats.Note;
import resultats.OrigineNote;
import resultats.Releve;
import resultats.ResultatEtudiant;
import resultats.ResultatsFactory;
import resultats.ResultatsPackage;
import resultats.Statistiques;
import resultats.Traitement;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class ResultatsPackageImpl extends EPackageImpl implements ResultatsPackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass releveEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass resultatEtudiantEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass noteEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass traitementEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass statistiquesEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum origineNoteEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum absenceEEnum = null;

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
	 * @see resultats.ResultatsPackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private ResultatsPackageImpl() {
		super(eNS_URI, ResultatsFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link ResultatsPackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static ResultatsPackage init() {
		if (isInited) return (ResultatsPackage)EPackage.Registry.INSTANCE.getEPackage(ResultatsPackage.eNS_URI);

		// Obtain or create and register package
		Object registeredResultatsPackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		ResultatsPackageImpl theResultatsPackage = registeredResultatsPackage instanceof ResultatsPackageImpl ? (ResultatsPackageImpl)registeredResultatsPackage : new ResultatsPackageImpl();

		isInited = true;

		// Obtain or create and register interdependencies
		Object registeredPackage = EPackage.Registry.INSTANCE.getEPackage(MatierePackage.eNS_URI);
		MatierePackageImpl theMatierePackage = (MatierePackageImpl)(registeredPackage instanceof MatierePackageImpl ? registeredPackage : MatierePackage.eINSTANCE);
		registeredPackage = EPackage.Registry.INSTANCE.getEPackage(NotationPackage.eNS_URI);
		NotationPackageImpl theNotationPackage = (NotationPackageImpl)(registeredPackage instanceof NotationPackageImpl ? registeredPackage : NotationPackage.eINSTANCE);

		// Create package meta-data objects
		theResultatsPackage.createPackageContents();
		theMatierePackage.createPackageContents();
		theNotationPackage.createPackageContents();

		// Initialize created meta-data
		theResultatsPackage.initializePackageContents();
		theMatierePackage.initializePackageContents();
		theNotationPackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theResultatsPackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(ResultatsPackage.eNS_URI, theResultatsPackage);
		return theResultatsPackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getReleve() {
		return releveEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getReleve_Epreuve() {
		return (EReference)releveEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getReleve_Resultats() {
		return (EReference)releveEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getReleve_Traitements() {
		return (EReference)releveEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getReleve_Statistiques() {
		return (EReference)releveEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getResultatEtudiant() {
		return resultatEtudiantEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getResultatEtudiant_Etudiant() {
		return (EReference)resultatEtudiantEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResultatEtudiant_Absence() {
		return (EAttribute)resultatEtudiantEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getResultatEtudiant_Commentaire() {
		return (EAttribute)resultatEtudiantEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getResultatEtudiant_Notes() {
		return (EReference)resultatEtudiantEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getNote() {
		return noteEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getNote_Valeur() {
		return (EAttribute)noteEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getNote_Origine() {
		return (EAttribute)noteEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getNote_Precedente() {
		return (EReference)noteEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getNote_Notation() {
		return (EReference)noteEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getNote_Traitement() {
		return (EReference)noteEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getTraitement() {
		return traitementEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTraitement_Nom() {
		return (EAttribute)traitementEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTraitement_Formule() {
		return (EAttribute)traitementEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getTraitement_Condition() {
		return (EAttribute)traitementEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getStatistiques() {
		return statistiquesEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getStatistiques_Condition() {
		return (EAttribute)statistiquesEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getStatistiques_Minimum() {
		return (EAttribute)statistiquesEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getStatistiques_Maximum() {
		return (EAttribute)statistiquesEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getStatistiques_Moyenne() {
		return (EAttribute)statistiquesEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getStatistiques_Mediane() {
		return (EAttribute)statistiquesEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getStatistiques_EcartType() {
		return (EAttribute)statistiquesEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getStatistiques_Quartile1() {
		return (EAttribute)statistiquesEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getStatistiques_Quartile3() {
		return (EAttribute)statistiquesEClass.getEStructuralFeatures().get(7);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getOrigineNote() {
		return origineNoteEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getAbsence() {
		return absenceEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResultatsFactory getResultatsFactory() {
		return (ResultatsFactory)getEFactoryInstance();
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
		releveEClass = createEClass(RELEVE);
		createEReference(releveEClass, RELEVE__EPREUVE);
		createEReference(releveEClass, RELEVE__RESULTATS);
		createEReference(releveEClass, RELEVE__TRAITEMENTS);
		createEReference(releveEClass, RELEVE__STATISTIQUES);

		resultatEtudiantEClass = createEClass(RESULTAT_ETUDIANT);
		createEReference(resultatEtudiantEClass, RESULTAT_ETUDIANT__ETUDIANT);
		createEAttribute(resultatEtudiantEClass, RESULTAT_ETUDIANT__ABSENCE);
		createEAttribute(resultatEtudiantEClass, RESULTAT_ETUDIANT__COMMENTAIRE);
		createEReference(resultatEtudiantEClass, RESULTAT_ETUDIANT__NOTES);

		noteEClass = createEClass(NOTE);
		createEAttribute(noteEClass, NOTE__VALEUR);
		createEAttribute(noteEClass, NOTE__ORIGINE);
		createEReference(noteEClass, NOTE__PRECEDENTE);
		createEReference(noteEClass, NOTE__NOTATION);
		createEReference(noteEClass, NOTE__TRAITEMENT);

		traitementEClass = createEClass(TRAITEMENT);
		createEAttribute(traitementEClass, TRAITEMENT__NOM);
		createEAttribute(traitementEClass, TRAITEMENT__FORMULE);
		createEAttribute(traitementEClass, TRAITEMENT__CONDITION);

		statistiquesEClass = createEClass(STATISTIQUES);
		createEAttribute(statistiquesEClass, STATISTIQUES__CONDITION);
		createEAttribute(statistiquesEClass, STATISTIQUES__MINIMUM);
		createEAttribute(statistiquesEClass, STATISTIQUES__MAXIMUM);
		createEAttribute(statistiquesEClass, STATISTIQUES__MOYENNE);
		createEAttribute(statistiquesEClass, STATISTIQUES__MEDIANE);
		createEAttribute(statistiquesEClass, STATISTIQUES__ECART_TYPE);
		createEAttribute(statistiquesEClass, STATISTIQUES__QUARTILE1);
		createEAttribute(statistiquesEClass, STATISTIQUES__QUARTILE3);

		// Create enums
		origineNoteEEnum = createEEnum(ORIGINE_NOTE);
		absenceEEnum = createEEnum(ABSENCE);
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
		NotationPackage theNotationPackage = (NotationPackage)EPackage.Registry.INSTANCE.getEPackage(NotationPackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		releveEClass.getESuperTypes().add(theMatierePackage.getElements());
		traitementEClass.getESuperTypes().add(theMatierePackage.getElements());

		// Initialize classes, features, and operations; add parameters
		initEClass(releveEClass, Releve.class, "Releve", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getReleve_Epreuve(), theMatierePackage.getEpreuve(), null, "epreuve", null, 1, 1, Releve.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getReleve_Resultats(), this.getResultatEtudiant(), null, "resultats", null, 0, -1, Releve.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getReleve_Traitements(), this.getTraitement(), null, "traitements", null, 0, -1, Releve.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getReleve_Statistiques(), this.getStatistiques(), null, "statistiques", null, 0, -1, Releve.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(resultatEtudiantEClass, ResultatEtudiant.class, "ResultatEtudiant", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getResultatEtudiant_Etudiant(), theMatierePackage.getEtudiant(), null, "etudiant", null, 1, 1, ResultatEtudiant.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getResultatEtudiant_Absence(), this.getAbsence(), "absence", null, 1, 1, ResultatEtudiant.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getResultatEtudiant_Commentaire(), ecorePackage.getEString(), "commentaire", null, 0, 1, ResultatEtudiant.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getResultatEtudiant_Notes(), this.getNote(), null, "notes", null, 0, -1, ResultatEtudiant.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(noteEClass, Note.class, "Note", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getNote_Valeur(), ecorePackage.getEDouble(), "valeur", null, 1, 1, Note.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getNote_Origine(), this.getOrigineNote(), "origine", null, 1, 1, Note.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getNote_Precedente(), this.getNote(), null, "precedente", null, 0, 1, Note.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getNote_Notation(), theNotationPackage.getNotation(), null, "notation", null, 0, 1, Note.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getNote_Traitement(), this.getTraitement(), null, "traitement", null, 0, 1, Note.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(traitementEClass, Traitement.class, "Traitement", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getTraitement_Nom(), ecorePackage.getEString(), "nom", null, 1, 1, Traitement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTraitement_Formule(), ecorePackage.getEString(), "formule", null, 1, 1, Traitement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getTraitement_Condition(), ecorePackage.getEString(), "condition", null, 0, 1, Traitement.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(statistiquesEClass, Statistiques.class, "Statistiques", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getStatistiques_Condition(), ecorePackage.getEString(), "condition", null, 0, 1, Statistiques.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getStatistiques_Minimum(), ecorePackage.getEDouble(), "minimum", null, 0, 1, Statistiques.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getStatistiques_Maximum(), ecorePackage.getEDouble(), "maximum", null, 0, 1, Statistiques.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getStatistiques_Moyenne(), ecorePackage.getEDouble(), "moyenne", null, 0, 1, Statistiques.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getStatistiques_Mediane(), ecorePackage.getEDouble(), "mediane", null, 0, 1, Statistiques.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getStatistiques_EcartType(), ecorePackage.getEDouble(), "ecartType", null, 0, 1, Statistiques.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getStatistiques_Quartile1(), ecorePackage.getEDouble(), "quartile1", null, 0, 1, Statistiques.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getStatistiques_Quartile3(), ecorePackage.getEDouble(), "quartile3", null, 0, 1, Statistiques.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(origineNoteEEnum, OrigineNote.class, "OrigineNote");
		addEEnumLiteral(origineNoteEEnum, OrigineNote.INITIALE);
		addEEnumLiteral(origineNoteEEnum, OrigineNote.AJUSTEMENT_MANUEL);
		addEEnumLiteral(origineNoteEEnum, OrigineNote.TRAITEMENT);

		initEEnum(absenceEEnum, Absence.class, "Absence");
		addEEnumLiteral(absenceEEnum, Absence.AUCUNE);
		addEEnumLiteral(absenceEEnum, Absence.JUSTIFIEE);
		addEEnumLiteral(absenceEEnum, Absence.INJUSTIFIEE);

		// Create resource
		createResource(eNS_URI);
	}

} //ResultatsPackageImpl
