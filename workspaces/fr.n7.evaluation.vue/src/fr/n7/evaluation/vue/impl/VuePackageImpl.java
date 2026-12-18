/**
 */
package fr.n7.evaluation.vue.impl;

import fr.n7.evaluation.grille.GrillePackage;

import fr.n7.evaluation.matiere.MatierePackage;

import fr.n7.evaluation.notation.NotationPackage;

import fr.n7.evaluation.resultats.ResultatsPackage;

import fr.n7.evaluation.vue.ColonneExport;
import fr.n7.evaluation.vue.Comparateur;
import fr.n7.evaluation.vue.Couleur;
import fr.n7.evaluation.vue.FormatExport;
import fr.n7.evaluation.vue.Graphique;
import fr.n7.evaluation.vue.Histogramme;
import fr.n7.evaluation.vue.MiseEnEvidence;
import fr.n7.evaluation.vue.OperateurLogique;
import fr.n7.evaluation.vue.Requete;
import fr.n7.evaluation.vue.RequeteAbsence;
import fr.n7.evaluation.vue.RequeteComposee;
import fr.n7.evaluation.vue.RequeteEcartMoyenne;
import fr.n7.evaluation.vue.RequeteGroupe;
import fr.n7.evaluation.vue.RequeteSeuil;
import fr.n7.evaluation.vue.Secteurs;
import fr.n7.evaluation.vue.SourceNote;
import fr.n7.evaluation.vue.TypeColonne;
import fr.n7.evaluation.vue.Vue;
import fr.n7.evaluation.vue.VueFactory;
import fr.n7.evaluation.vue.VuePackage;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

import org.eclipse.emf.ecore.impl.EPackageImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Package</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class VuePackageImpl extends EPackageImpl implements VuePackage {
	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass vueEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass requeteEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass requeteSeuilEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass requeteEcartMoyenneEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass requeteGroupeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass requeteAbsenceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass requeteComposeeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass miseEnEvidenceEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass graphiqueEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass histogrammeEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass secteursEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass formatExportEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EClass colonneExportEClass = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum sourceNoteEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum comparateurEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum operateurLogiqueEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum couleurEEnum = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private EEnum typeColonneEEnum = null;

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
	 * @see fr.n7.evaluation.vue.VuePackage#eNS_URI
	 * @see #init()
	 * @generated
	 */
	private VuePackageImpl() {
		super(eNS_URI, VueFactory.eINSTANCE);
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
	 * <p>This method is used to initialize {@link VuePackage#eINSTANCE} when that field is accessed.
	 * Clients should not invoke it directly. Instead, they should simply access that field to obtain the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #eNS_URI
	 * @see #createPackageContents()
	 * @see #initializePackageContents()
	 * @generated
	 */
	public static VuePackage init() {
		if (isInited) return (VuePackage)EPackage.Registry.INSTANCE.getEPackage(VuePackage.eNS_URI);

		// Obtain or create and register package
		Object registeredVuePackage = EPackage.Registry.INSTANCE.get(eNS_URI);
		VuePackageImpl theVuePackage = registeredVuePackage instanceof VuePackageImpl ? (VuePackageImpl)registeredVuePackage : new VuePackageImpl();

		isInited = true;

		// Initialize simple dependencies
		MatierePackage.eINSTANCE.eClass();
		ResultatsPackage.eINSTANCE.eClass();
		NotationPackage.eINSTANCE.eClass();
		GrillePackage.eINSTANCE.eClass();

		// Create package meta-data objects
		theVuePackage.createPackageContents();

		// Initialize created meta-data
		theVuePackage.initializePackageContents();

		// Mark meta-data to indicate it can't be changed
		theVuePackage.freeze();

		// Update the registry and return the package
		EPackage.Registry.INSTANCE.put(VuePackage.eNS_URI, theVuePackage);
		return theVuePackage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getVue() {
		return vueEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getVue_Nom() {
		return (EAttribute)vueEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getVue_Releve() {
		return (EReference)vueEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getVue_Requetes() {
		return (EReference)vueEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getVue_MiseEnEvidence() {
		return (EReference)vueEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getVue_Graphiques() {
		return (EReference)vueEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getVue_FormatsExport() {
		return (EReference)vueEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRequete() {
		return requeteEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRequete_Nom() {
		return (EAttribute)requeteEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRequeteSeuil() {
		return requeteSeuilEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRequeteSeuil_Source() {
		return (EAttribute)requeteSeuilEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRequeteSeuil_Comparateur() {
		return (EAttribute)requeteSeuilEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRequeteSeuil_Seuil() {
		return (EAttribute)requeteSeuilEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRequeteEcartMoyenne() {
		return requeteEcartMoyenneEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRequeteEcartMoyenne_Source() {
		return (EAttribute)requeteEcartMoyenneEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRequeteEcartMoyenne_MultipleEcartType() {
		return (EAttribute)requeteEcartMoyenneEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRequeteGroupe() {
		return requeteGroupeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getRequeteGroupe_Groupe() {
		return (EReference)requeteGroupeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRequeteAbsence() {
		return requeteAbsenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRequeteAbsence_Absence() {
		return (EAttribute)requeteAbsenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getRequeteComposee() {
		return requeteComposeeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getRequeteComposee_Operateur() {
		return (EAttribute)requeteComposeeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getRequeteComposee_Operandes() {
		return (EReference)requeteComposeeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getMiseEnEvidence() {
		return miseEnEvidenceEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getMiseEnEvidence_Requete() {
		return (EReference)miseEnEvidenceEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getMiseEnEvidence_Couleur() {
		return (EAttribute)miseEnEvidenceEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getGraphique() {
		return graphiqueEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getGraphique_Titre() {
		return (EAttribute)graphiqueEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getGraphique_Source() {
		return (EAttribute)graphiqueEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getGraphique_FichierSortie() {
		return (EAttribute)graphiqueEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getGraphique_Filtre() {
		return (EReference)graphiqueEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getHistogramme() {
		return histogrammeEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getHistogramme_LargeurIntervalle() {
		return (EAttribute)histogrammeEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getHistogramme_CategorieDecoupage() {
		return (EAttribute)histogrammeEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getSecteurs() {
		return secteursEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getSecteurs_SeuilReussite() {
		return (EAttribute)secteursEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getFormatExport() {
		return formatExportEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getFormatExport_Nom() {
		return (EAttribute)formatExportEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getFormatExport_FichierSortie() {
		return (EAttribute)formatExportEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getFormatExport_Separateur() {
		return (EAttribute)formatExportEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getFormatExport_EnTete() {
		return (EAttribute)formatExportEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getFormatExport_Source() {
		return (EAttribute)formatExportEClass.getEStructuralFeatures().get(4);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getFormatExport_Filtre() {
		return (EReference)formatExportEClass.getEStructuralFeatures().get(5);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EReference getFormatExport_Colonnes() {
		return (EReference)formatExportEClass.getEStructuralFeatures().get(6);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EClass getColonneExport() {
		return colonneExportEClass;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getColonneExport_EnTete() {
		return (EAttribute)colonneExportEClass.getEStructuralFeatures().get(0);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getColonneExport_Type() {
		return (EAttribute)colonneExportEClass.getEStructuralFeatures().get(1);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getColonneExport_Valeur() {
		return (EAttribute)colonneExportEClass.getEStructuralFeatures().get(2);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EAttribute getColonneExport_Normaliser() {
		return (EAttribute)colonneExportEClass.getEStructuralFeatures().get(3);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getSourceNote() {
		return sourceNoteEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getComparateur() {
		return comparateurEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getOperateurLogique() {
		return operateurLogiqueEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getCouleur() {
		return couleurEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EEnum getTypeColonne() {
		return typeColonneEEnum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public VueFactory getVueFactory() {
		return (VueFactory)getEFactoryInstance();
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
		vueEClass = createEClass(VUE);
		createEAttribute(vueEClass, VUE__NOM);
		createEReference(vueEClass, VUE__RELEVE);
		createEReference(vueEClass, VUE__REQUETES);
		createEReference(vueEClass, VUE__MISE_EN_EVIDENCE);
		createEReference(vueEClass, VUE__GRAPHIQUES);
		createEReference(vueEClass, VUE__FORMATS_EXPORT);

		requeteEClass = createEClass(REQUETE);
		createEAttribute(requeteEClass, REQUETE__NOM);

		requeteSeuilEClass = createEClass(REQUETE_SEUIL);
		createEAttribute(requeteSeuilEClass, REQUETE_SEUIL__SOURCE);
		createEAttribute(requeteSeuilEClass, REQUETE_SEUIL__COMPARATEUR);
		createEAttribute(requeteSeuilEClass, REQUETE_SEUIL__SEUIL);

		requeteEcartMoyenneEClass = createEClass(REQUETE_ECART_MOYENNE);
		createEAttribute(requeteEcartMoyenneEClass, REQUETE_ECART_MOYENNE__SOURCE);
		createEAttribute(requeteEcartMoyenneEClass, REQUETE_ECART_MOYENNE__MULTIPLE_ECART_TYPE);

		requeteGroupeEClass = createEClass(REQUETE_GROUPE);
		createEReference(requeteGroupeEClass, REQUETE_GROUPE__GROUPE);

		requeteAbsenceEClass = createEClass(REQUETE_ABSENCE);
		createEAttribute(requeteAbsenceEClass, REQUETE_ABSENCE__ABSENCE);

		requeteComposeeEClass = createEClass(REQUETE_COMPOSEE);
		createEAttribute(requeteComposeeEClass, REQUETE_COMPOSEE__OPERATEUR);
		createEReference(requeteComposeeEClass, REQUETE_COMPOSEE__OPERANDES);

		miseEnEvidenceEClass = createEClass(MISE_EN_EVIDENCE);
		createEReference(miseEnEvidenceEClass, MISE_EN_EVIDENCE__REQUETE);
		createEAttribute(miseEnEvidenceEClass, MISE_EN_EVIDENCE__COULEUR);

		graphiqueEClass = createEClass(GRAPHIQUE);
		createEAttribute(graphiqueEClass, GRAPHIQUE__TITRE);
		createEAttribute(graphiqueEClass, GRAPHIQUE__SOURCE);
		createEAttribute(graphiqueEClass, GRAPHIQUE__FICHIER_SORTIE);
		createEReference(graphiqueEClass, GRAPHIQUE__FILTRE);

		histogrammeEClass = createEClass(HISTOGRAMME);
		createEAttribute(histogrammeEClass, HISTOGRAMME__LARGEUR_INTERVALLE);
		createEAttribute(histogrammeEClass, HISTOGRAMME__CATEGORIE_DECOUPAGE);

		secteursEClass = createEClass(SECTEURS);
		createEAttribute(secteursEClass, SECTEURS__SEUIL_REUSSITE);

		formatExportEClass = createEClass(FORMAT_EXPORT);
		createEAttribute(formatExportEClass, FORMAT_EXPORT__NOM);
		createEAttribute(formatExportEClass, FORMAT_EXPORT__FICHIER_SORTIE);
		createEAttribute(formatExportEClass, FORMAT_EXPORT__SEPARATEUR);
		createEAttribute(formatExportEClass, FORMAT_EXPORT__EN_TETE);
		createEAttribute(formatExportEClass, FORMAT_EXPORT__SOURCE);
		createEReference(formatExportEClass, FORMAT_EXPORT__FILTRE);
		createEReference(formatExportEClass, FORMAT_EXPORT__COLONNES);

		colonneExportEClass = createEClass(COLONNE_EXPORT);
		createEAttribute(colonneExportEClass, COLONNE_EXPORT__EN_TETE);
		createEAttribute(colonneExportEClass, COLONNE_EXPORT__TYPE);
		createEAttribute(colonneExportEClass, COLONNE_EXPORT__VALEUR);
		createEAttribute(colonneExportEClass, COLONNE_EXPORT__NORMALISER);

		// Create enums
		sourceNoteEEnum = createEEnum(SOURCE_NOTE);
		comparateurEEnum = createEEnum(COMPARATEUR);
		operateurLogiqueEEnum = createEEnum(OPERATEUR_LOGIQUE);
		couleurEEnum = createEEnum(COULEUR);
		typeColonneEEnum = createEEnum(TYPE_COLONNE);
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
		ResultatsPackage theResultatsPackage = (ResultatsPackage)EPackage.Registry.INSTANCE.getEPackage(ResultatsPackage.eNS_URI);

		// Create type parameters

		// Set bounds for type parameters

		// Add supertypes to classes
		vueEClass.getESuperTypes().add(theMatierePackage.getElements());
		requeteSeuilEClass.getESuperTypes().add(this.getRequete());
		requeteEcartMoyenneEClass.getESuperTypes().add(this.getRequete());
		requeteGroupeEClass.getESuperTypes().add(this.getRequete());
		requeteAbsenceEClass.getESuperTypes().add(this.getRequete());
		requeteComposeeEClass.getESuperTypes().add(this.getRequete());
		histogrammeEClass.getESuperTypes().add(this.getGraphique());
		secteursEClass.getESuperTypes().add(this.getGraphique());

		// Initialize classes, features, and operations; add parameters
		initEClass(vueEClass, Vue.class, "Vue", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getVue_Nom(), ecorePackage.getEString(), "nom", null, 1, 1, Vue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getVue_Releve(), theResultatsPackage.getReleve(), null, "releve", null, 1, 1, Vue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getVue_Requetes(), this.getRequete(), null, "requetes", null, 0, -1, Vue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getVue_MiseEnEvidence(), this.getMiseEnEvidence(), null, "miseEnEvidence", null, 0, -1, Vue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getVue_Graphiques(), this.getGraphique(), null, "graphiques", null, 0, -1, Vue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getVue_FormatsExport(), this.getFormatExport(), null, "formatsExport", null, 0, -1, Vue.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(requeteEClass, Requete.class, "Requete", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getRequete_Nom(), ecorePackage.getEString(), "nom", null, 1, 1, Requete.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(requeteSeuilEClass, RequeteSeuil.class, "RequeteSeuil", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getRequeteSeuil_Source(), this.getSourceNote(), "source", null, 1, 1, RequeteSeuil.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRequeteSeuil_Comparateur(), this.getComparateur(), "comparateur", null, 1, 1, RequeteSeuil.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRequeteSeuil_Seuil(), ecorePackage.getEDouble(), "seuil", null, 1, 1, RequeteSeuil.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(requeteEcartMoyenneEClass, RequeteEcartMoyenne.class, "RequeteEcartMoyenne", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getRequeteEcartMoyenne_Source(), this.getSourceNote(), "source", null, 1, 1, RequeteEcartMoyenne.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getRequeteEcartMoyenne_MultipleEcartType(), ecorePackage.getEDouble(), "multipleEcartType", "1.0", 1, 1, RequeteEcartMoyenne.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(requeteGroupeEClass, RequeteGroupe.class, "RequeteGroupe", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getRequeteGroupe_Groupe(), theMatierePackage.getGroupe(), null, "groupe", null, 1, 1, RequeteGroupe.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(requeteAbsenceEClass, RequeteAbsence.class, "RequeteAbsence", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getRequeteAbsence_Absence(), theResultatsPackage.getAbsence(), "absence", null, 1, 1, RequeteAbsence.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(requeteComposeeEClass, RequeteComposee.class, "RequeteComposee", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getRequeteComposee_Operateur(), this.getOperateurLogique(), "operateur", null, 1, 1, RequeteComposee.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getRequeteComposee_Operandes(), this.getRequete(), null, "operandes", null, 2, -1, RequeteComposee.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(miseEnEvidenceEClass, MiseEnEvidence.class, "MiseEnEvidence", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEReference(getMiseEnEvidence_Requete(), this.getRequete(), null, "requete", null, 1, 1, MiseEnEvidence.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getMiseEnEvidence_Couleur(), this.getCouleur(), "couleur", null, 1, 1, MiseEnEvidence.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(graphiqueEClass, Graphique.class, "Graphique", IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getGraphique_Titre(), ecorePackage.getEString(), "titre", null, 1, 1, Graphique.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getGraphique_Source(), this.getSourceNote(), "source", null, 1, 1, Graphique.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getGraphique_FichierSortie(), ecorePackage.getEString(), "fichierSortie", null, 1, 1, Graphique.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getGraphique_Filtre(), this.getRequete(), null, "filtre", null, 0, 1, Graphique.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(histogrammeEClass, Histogramme.class, "Histogramme", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getHistogramme_LargeurIntervalle(), ecorePackage.getEDouble(), "largeurIntervalle", "2.0", 1, 1, Histogramme.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getHistogramme_CategorieDecoupage(), ecorePackage.getEString(), "categorieDecoupage", null, 0, 1, Histogramme.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(secteursEClass, Secteurs.class, "Secteurs", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getSecteurs_SeuilReussite(), ecorePackage.getEDouble(), "seuilReussite", "10.0", 1, 1, Secteurs.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(formatExportEClass, FormatExport.class, "FormatExport", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getFormatExport_Nom(), ecorePackage.getEString(), "nom", null, 1, 1, FormatExport.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getFormatExport_FichierSortie(), ecorePackage.getEString(), "fichierSortie", null, 1, 1, FormatExport.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getFormatExport_Separateur(), ecorePackage.getEString(), "separateur", ",", 1, 1, FormatExport.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getFormatExport_EnTete(), ecorePackage.getEBoolean(), "enTete", "true", 1, 1, FormatExport.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getFormatExport_Source(), this.getSourceNote(), "source", null, 1, 1, FormatExport.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getFormatExport_Filtre(), this.getRequete(), null, "filtre", null, 0, 1, FormatExport.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_COMPOSITE, IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEReference(getFormatExport_Colonnes(), this.getColonneExport(), null, "colonnes", null, 1, -1, FormatExport.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, IS_COMPOSITE, !IS_RESOLVE_PROXIES, !IS_UNSETTABLE, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		initEClass(colonneExportEClass, ColonneExport.class, "ColonneExport", !IS_ABSTRACT, !IS_INTERFACE, IS_GENERATED_INSTANCE_CLASS);
		initEAttribute(getColonneExport_EnTete(), ecorePackage.getEString(), "enTete", null, 1, 1, ColonneExport.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getColonneExport_Type(), this.getTypeColonne(), "type", null, 1, 1, ColonneExport.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getColonneExport_Valeur(), ecorePackage.getEString(), "valeur", null, 0, 1, ColonneExport.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);
		initEAttribute(getColonneExport_Normaliser(), ecorePackage.getEBoolean(), "normaliser", "false", 1, 1, ColonneExport.class, !IS_TRANSIENT, !IS_VOLATILE, IS_CHANGEABLE, !IS_UNSETTABLE, !IS_ID, IS_UNIQUE, !IS_DERIVED, IS_ORDERED);

		// Initialize enums and add enum literals
		initEEnum(sourceNoteEEnum, SourceNote.class, "SourceNote");
		addEEnumLiteral(sourceNoteEEnum, SourceNote.INITIALE);
		addEEnumLiteral(sourceNoteEEnum, SourceNote.FINALE);

		initEEnum(comparateurEEnum, Comparateur.class, "Comparateur");
		addEEnumLiteral(comparateurEEnum, Comparateur.INFERIEUR);
		addEEnumLiteral(comparateurEEnum, Comparateur.INFERIEUR_OU_EGAL);
		addEEnumLiteral(comparateurEEnum, Comparateur.EGAL);
		addEEnumLiteral(comparateurEEnum, Comparateur.SUPERIEUR_OU_EGAL);
		addEEnumLiteral(comparateurEEnum, Comparateur.SUPERIEUR);

		initEEnum(operateurLogiqueEEnum, OperateurLogique.class, "OperateurLogique");
		addEEnumLiteral(operateurLogiqueEEnum, OperateurLogique.ET);
		addEEnumLiteral(operateurLogiqueEEnum, OperateurLogique.OU);

		initEEnum(couleurEEnum, Couleur.class, "Couleur");
		addEEnumLiteral(couleurEEnum, Couleur.ROUGE);
		addEEnumLiteral(couleurEEnum, Couleur.ORANGE);
		addEEnumLiteral(couleurEEnum, Couleur.JAUNE);
		addEEnumLiteral(couleurEEnum, Couleur.VERT);
		addEEnumLiteral(couleurEEnum, Couleur.BLEU);
		addEEnumLiteral(couleurEEnum, Couleur.GRIS);

		initEEnum(typeColonneEEnum, TypeColonne.class, "TypeColonne");
		addEEnumLiteral(typeColonneEEnum, TypeColonne.CONSTANTE);
		addEEnumLiteral(typeColonneEEnum, TypeColonne.NOM);
		addEEnumLiteral(typeColonneEEnum, TypeColonne.PRENOM);
		addEEnumLiteral(typeColonneEEnum, TypeColonne.META_DONNEE);
		addEEnumLiteral(typeColonneEEnum, TypeColonne.GROUPE);
		addEEnumLiteral(typeColonneEEnum, TypeColonne.NOTE);
		addEEnumLiteral(typeColonneEEnum, TypeColonne.ABSENCE);
		addEEnumLiteral(typeColonneEEnum, TypeColonne.COMMENTAIRE);

		// Create resource
		createResource(eNS_URI);
	}

} //VuePackageImpl
