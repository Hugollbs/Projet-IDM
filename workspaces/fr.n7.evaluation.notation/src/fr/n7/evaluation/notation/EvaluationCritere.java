/**
 */
package fr.n7.evaluation.notation;

import fr.n7.evalutaion.grille.Critere;
import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Evaluation Critere</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.notation.EvaluationCritere#getCritere <em>Critere</em>}</li>
 *   <li>{@link fr.n7.evaluation.notation.EvaluationCritere#getValeur <em>Valeur</em>}</li>
 *   <li>{@link fr.n7.evaluation.notation.EvaluationCritere#isNotApplicable <em>Not Applicable</em>}</li>
 *   <li>{@link fr.n7.evaluation.notation.EvaluationCritere#getCommentaire <em>Commentaire</em>}</li>
 *   <li>{@link fr.n7.evaluation.notation.EvaluationCritere#getOrigine <em>Origine</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.notation.NotationPackage#getEvaluationCritere()
 * @model
 * @generated
 */
public interface EvaluationCritere extends EObject {
	/**
	 * Returns the value of the '<em><b>Critere</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Critere</em>' reference.
	 * @see #setCritere(Critere)
	 * @see fr.n7.evaluation.notation.NotationPackage#getEvaluationCritere_Critere()
	 * @model required="true"
	 * @generated
	 */
	Critere getCritere();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.notation.EvaluationCritere#getCritere <em>Critere</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Critere</em>' reference.
	 * @see #getCritere()
	 * @generated
	 */
	void setCritere(Critere value);

	/**
	 * Returns the value of the '<em><b>Valeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Valeur</em>' attribute.
	 * @see #setValeur(String)
	 * @see fr.n7.evaluation.notation.NotationPackage#getEvaluationCritere_Valeur()
	 * @model
	 * @generated
	 */
	String getValeur();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.notation.EvaluationCritere#getValeur <em>Valeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Valeur</em>' attribute.
	 * @see #getValeur()
	 * @generated
	 */
	void setValeur(String value);

	/**
	 * Returns the value of the '<em><b>Not Applicable</b></em>' attribute.
	 * The default value is <code>"false"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Not Applicable</em>' attribute.
	 * @see #setNotApplicable(boolean)
	 * @see fr.n7.evaluation.notation.NotationPackage#getEvaluationCritere_NotApplicable()
	 * @model default="false" required="true"
	 * @generated
	 */
	boolean isNotApplicable();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.notation.EvaluationCritere#isNotApplicable <em>Not Applicable</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Not Applicable</em>' attribute.
	 * @see #isNotApplicable()
	 * @generated
	 */
	void setNotApplicable(boolean value);

	/**
	 * Returns the value of the '<em><b>Commentaire</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Commentaire</em>' attribute.
	 * @see #setCommentaire(String)
	 * @see fr.n7.evaluation.notation.NotationPackage#getEvaluationCritere_Commentaire()
	 * @model
	 * @generated
	 */
	String getCommentaire();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.notation.EvaluationCritere#getCommentaire <em>Commentaire</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Commentaire</em>' attribute.
	 * @see #getCommentaire()
	 * @generated
	 */
	void setCommentaire(String value);

	/**
	 * Returns the value of the '<em><b>Origine</b></em>' attribute.
	 * The literals are from the enumeration {@link fr.n7.evaluation.notation.Origine}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Origine</em>' attribute.
	 * @see fr.n7.evaluation.notation.Origine
	 * @see #setOrigine(Origine)
	 * @see fr.n7.evaluation.notation.NotationPackage#getEvaluationCritere_Origine()
	 * @model required="true"
	 * @generated
	 */
	Origine getOrigine();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.notation.EvaluationCritere#getOrigine <em>Origine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Origine</em>' attribute.
	 * @see fr.n7.evaluation.notation.Origine
	 * @see #getOrigine()
	 * @generated
	 */
	void setOrigine(Origine value);

} // EvaluationCritere
