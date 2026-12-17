/**
 */
package fr.n7.evaluation.grille;

import fr.n7.evaluation.matiere.MatierePackage;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see fr.n7.evaluation.grille.GrilleFactory
 * @model kind="package"
 * @generated
 */
public interface GrillePackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "grille";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://fr.n7.evaluation/grille";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "grille";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	GrillePackage eINSTANCE = fr.n7.evaluation.grille.impl.GrillePackageImpl.init();

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.grille.impl.RubriqueImpl <em>Rubrique</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.grille.impl.RubriqueImpl
	 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getRubrique()
	 * @generated
	 */
	int RUBRIQUE = 0;

	/**
	 * The feature id for the '<em><b>Meta Donnees</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RUBRIQUE__META_DONNEES = MatierePackage.ELEMENTS__META_DONNEES;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RUBRIQUE__NOM = MatierePackage.ELEMENTS_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Coefficient</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RUBRIQUE__COEFFICIENT = MatierePackage.ELEMENTS_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Sous Rubriques</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RUBRIQUE__SOUS_RUBRIQUES = MatierePackage.ELEMENTS_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Criteres</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RUBRIQUE__CRITERES = MatierePackage.ELEMENTS_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Rubrique</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RUBRIQUE_FEATURE_COUNT = MatierePackage.ELEMENTS_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Rubrique</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RUBRIQUE_OPERATION_COUNT = MatierePackage.ELEMENTS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.grille.impl.GrilleImpl <em>Grille</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.grille.impl.GrilleImpl
	 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getGrille()
	 * @generated
	 */
	int GRILLE = 1;

	/**
	 * The feature id for the '<em><b>Meta Donnees</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GRILLE__META_DONNEES = MatierePackage.ELEMENTS__META_DONNEES;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GRILLE__NOM = MatierePackage.ELEMENTS_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Note Max</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GRILLE__NOTE_MAX = MatierePackage.ELEMENTS_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Epreuve</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GRILLE__EPREUVE = MatierePackage.ELEMENTS_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Rubriques</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GRILLE__RUBRIQUES = MatierePackage.ELEMENTS_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Echelles</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GRILLE__ECHELLES = MatierePackage.ELEMENTS_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Grille</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GRILLE_FEATURE_COUNT = MatierePackage.ELEMENTS_FEATURE_COUNT + 5;

	/**
	 * The number of operations of the '<em>Grille</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GRILLE_OPERATION_COUNT = MatierePackage.ELEMENTS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.grille.impl.CritereImpl <em>Critere</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.grille.impl.CritereImpl
	 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getCritere()
	 * @generated
	 */
	int CRITERE = 2;

	/**
	 * The feature id for the '<em><b>Meta Donnees</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CRITERE__META_DONNEES = MatierePackage.ELEMENTS__META_DONNEES;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CRITERE__NOM = MatierePackage.ELEMENTS_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Coefficient</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CRITERE__COEFFICIENT = MatierePackage.ELEMENTS_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Automatique</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CRITERE__AUTOMATIQUE = MatierePackage.ELEMENTS_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Echelle</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CRITERE__ECHELLE = MatierePackage.ELEMENTS_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Evaluation Automatique</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CRITERE__EVALUATION_AUTOMATIQUE = MatierePackage.ELEMENTS_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Critere</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CRITERE_FEATURE_COUNT = MatierePackage.ELEMENTS_FEATURE_COUNT + 5;

	/**
	 * The number of operations of the '<em>Critere</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int CRITERE_OPERATION_COUNT = MatierePackage.ELEMENTS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.grille.impl.EchelleImpl <em>Echelle</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.grille.impl.EchelleImpl
	 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getEchelle()
	 * @generated
	 */
	int ECHELLE = 3;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE__NOM = 0;

	/**
	 * The feature id for the '<em><b>Na Autorise</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE__NA_AUTORISE = 1;

	/**
	 * The number of structural features of the '<em>Echelle</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Echelle</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.grille.impl.EchelleBooleenneImpl <em>Echelle Booleenne</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.grille.impl.EchelleBooleenneImpl
	 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getEchelleBooleenne()
	 * @generated
	 */
	int ECHELLE_BOOLEENNE = 4;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_BOOLEENNE__NOM = ECHELLE__NOM;

	/**
	 * The feature id for the '<em><b>Na Autorise</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_BOOLEENNE__NA_AUTORISE = ECHELLE__NA_AUTORISE;

	/**
	 * The feature id for the '<em><b>Vrai</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_BOOLEENNE__VRAI = ECHELLE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Faux</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_BOOLEENNE__FAUX = ECHELLE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Echelle Booleenne</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_BOOLEENNE_FEATURE_COUNT = ECHELLE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Echelle Booleenne</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_BOOLEENNE_OPERATION_COUNT = ECHELLE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.grille.impl.EchelleEnumereeImpl <em>Echelle Enumeree</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.grille.impl.EchelleEnumereeImpl
	 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getEchelleEnumeree()
	 * @generated
	 */
	int ECHELLE_ENUMEREE = 5;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_ENUMEREE__NOM = ECHELLE__NOM;

	/**
	 * The feature id for the '<em><b>Na Autorise</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_ENUMEREE__NA_AUTORISE = ECHELLE__NA_AUTORISE;

	/**
	 * The feature id for the '<em><b>Niveaux</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_ENUMEREE__NIVEAUX = ECHELLE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Echelle Enumeree</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_ENUMEREE_FEATURE_COUNT = ECHELLE_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Echelle Enumeree</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_ENUMEREE_OPERATION_COUNT = ECHELLE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.grille.impl.EchelleIntervalleImpl <em>Echelle Intervalle</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.grille.impl.EchelleIntervalleImpl
	 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getEchelleIntervalle()
	 * @generated
	 */
	int ECHELLE_INTERVALLE = 6;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_INTERVALLE__NOM = ECHELLE__NOM;

	/**
	 * The feature id for the '<em><b>Na Autorise</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_INTERVALLE__NA_AUTORISE = ECHELLE__NA_AUTORISE;

	/**
	 * The feature id for the '<em><b>Min</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_INTERVALLE__MIN = ECHELLE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Max</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_INTERVALLE__MAX = ECHELLE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Echelle Intervalle</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_INTERVALLE_FEATURE_COUNT = ECHELLE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Echelle Intervalle</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ECHELLE_INTERVALLE_OPERATION_COUNT = ECHELLE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.grille.impl.NiveauImpl <em>Niveau</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.grille.impl.NiveauImpl
	 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getNiveau()
	 * @generated
	 */
	int NIVEAU = 7;

	/**
	 * The feature id for the '<em><b>Label</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NIVEAU__LABEL = 0;

	/**
	 * The feature id for the '<em><b>Valeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NIVEAU__VALEUR = 1;

	/**
	 * The number of structural features of the '<em>Niveau</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NIVEAU_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Niveau</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NIVEAU_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.grille.impl.EvaluationAutomatiqueImpl <em>Evaluation Automatique</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.grille.impl.EvaluationAutomatiqueImpl
	 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getEvaluationAutomatique()
	 * @generated
	 */
	int EVALUATION_AUTOMATIQUE = 8;

	/**
	 * The feature id for the '<em><b>Script</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION_AUTOMATIQUE__SCRIPT = 0;

	/**
	 * The feature id for the '<em><b>Trace Fichier</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION_AUTOMATIQUE__TRACE_FICHIER = 1;

	/**
	 * The feature id for the '<em><b>Regle Extraction</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION_AUTOMATIQUE__REGLE_EXTRACTION = 2;

	/**
	 * The number of structural features of the '<em>Evaluation Automatique</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION_AUTOMATIQUE_FEATURE_COUNT = 3;

	/**
	 * The number of operations of the '<em>Evaluation Automatique</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION_AUTOMATIQUE_OPERATION_COUNT = 0;


	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.grille.Rubrique <em>Rubrique</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Rubrique</em>'.
	 * @see fr.n7.evaluation.grille.Rubrique
	 * @generated
	 */
	EClass getRubrique();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.Rubrique#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see fr.n7.evaluation.grille.Rubrique#getNom()
	 * @see #getRubrique()
	 * @generated
	 */
	EAttribute getRubrique_Nom();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.Rubrique#getCoefficient <em>Coefficient</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Coefficient</em>'.
	 * @see fr.n7.evaluation.grille.Rubrique#getCoefficient()
	 * @see #getRubrique()
	 * @generated
	 */
	EAttribute getRubrique_Coefficient();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.grille.Rubrique#getSousRubriques <em>Sous Rubriques</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Sous Rubriques</em>'.
	 * @see fr.n7.evaluation.grille.Rubrique#getSousRubriques()
	 * @see #getRubrique()
	 * @generated
	 */
	EReference getRubrique_SousRubriques();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.grille.Rubrique#getCriteres <em>Criteres</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Criteres</em>'.
	 * @see fr.n7.evaluation.grille.Rubrique#getCriteres()
	 * @see #getRubrique()
	 * @generated
	 */
	EReference getRubrique_Criteres();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.grille.Grille <em>Grille</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Grille</em>'.
	 * @see fr.n7.evaluation.grille.Grille
	 * @generated
	 */
	EClass getGrille();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.Grille#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see fr.n7.evaluation.grille.Grille#getNom()
	 * @see #getGrille()
	 * @generated
	 */
	EAttribute getGrille_Nom();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.Grille#getNoteMax <em>Note Max</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Note Max</em>'.
	 * @see fr.n7.evaluation.grille.Grille#getNoteMax()
	 * @see #getGrille()
	 * @generated
	 */
	EAttribute getGrille_NoteMax();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.evaluation.grille.Grille#getEpreuve <em>Epreuve</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Epreuve</em>'.
	 * @see fr.n7.evaluation.grille.Grille#getEpreuve()
	 * @see #getGrille()
	 * @generated
	 */
	EReference getGrille_Epreuve();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.grille.Grille#getRubriques <em>Rubriques</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Rubriques</em>'.
	 * @see fr.n7.evaluation.grille.Grille#getRubriques()
	 * @see #getGrille()
	 * @generated
	 */
	EReference getGrille_Rubriques();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.grille.Grille#getEchelles <em>Echelles</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Echelles</em>'.
	 * @see fr.n7.evaluation.grille.Grille#getEchelles()
	 * @see #getGrille()
	 * @generated
	 */
	EReference getGrille_Echelles();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.grille.Critere <em>Critere</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Critere</em>'.
	 * @see fr.n7.evaluation.grille.Critere
	 * @generated
	 */
	EClass getCritere();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.Critere#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see fr.n7.evaluation.grille.Critere#getNom()
	 * @see #getCritere()
	 * @generated
	 */
	EAttribute getCritere_Nom();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.Critere#getCoefficient <em>Coefficient</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Coefficient</em>'.
	 * @see fr.n7.evaluation.grille.Critere#getCoefficient()
	 * @see #getCritere()
	 * @generated
	 */
	EAttribute getCritere_Coefficient();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.Critere#isAutomatique <em>Automatique</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Automatique</em>'.
	 * @see fr.n7.evaluation.grille.Critere#isAutomatique()
	 * @see #getCritere()
	 * @generated
	 */
	EAttribute getCritere_Automatique();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.evaluation.grille.Critere#getEchelle <em>Echelle</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Echelle</em>'.
	 * @see fr.n7.evaluation.grille.Critere#getEchelle()
	 * @see #getCritere()
	 * @generated
	 */
	EReference getCritere_Echelle();

	/**
	 * Returns the meta object for the containment reference '{@link fr.n7.evaluation.grille.Critere#getEvaluationAutomatique <em>Evaluation Automatique</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference '<em>Evaluation Automatique</em>'.
	 * @see fr.n7.evaluation.grille.Critere#getEvaluationAutomatique()
	 * @see #getCritere()
	 * @generated
	 */
	EReference getCritere_EvaluationAutomatique();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.grille.Echelle <em>Echelle</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Echelle</em>'.
	 * @see fr.n7.evaluation.grille.Echelle
	 * @generated
	 */
	EClass getEchelle();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.Echelle#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see fr.n7.evaluation.grille.Echelle#getNom()
	 * @see #getEchelle()
	 * @generated
	 */
	EAttribute getEchelle_Nom();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.Echelle#isNaAutorise <em>Na Autorise</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Na Autorise</em>'.
	 * @see fr.n7.evaluation.grille.Echelle#isNaAutorise()
	 * @see #getEchelle()
	 * @generated
	 */
	EAttribute getEchelle_NaAutorise();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.grille.EchelleBooleenne <em>Echelle Booleenne</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Echelle Booleenne</em>'.
	 * @see fr.n7.evaluation.grille.EchelleBooleenne
	 * @generated
	 */
	EClass getEchelleBooleenne();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.EchelleBooleenne#getVrai <em>Vrai</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Vrai</em>'.
	 * @see fr.n7.evaluation.grille.EchelleBooleenne#getVrai()
	 * @see #getEchelleBooleenne()
	 * @generated
	 */
	EAttribute getEchelleBooleenne_Vrai();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.EchelleBooleenne#getFaux <em>Faux</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Faux</em>'.
	 * @see fr.n7.evaluation.grille.EchelleBooleenne#getFaux()
	 * @see #getEchelleBooleenne()
	 * @generated
	 */
	EAttribute getEchelleBooleenne_Faux();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.grille.EchelleEnumeree <em>Echelle Enumeree</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Echelle Enumeree</em>'.
	 * @see fr.n7.evaluation.grille.EchelleEnumeree
	 * @generated
	 */
	EClass getEchelleEnumeree();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.grille.EchelleEnumeree#getNiveaux <em>Niveaux</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Niveaux</em>'.
	 * @see fr.n7.evaluation.grille.EchelleEnumeree#getNiveaux()
	 * @see #getEchelleEnumeree()
	 * @generated
	 */
	EReference getEchelleEnumeree_Niveaux();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.grille.EchelleIntervalle <em>Echelle Intervalle</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Echelle Intervalle</em>'.
	 * @see fr.n7.evaluation.grille.EchelleIntervalle
	 * @generated
	 */
	EClass getEchelleIntervalle();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.EchelleIntervalle#getMin <em>Min</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Min</em>'.
	 * @see fr.n7.evaluation.grille.EchelleIntervalle#getMin()
	 * @see #getEchelleIntervalle()
	 * @generated
	 */
	EAttribute getEchelleIntervalle_Min();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.EchelleIntervalle#getMax <em>Max</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Max</em>'.
	 * @see fr.n7.evaluation.grille.EchelleIntervalle#getMax()
	 * @see #getEchelleIntervalle()
	 * @generated
	 */
	EAttribute getEchelleIntervalle_Max();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.grille.Niveau <em>Niveau</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Niveau</em>'.
	 * @see fr.n7.evaluation.grille.Niveau
	 * @generated
	 */
	EClass getNiveau();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.Niveau#getLabel <em>Label</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Label</em>'.
	 * @see fr.n7.evaluation.grille.Niveau#getLabel()
	 * @see #getNiveau()
	 * @generated
	 */
	EAttribute getNiveau_Label();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.Niveau#getValeur <em>Valeur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Valeur</em>'.
	 * @see fr.n7.evaluation.grille.Niveau#getValeur()
	 * @see #getNiveau()
	 * @generated
	 */
	EAttribute getNiveau_Valeur();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.grille.EvaluationAutomatique <em>Evaluation Automatique</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Evaluation Automatique</em>'.
	 * @see fr.n7.evaluation.grille.EvaluationAutomatique
	 * @generated
	 */
	EClass getEvaluationAutomatique();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.EvaluationAutomatique#getScript <em>Script</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Script</em>'.
	 * @see fr.n7.evaluation.grille.EvaluationAutomatique#getScript()
	 * @see #getEvaluationAutomatique()
	 * @generated
	 */
	EAttribute getEvaluationAutomatique_Script();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.EvaluationAutomatique#getTraceFichier <em>Trace Fichier</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Trace Fichier</em>'.
	 * @see fr.n7.evaluation.grille.EvaluationAutomatique#getTraceFichier()
	 * @see #getEvaluationAutomatique()
	 * @generated
	 */
	EAttribute getEvaluationAutomatique_TraceFichier();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.grille.EvaluationAutomatique#getRegleExtraction <em>Regle Extraction</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Regle Extraction</em>'.
	 * @see fr.n7.evaluation.grille.EvaluationAutomatique#getRegleExtraction()
	 * @see #getEvaluationAutomatique()
	 * @generated
	 */
	EAttribute getEvaluationAutomatique_RegleExtraction();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	GrilleFactory getGrilleFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.grille.impl.RubriqueImpl <em>Rubrique</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.grille.impl.RubriqueImpl
		 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getRubrique()
		 * @generated
		 */
		EClass RUBRIQUE = eINSTANCE.getRubrique();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RUBRIQUE__NOM = eINSTANCE.getRubrique_Nom();

		/**
		 * The meta object literal for the '<em><b>Coefficient</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RUBRIQUE__COEFFICIENT = eINSTANCE.getRubrique_Coefficient();

		/**
		 * The meta object literal for the '<em><b>Sous Rubriques</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RUBRIQUE__SOUS_RUBRIQUES = eINSTANCE.getRubrique_SousRubriques();

		/**
		 * The meta object literal for the '<em><b>Criteres</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RUBRIQUE__CRITERES = eINSTANCE.getRubrique_Criteres();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.grille.impl.GrilleImpl <em>Grille</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.grille.impl.GrilleImpl
		 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getGrille()
		 * @generated
		 */
		EClass GRILLE = eINSTANCE.getGrille();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute GRILLE__NOM = eINSTANCE.getGrille_Nom();

		/**
		 * The meta object literal for the '<em><b>Note Max</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute GRILLE__NOTE_MAX = eINSTANCE.getGrille_NoteMax();

		/**
		 * The meta object literal for the '<em><b>Epreuve</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference GRILLE__EPREUVE = eINSTANCE.getGrille_Epreuve();

		/**
		 * The meta object literal for the '<em><b>Rubriques</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference GRILLE__RUBRIQUES = eINSTANCE.getGrille_Rubriques();

		/**
		 * The meta object literal for the '<em><b>Echelles</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference GRILLE__ECHELLES = eINSTANCE.getGrille_Echelles();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.grille.impl.CritereImpl <em>Critere</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.grille.impl.CritereImpl
		 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getCritere()
		 * @generated
		 */
		EClass CRITERE = eINSTANCE.getCritere();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CRITERE__NOM = eINSTANCE.getCritere_Nom();

		/**
		 * The meta object literal for the '<em><b>Coefficient</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CRITERE__COEFFICIENT = eINSTANCE.getCritere_Coefficient();

		/**
		 * The meta object literal for the '<em><b>Automatique</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute CRITERE__AUTOMATIQUE = eINSTANCE.getCritere_Automatique();

		/**
		 * The meta object literal for the '<em><b>Echelle</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CRITERE__ECHELLE = eINSTANCE.getCritere_Echelle();

		/**
		 * The meta object literal for the '<em><b>Evaluation Automatique</b></em>' containment reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference CRITERE__EVALUATION_AUTOMATIQUE = eINSTANCE.getCritere_EvaluationAutomatique();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.grille.impl.EchelleImpl <em>Echelle</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.grille.impl.EchelleImpl
		 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getEchelle()
		 * @generated
		 */
		EClass ECHELLE = eINSTANCE.getEchelle();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ECHELLE__NOM = eINSTANCE.getEchelle_Nom();

		/**
		 * The meta object literal for the '<em><b>Na Autorise</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ECHELLE__NA_AUTORISE = eINSTANCE.getEchelle_NaAutorise();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.grille.impl.EchelleBooleenneImpl <em>Echelle Booleenne</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.grille.impl.EchelleBooleenneImpl
		 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getEchelleBooleenne()
		 * @generated
		 */
		EClass ECHELLE_BOOLEENNE = eINSTANCE.getEchelleBooleenne();

		/**
		 * The meta object literal for the '<em><b>Vrai</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ECHELLE_BOOLEENNE__VRAI = eINSTANCE.getEchelleBooleenne_Vrai();

		/**
		 * The meta object literal for the '<em><b>Faux</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ECHELLE_BOOLEENNE__FAUX = eINSTANCE.getEchelleBooleenne_Faux();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.grille.impl.EchelleEnumereeImpl <em>Echelle Enumeree</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.grille.impl.EchelleEnumereeImpl
		 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getEchelleEnumeree()
		 * @generated
		 */
		EClass ECHELLE_ENUMEREE = eINSTANCE.getEchelleEnumeree();

		/**
		 * The meta object literal for the '<em><b>Niveaux</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ECHELLE_ENUMEREE__NIVEAUX = eINSTANCE.getEchelleEnumeree_Niveaux();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.grille.impl.EchelleIntervalleImpl <em>Echelle Intervalle</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.grille.impl.EchelleIntervalleImpl
		 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getEchelleIntervalle()
		 * @generated
		 */
		EClass ECHELLE_INTERVALLE = eINSTANCE.getEchelleIntervalle();

		/**
		 * The meta object literal for the '<em><b>Min</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ECHELLE_INTERVALLE__MIN = eINSTANCE.getEchelleIntervalle_Min();

		/**
		 * The meta object literal for the '<em><b>Max</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ECHELLE_INTERVALLE__MAX = eINSTANCE.getEchelleIntervalle_Max();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.grille.impl.NiveauImpl <em>Niveau</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.grille.impl.NiveauImpl
		 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getNiveau()
		 * @generated
		 */
		EClass NIVEAU = eINSTANCE.getNiveau();

		/**
		 * The meta object literal for the '<em><b>Label</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NIVEAU__LABEL = eINSTANCE.getNiveau_Label();

		/**
		 * The meta object literal for the '<em><b>Valeur</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NIVEAU__VALEUR = eINSTANCE.getNiveau_Valeur();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.grille.impl.EvaluationAutomatiqueImpl <em>Evaluation Automatique</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.grille.impl.EvaluationAutomatiqueImpl
		 * @see fr.n7.evaluation.grille.impl.GrillePackageImpl#getEvaluationAutomatique()
		 * @generated
		 */
		EClass EVALUATION_AUTOMATIQUE = eINSTANCE.getEvaluationAutomatique();

		/**
		 * The meta object literal for the '<em><b>Script</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVALUATION_AUTOMATIQUE__SCRIPT = eINSTANCE.getEvaluationAutomatique_Script();

		/**
		 * The meta object literal for the '<em><b>Trace Fichier</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVALUATION_AUTOMATIQUE__TRACE_FICHIER = eINSTANCE.getEvaluationAutomatique_TraceFichier();

		/**
		 * The meta object literal for the '<em><b>Regle Extraction</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVALUATION_AUTOMATIQUE__REGLE_EXTRACTION = eINSTANCE.getEvaluationAutomatique_RegleExtraction();

	}

} //GrillePackage
