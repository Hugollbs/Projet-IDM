/**
 */
package fr.n7.evaluation.notation;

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
 * @see fr.n7.evaluation.notation.NotationFactory
 * @model kind="package"
 * @generated
 */
public interface NotationPackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "notation";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://fr.n7.evaluation/notation";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "notation";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	NotationPackage eINSTANCE = fr.n7.evaluation.notation.impl.NotationPackageImpl.init();

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.notation.impl.NotationImpl <em>Notation</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.notation.impl.NotationImpl
	 * @see fr.n7.evaluation.notation.impl.NotationPackageImpl#getNotation()
	 * @generated
	 */
	int NOTATION = 0;

	/**
	 * The feature id for the '<em><b>Meta Donnees</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTATION__META_DONNEES = MatierePackage.ELEMENTS__META_DONNEES;

	/**
	 * The feature id for the '<em><b>Correcteur</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTATION__CORRECTEUR = MatierePackage.ELEMENTS_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Cible</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTATION__CIBLE = MatierePackage.ELEMENTS_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Grille</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTATION__GRILLE = MatierePackage.ELEMENTS_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Evaluations</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTATION__EVALUATIONS = MatierePackage.ELEMENTS_FEATURE_COUNT + 3;

	/**
	 * The number of structural features of the '<em>Notation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTATION_FEATURE_COUNT = MatierePackage.ELEMENTS_FEATURE_COUNT + 4;

	/**
	 * The number of operations of the '<em>Notation</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int NOTATION_OPERATION_COUNT = MatierePackage.ELEMENTS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.notation.impl.EvaluationCritereImpl <em>Evaluation Critere</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.notation.impl.EvaluationCritereImpl
	 * @see fr.n7.evaluation.notation.impl.NotationPackageImpl#getEvaluationCritere()
	 * @generated
	 */
	int EVALUATION_CRITERE = 1;

	/**
	 * The feature id for the '<em><b>Critere</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION_CRITERE__CRITERE = 0;

	/**
	 * The feature id for the '<em><b>Valeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION_CRITERE__VALEUR = 1;

	/**
	 * The feature id for the '<em><b>Not Applicable</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION_CRITERE__NOT_APPLICABLE = 2;

	/**
	 * The feature id for the '<em><b>Commentaire</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION_CRITERE__COMMENTAIRE = 3;

	/**
	 * The feature id for the '<em><b>Origine</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION_CRITERE__ORIGINE = 4;

	/**
	 * The number of structural features of the '<em>Evaluation Critere</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION_CRITERE_FEATURE_COUNT = 5;

	/**
	 * The number of operations of the '<em>Evaluation Critere</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EVALUATION_CRITERE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.notation.Origine <em>Origine</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.notation.Origine
	 * @see fr.n7.evaluation.notation.impl.NotationPackageImpl#getOrigine()
	 * @generated
	 */
	int ORIGINE = 2;


	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.notation.Notation <em>Notation</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Notation</em>'.
	 * @see fr.n7.evaluation.notation.Notation
	 * @generated
	 */
	EClass getNotation();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.evaluation.notation.Notation#getCorrecteur <em>Correcteur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Correcteur</em>'.
	 * @see fr.n7.evaluation.notation.Notation#getCorrecteur()
	 * @see #getNotation()
	 * @generated
	 */
	EReference getNotation_Correcteur();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.evaluation.notation.Notation#getCible <em>Cible</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Cible</em>'.
	 * @see fr.n7.evaluation.notation.Notation#getCible()
	 * @see #getNotation()
	 * @generated
	 */
	EReference getNotation_Cible();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.evaluation.notation.Notation#getGrille <em>Grille</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Grille</em>'.
	 * @see fr.n7.evaluation.notation.Notation#getGrille()
	 * @see #getNotation()
	 * @generated
	 */
	EReference getNotation_Grille();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.notation.Notation#getEvaluations <em>Evaluations</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Evaluations</em>'.
	 * @see fr.n7.evaluation.notation.Notation#getEvaluations()
	 * @see #getNotation()
	 * @generated
	 */
	EReference getNotation_Evaluations();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.notation.EvaluationCritere <em>Evaluation Critere</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Evaluation Critere</em>'.
	 * @see fr.n7.evaluation.notation.EvaluationCritere
	 * @generated
	 */
	EClass getEvaluationCritere();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.evaluation.notation.EvaluationCritere#getCritere <em>Critere</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Critere</em>'.
	 * @see fr.n7.evaluation.notation.EvaluationCritere#getCritere()
	 * @see #getEvaluationCritere()
	 * @generated
	 */
	EReference getEvaluationCritere_Critere();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.notation.EvaluationCritere#getValeur <em>Valeur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Valeur</em>'.
	 * @see fr.n7.evaluation.notation.EvaluationCritere#getValeur()
	 * @see #getEvaluationCritere()
	 * @generated
	 */
	EAttribute getEvaluationCritere_Valeur();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.notation.EvaluationCritere#isNotApplicable <em>Not Applicable</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Not Applicable</em>'.
	 * @see fr.n7.evaluation.notation.EvaluationCritere#isNotApplicable()
	 * @see #getEvaluationCritere()
	 * @generated
	 */
	EAttribute getEvaluationCritere_NotApplicable();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.notation.EvaluationCritere#getCommentaire <em>Commentaire</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Commentaire</em>'.
	 * @see fr.n7.evaluation.notation.EvaluationCritere#getCommentaire()
	 * @see #getEvaluationCritere()
	 * @generated
	 */
	EAttribute getEvaluationCritere_Commentaire();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.notation.EvaluationCritere#getOrigine <em>Origine</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Origine</em>'.
	 * @see fr.n7.evaluation.notation.EvaluationCritere#getOrigine()
	 * @see #getEvaluationCritere()
	 * @generated
	 */
	EAttribute getEvaluationCritere_Origine();

	/**
	 * Returns the meta object for enum '{@link fr.n7.evaluation.notation.Origine <em>Origine</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Origine</em>'.
	 * @see fr.n7.evaluation.notation.Origine
	 * @generated
	 */
	EEnum getOrigine();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	NotationFactory getNotationFactory();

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
		 * The meta object literal for the '{@link fr.n7.evaluation.notation.impl.NotationImpl <em>Notation</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.notation.impl.NotationImpl
		 * @see fr.n7.evaluation.notation.impl.NotationPackageImpl#getNotation()
		 * @generated
		 */
		EClass NOTATION = eINSTANCE.getNotation();

		/**
		 * The meta object literal for the '<em><b>Correcteur</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference NOTATION__CORRECTEUR = eINSTANCE.getNotation_Correcteur();

		/**
		 * The meta object literal for the '<em><b>Cible</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference NOTATION__CIBLE = eINSTANCE.getNotation_Cible();

		/**
		 * The meta object literal for the '<em><b>Grille</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference NOTATION__GRILLE = eINSTANCE.getNotation_Grille();

		/**
		 * The meta object literal for the '<em><b>Evaluations</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference NOTATION__EVALUATIONS = eINSTANCE.getNotation_Evaluations();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.notation.impl.EvaluationCritereImpl <em>Evaluation Critere</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.notation.impl.EvaluationCritereImpl
		 * @see fr.n7.evaluation.notation.impl.NotationPackageImpl#getEvaluationCritere()
		 * @generated
		 */
		EClass EVALUATION_CRITERE = eINSTANCE.getEvaluationCritere();

		/**
		 * The meta object literal for the '<em><b>Critere</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference EVALUATION_CRITERE__CRITERE = eINSTANCE.getEvaluationCritere_Critere();

		/**
		 * The meta object literal for the '<em><b>Valeur</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVALUATION_CRITERE__VALEUR = eINSTANCE.getEvaluationCritere_Valeur();

		/**
		 * The meta object literal for the '<em><b>Not Applicable</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVALUATION_CRITERE__NOT_APPLICABLE = eINSTANCE.getEvaluationCritere_NotApplicable();

		/**
		 * The meta object literal for the '<em><b>Commentaire</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVALUATION_CRITERE__COMMENTAIRE = eINSTANCE.getEvaluationCritere_Commentaire();

		/**
		 * The meta object literal for the '<em><b>Origine</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EVALUATION_CRITERE__ORIGINE = eINSTANCE.getEvaluationCritere_Origine();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.notation.Origine <em>Origine</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.notation.Origine
		 * @see fr.n7.evaluation.notation.impl.NotationPackageImpl#getOrigine()
		 * @generated
		 */
		EEnum ORIGINE = eINSTANCE.getOrigine();

	}

} //NotationPackage
