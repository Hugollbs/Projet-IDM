/**
 */
package fr.n7.evaluation.resultats;

import fr.n7.evaluation.matiere.MatierePackage;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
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
 * @see fr.n7.evaluation.resultats.ResultatsFactory
 * @model kind="package"
 * @generated
 */
public interface ResultatsPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "resultats";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://fr.n7.evaluation/resultats";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "resultats";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ResultatsPackage eINSTANCE = fr.n7.evaluation.resultats.impl.ResultatsPackageImpl.init();

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.resultats.impl.ReleveImpl <em>Releve</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.resultats.impl.ReleveImpl
	 * @see fr.n7.evaluation.resultats.impl.ResultatsPackageImpl#getReleve()
	 * @generated
	 */
	int RELEVE = 0;

	/**
	 * The feature id for the '<em><b>Meta Donnees</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RELEVE__META_DONNEES = MatierePackage.ELEMENTS__META_DONNEES;

	/**
	 * The feature id for the '<em><b>Epreuve</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RELEVE__EPREUVE = MatierePackage.ELEMENTS_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Resultats</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RELEVE__RESULTATS = MatierePackage.ELEMENTS_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Traitements</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RELEVE__TRAITEMENTS = MatierePackage.ELEMENTS_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Statistiques</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RELEVE__STATISTIQUES = MatierePackage.ELEMENTS_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Releve</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RELEVE_FEATURE_COUNT = MatierePackage.ELEMENTS_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Releve</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RELEVE_OPERATION_COUNT = MatierePackage.ELEMENTS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.resultats.impl.ResultatEtudiantImpl <em>Resultat Etudiant</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.resultats.impl.ResultatEtudiantImpl
	 * @see fr.n7.evaluation.resultats.impl.ResultatsPackageImpl#getResultatEtudiant()
	 * @generated
	 */
	int RESULTAT_ETUDIANT = 1;

	/**
	 * The feature id for the '<em><b>Etudiant</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESULTAT_ETUDIANT__ETUDIANT = 0;

	/**
	 * The feature id for the '<em><b>Absence</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESULTAT_ETUDIANT__ABSENCE = 1;

	/**
	 * The feature id for the '<em><b>Commentaire</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESULTAT_ETUDIANT__COMMENTAIRE = 2;

	/**
	 * The feature id for the '<em><b>Notes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESULTAT_ETUDIANT__NOTES = 3;

	/**
	 * The number of structural features of the '<em>Resultat Etudiant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESULTAT_ETUDIANT_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Resultat Etudiant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int RESULTAT_ETUDIANT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.resultats.impl.NoteImpl <em>Note</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.resultats.impl.NoteImpl
	 * @see fr.n7.evaluation.resultats.impl.ResultatsPackageImpl#getNote()
	 * @generated
	 */
	int NOTE = 2;

	/**
	 * The feature id for the '<em><b>Valeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTE__VALEUR = 0;

	/**
	 * The feature id for the '<em><b>Origine</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTE__ORIGINE = 1;

	/**
	 * The feature id for the '<em><b>Precedente</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTE__PRECEDENTE = 2;

	/**
	 * The feature id for the '<em><b>Notation</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTE__NOTATION = 3;

	/**
	 * The feature id for the '<em><b>Traitement</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTE__TRAITEMENT = 4;

	/**
	 * The number of structural features of the '<em>Note</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTE_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>Note</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.resultats.impl.TraitementImpl <em>Traitement</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.resultats.impl.TraitementImpl
	 * @see fr.n7.evaluation.resultats.impl.ResultatsPackageImpl#getTraitement()
	 * @generated
	 */
	int TRAITEMENT = 3;

	/**
	 * The feature id for the '<em><b>Meta Donnees</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRAITEMENT__META_DONNEES = MatierePackage.ELEMENTS__META_DONNEES;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRAITEMENT__NOM = MatierePackage.ELEMENTS_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Formule</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRAITEMENT__FORMULE = MatierePackage.ELEMENTS_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Condition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRAITEMENT__CONDITION = MatierePackage.ELEMENTS_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Traitement</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRAITEMENT_FEATURE_COUNT = MatierePackage.ELEMENTS_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Traitement</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int TRAITEMENT_OPERATION_COUNT = MatierePackage.ELEMENTS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.resultats.impl.StatistiquesImpl <em>Statistiques</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.resultats.impl.StatistiquesImpl
	 * @see fr.n7.evaluation.resultats.impl.ResultatsPackageImpl#getStatistiques()
	 * @generated
	 */
	int STATISTIQUES = 4;

	/**
	 * The feature id for the '<em><b>Condition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATISTIQUES__CONDITION = 0;

	/**
	 * The feature id for the '<em><b>Minimum</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATISTIQUES__MINIMUM = 1;

	/**
	 * The feature id for the '<em><b>Maximum</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATISTIQUES__MAXIMUM = 2;

	/**
	 * The feature id for the '<em><b>Moyenne</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATISTIQUES__MOYENNE = 3;

	/**
	 * The feature id for the '<em><b>Mediane</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATISTIQUES__MEDIANE = 4;

	/**
	 * The feature id for the '<em><b>Ecart Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATISTIQUES__ECART_TYPE = 5;

	/**
	 * The feature id for the '<em><b>Quartile1</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATISTIQUES__QUARTILE1 = 6;

	/**
	 * The feature id for the '<em><b>Quartile3</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATISTIQUES__QUARTILE3 = 7;

	/**
	 * The number of structural features of the '<em>Statistiques</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATISTIQUES_FEATURE_COUNT = 8;

	/**
	 * The number of operations of the '<em>Statistiques</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int STATISTIQUES_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.resultats.OrigineNote <em>Origine Note</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.resultats.OrigineNote
	 * @see fr.n7.evaluation.resultats.impl.ResultatsPackageImpl#getOrigineNote()
	 * @generated
	 */
	int ORIGINE_NOTE = 5;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.resultats.Absence <em>Absence</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.resultats.Absence
	 * @see fr.n7.evaluation.resultats.impl.ResultatsPackageImpl#getAbsence()
	 * @generated
	 */
	int ABSENCE = 6;


	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.resultats.Releve <em>Releve</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Releve</em>'.
	 * @see fr.n7.evaluation.resultats.Releve
	 * @generated
	 */
	EClass getReleve();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.evaluation.resultats.Releve#getEpreuve <em>Epreuve</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Epreuve</em>'.
	 * @see fr.n7.evaluation.resultats.Releve#getEpreuve()
	 * @see #getReleve()
	 * @generated
	 */
	EReference getReleve_Epreuve();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.resultats.Releve#getResultats <em>Resultats</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Resultats</em>'.
	 * @see fr.n7.evaluation.resultats.Releve#getResultats()
	 * @see #getReleve()
	 * @generated
	 */
	EReference getReleve_Resultats();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.resultats.Releve#getTraitements <em>Traitements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Traitements</em>'.
	 * @see fr.n7.evaluation.resultats.Releve#getTraitements()
	 * @see #getReleve()
	 * @generated
	 */
	EReference getReleve_Traitements();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.resultats.Releve#getStatistiques <em>Statistiques</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Statistiques</em>'.
	 * @see fr.n7.evaluation.resultats.Releve#getStatistiques()
	 * @see #getReleve()
	 * @generated
	 */
	EReference getReleve_Statistiques();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.resultats.ResultatEtudiant <em>Resultat Etudiant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Resultat Etudiant</em>'.
	 * @see fr.n7.evaluation.resultats.ResultatEtudiant
	 * @generated
	 */
	EClass getResultatEtudiant();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.evaluation.resultats.ResultatEtudiant#getEtudiant <em>Etudiant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Etudiant</em>'.
	 * @see fr.n7.evaluation.resultats.ResultatEtudiant#getEtudiant()
	 * @see #getResultatEtudiant()
	 * @generated
	 */
	EReference getResultatEtudiant_Etudiant();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.resultats.ResultatEtudiant#getAbsence <em>Absence</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Absence</em>'.
	 * @see fr.n7.evaluation.resultats.ResultatEtudiant#getAbsence()
	 * @see #getResultatEtudiant()
	 * @generated
	 */
	EAttribute getResultatEtudiant_Absence();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.resultats.ResultatEtudiant#getCommentaire <em>Commentaire</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Commentaire</em>'.
	 * @see fr.n7.evaluation.resultats.ResultatEtudiant#getCommentaire()
	 * @see #getResultatEtudiant()
	 * @generated
	 */
	EAttribute getResultatEtudiant_Commentaire();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.resultats.ResultatEtudiant#getNotes <em>Notes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Notes</em>'.
	 * @see fr.n7.evaluation.resultats.ResultatEtudiant#getNotes()
	 * @see #getResultatEtudiant()
	 * @generated
	 */
	EReference getResultatEtudiant_Notes();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.resultats.Note <em>Note</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Note</em>'.
	 * @see fr.n7.evaluation.resultats.Note
	 * @generated
	 */
	EClass getNote();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.resultats.Note#getValeur <em>Valeur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Valeur</em>'.
	 * @see fr.n7.evaluation.resultats.Note#getValeur()
	 * @see #getNote()
	 * @generated
	 */
	EAttribute getNote_Valeur();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.resultats.Note#getOrigine <em>Origine</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Origine</em>'.
	 * @see fr.n7.evaluation.resultats.Note#getOrigine()
	 * @see #getNote()
	 * @generated
	 */
	EAttribute getNote_Origine();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.evaluation.resultats.Note#getPrecedente <em>Precedente</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Precedente</em>'.
	 * @see fr.n7.evaluation.resultats.Note#getPrecedente()
	 * @see #getNote()
	 * @generated
	 */
	EReference getNote_Precedente();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.evaluation.resultats.Note#getNotation <em>Notation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Notation</em>'.
	 * @see fr.n7.evaluation.resultats.Note#getNotation()
	 * @see #getNote()
	 * @generated
	 */
	EReference getNote_Notation();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.evaluation.resultats.Note#getTraitement <em>Traitement</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Traitement</em>'.
	 * @see fr.n7.evaluation.resultats.Note#getTraitement()
	 * @see #getNote()
	 * @generated
	 */
	EReference getNote_Traitement();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.resultats.Traitement <em>Traitement</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Traitement</em>'.
	 * @see fr.n7.evaluation.resultats.Traitement
	 * @generated
	 */
	EClass getTraitement();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.resultats.Traitement#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see fr.n7.evaluation.resultats.Traitement#getNom()
	 * @see #getTraitement()
	 * @generated
	 */
	EAttribute getTraitement_Nom();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.resultats.Traitement#getFormule <em>Formule</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Formule</em>'.
	 * @see fr.n7.evaluation.resultats.Traitement#getFormule()
	 * @see #getTraitement()
	 * @generated
	 */
	EAttribute getTraitement_Formule();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.resultats.Traitement#getCondition <em>Condition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Condition</em>'.
	 * @see fr.n7.evaluation.resultats.Traitement#getCondition()
	 * @see #getTraitement()
	 * @generated
	 */
	EAttribute getTraitement_Condition();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.resultats.Statistiques <em>Statistiques</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Statistiques</em>'.
	 * @see fr.n7.evaluation.resultats.Statistiques
	 * @generated
	 */
	EClass getStatistiques();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.resultats.Statistiques#getCondition <em>Condition</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Condition</em>'.
	 * @see fr.n7.evaluation.resultats.Statistiques#getCondition()
	 * @see #getStatistiques()
	 * @generated
	 */
	EAttribute getStatistiques_Condition();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.resultats.Statistiques#getMinimum <em>Minimum</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Minimum</em>'.
	 * @see fr.n7.evaluation.resultats.Statistiques#getMinimum()
	 * @see #getStatistiques()
	 * @generated
	 */
	EAttribute getStatistiques_Minimum();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.resultats.Statistiques#getMaximum <em>Maximum</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Maximum</em>'.
	 * @see fr.n7.evaluation.resultats.Statistiques#getMaximum()
	 * @see #getStatistiques()
	 * @generated
	 */
	EAttribute getStatistiques_Maximum();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.resultats.Statistiques#getMoyenne <em>Moyenne</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Moyenne</em>'.
	 * @see fr.n7.evaluation.resultats.Statistiques#getMoyenne()
	 * @see #getStatistiques()
	 * @generated
	 */
	EAttribute getStatistiques_Moyenne();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.resultats.Statistiques#getMediane <em>Mediane</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Mediane</em>'.
	 * @see fr.n7.evaluation.resultats.Statistiques#getMediane()
	 * @see #getStatistiques()
	 * @generated
	 */
	EAttribute getStatistiques_Mediane();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.resultats.Statistiques#getEcartType <em>Ecart Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Ecart Type</em>'.
	 * @see fr.n7.evaluation.resultats.Statistiques#getEcartType()
	 * @see #getStatistiques()
	 * @generated
	 */
	EAttribute getStatistiques_EcartType();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.resultats.Statistiques#getQuartile1 <em>Quartile1</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Quartile1</em>'.
	 * @see fr.n7.evaluation.resultats.Statistiques#getQuartile1()
	 * @see #getStatistiques()
	 * @generated
	 */
	EAttribute getStatistiques_Quartile1();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.resultats.Statistiques#getQuartile3 <em>Quartile3</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Quartile3</em>'.
	 * @see fr.n7.evaluation.resultats.Statistiques#getQuartile3()
	 * @see #getStatistiques()
	 * @generated
	 */
	EAttribute getStatistiques_Quartile3();

	/**
	 * Returns the meta object for enum '{@link fr.n7.evaluation.resultats.OrigineNote <em>Origine Note</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Origine Note</em>'.
	 * @see fr.n7.evaluation.resultats.OrigineNote
	 * @generated
	 */
	EEnum getOrigineNote();

	/**
	 * Returns the meta object for enum '{@link fr.n7.evaluation.resultats.Absence <em>Absence</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Absence</em>'.
	 * @see fr.n7.evaluation.resultats.Absence
	 * @generated
	 */
	EEnum getAbsence();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	ResultatsFactory getResultatsFactory();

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
		 * The meta object literal for the '{@link fr.n7.evaluation.resultats.impl.ReleveImpl <em>Releve</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.resultats.impl.ReleveImpl
		 * @see fr.n7.evaluation.resultats.impl.ResultatsPackageImpl#getReleve()
		 * @generated
		 */
		EClass RELEVE = eINSTANCE.getReleve();

		/**
		 * The meta object literal for the '<em><b>Epreuve</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RELEVE__EPREUVE = eINSTANCE.getReleve_Epreuve();

		/**
		 * The meta object literal for the '<em><b>Resultats</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RELEVE__RESULTATS = eINSTANCE.getReleve_Resultats();

		/**
		 * The meta object literal for the '<em><b>Traitements</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RELEVE__TRAITEMENTS = eINSTANCE.getReleve_Traitements();

		/**
		 * The meta object literal for the '<em><b>Statistiques</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RELEVE__STATISTIQUES = eINSTANCE.getReleve_Statistiques();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.resultats.impl.ResultatEtudiantImpl <em>Resultat Etudiant</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.resultats.impl.ResultatEtudiantImpl
		 * @see fr.n7.evaluation.resultats.impl.ResultatsPackageImpl#getResultatEtudiant()
		 * @generated
		 */
		EClass RESULTAT_ETUDIANT = eINSTANCE.getResultatEtudiant();

		/**
		 * The meta object literal for the '<em><b>Etudiant</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RESULTAT_ETUDIANT__ETUDIANT = eINSTANCE.getResultatEtudiant_Etudiant();

		/**
		 * The meta object literal for the '<em><b>Absence</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESULTAT_ETUDIANT__ABSENCE = eINSTANCE.getResultatEtudiant_Absence();

		/**
		 * The meta object literal for the '<em><b>Commentaire</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute RESULTAT_ETUDIANT__COMMENTAIRE = eINSTANCE.getResultatEtudiant_Commentaire();

		/**
		 * The meta object literal for the '<em><b>Notes</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference RESULTAT_ETUDIANT__NOTES = eINSTANCE.getResultatEtudiant_Notes();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.resultats.impl.NoteImpl <em>Note</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.resultats.impl.NoteImpl
		 * @see fr.n7.evaluation.resultats.impl.ResultatsPackageImpl#getNote()
		 * @generated
		 */
		EClass NOTE = eINSTANCE.getNote();

		/**
		 * The meta object literal for the '<em><b>Valeur</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NOTE__VALEUR = eINSTANCE.getNote_Valeur();

		/**
		 * The meta object literal for the '<em><b>Origine</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute NOTE__ORIGINE = eINSTANCE.getNote_Origine();

		/**
		 * The meta object literal for the '<em><b>Precedente</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference NOTE__PRECEDENTE = eINSTANCE.getNote_Precedente();

		/**
		 * The meta object literal for the '<em><b>Notation</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference NOTE__NOTATION = eINSTANCE.getNote_Notation();

		/**
		 * The meta object literal for the '<em><b>Traitement</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference NOTE__TRAITEMENT = eINSTANCE.getNote_Traitement();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.resultats.impl.TraitementImpl <em>Traitement</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.resultats.impl.TraitementImpl
		 * @see fr.n7.evaluation.resultats.impl.ResultatsPackageImpl#getTraitement()
		 * @generated
		 */
		EClass TRAITEMENT = eINSTANCE.getTraitement();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TRAITEMENT__NOM = eINSTANCE.getTraitement_Nom();

		/**
		 * The meta object literal for the '<em><b>Formule</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TRAITEMENT__FORMULE = eINSTANCE.getTraitement_Formule();

		/**
		 * The meta object literal for the '<em><b>Condition</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute TRAITEMENT__CONDITION = eINSTANCE.getTraitement_Condition();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.resultats.impl.StatistiquesImpl <em>Statistiques</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.resultats.impl.StatistiquesImpl
		 * @see fr.n7.evaluation.resultats.impl.ResultatsPackageImpl#getStatistiques()
		 * @generated
		 */
		EClass STATISTIQUES = eINSTANCE.getStatistiques();

		/**
		 * The meta object literal for the '<em><b>Condition</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STATISTIQUES__CONDITION = eINSTANCE.getStatistiques_Condition();

		/**
		 * The meta object literal for the '<em><b>Minimum</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STATISTIQUES__MINIMUM = eINSTANCE.getStatistiques_Minimum();

		/**
		 * The meta object literal for the '<em><b>Maximum</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STATISTIQUES__MAXIMUM = eINSTANCE.getStatistiques_Maximum();

		/**
		 * The meta object literal for the '<em><b>Moyenne</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STATISTIQUES__MOYENNE = eINSTANCE.getStatistiques_Moyenne();

		/**
		 * The meta object literal for the '<em><b>Mediane</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STATISTIQUES__MEDIANE = eINSTANCE.getStatistiques_Mediane();

		/**
		 * The meta object literal for the '<em><b>Ecart Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STATISTIQUES__ECART_TYPE = eINSTANCE.getStatistiques_EcartType();

		/**
		 * The meta object literal for the '<em><b>Quartile1</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STATISTIQUES__QUARTILE1 = eINSTANCE.getStatistiques_Quartile1();

		/**
		 * The meta object literal for the '<em><b>Quartile3</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute STATISTIQUES__QUARTILE3 = eINSTANCE.getStatistiques_Quartile3();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.resultats.OrigineNote <em>Origine Note</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.resultats.OrigineNote
		 * @see fr.n7.evaluation.resultats.impl.ResultatsPackageImpl#getOrigineNote()
		 * @generated
		 */
		EEnum ORIGINE_NOTE = eINSTANCE.getOrigineNote();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.resultats.Absence <em>Absence</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.resultats.Absence
		 * @see fr.n7.evaluation.resultats.impl.ResultatsPackageImpl#getAbsence()
		 * @generated
		 */
		EEnum ABSENCE = eINSTANCE.getAbsence();

	}

} //ResultatsPackage
