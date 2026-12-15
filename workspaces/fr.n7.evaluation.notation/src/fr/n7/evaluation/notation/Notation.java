/**
 */
package fr.n7.evaluation.notation;

import fr.n7.evaluation.matiere.Elements;
import fr.n7.evaluation.matiere.Intervenant;

import fr.n7.evalutaion.grille.Grille;
import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Notation</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.notation.Notation#getCorrecteur <em>Correcteur</em>}</li>
 *   <li>{@link fr.n7.evaluation.notation.Notation#getCible <em>Cible</em>}</li>
 *   <li>{@link fr.n7.evaluation.notation.Notation#getGrille <em>Grille</em>}</li>
 *   <li>{@link fr.n7.evaluation.notation.Notation#getEvaluations <em>Evaluations</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.notation.NotationPackage#getNotation()
 * @model
 * @generated
 */
public interface Notation extends Elements {
	/**
	 * Returns the value of the '<em><b>Correcteur</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Correcteur</em>' reference.
	 * @see #setCorrecteur(Intervenant)
	 * @see fr.n7.evaluation.notation.NotationPackage#getNotation_Correcteur()
	 * @model required="true"
	 * @generated
	 */
	Intervenant getCorrecteur();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.notation.Notation#getCorrecteur <em>Correcteur</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Correcteur</em>' reference.
	 * @see #getCorrecteur()
	 * @generated
	 */
	void setCorrecteur(Intervenant value);

	/**
	 * Returns the value of the '<em><b>Cible</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cible</em>' reference.
	 * @see #setCible(Elements)
	 * @see fr.n7.evaluation.notation.NotationPackage#getNotation_Cible()
	 * @model required="true"
	 * @generated
	 */
	Elements getCible();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.notation.Notation#getCible <em>Cible</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Cible</em>' reference.
	 * @see #getCible()
	 * @generated
	 */
	void setCible(Elements value);

	/**
	 * Returns the value of the '<em><b>Grille</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Grille</em>' reference.
	 * @see #setGrille(Grille)
	 * @see fr.n7.evaluation.notation.NotationPackage#getNotation_Grille()
	 * @model required="true"
	 * @generated
	 */
	Grille getGrille();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.notation.Notation#getGrille <em>Grille</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Grille</em>' reference.
	 * @see #getGrille()
	 * @generated
	 */
	void setGrille(Grille value);

	/**
	 * Returns the value of the '<em><b>Evaluations</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evaluation.notation.EvaluationCritere}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Evaluations</em>' containment reference list.
	 * @see fr.n7.evaluation.notation.NotationPackage#getNotation_Evaluations()
	 * @model containment="true"
	 * @generated
	 */
	EList<EvaluationCritere> getEvaluations();

} // Notation
