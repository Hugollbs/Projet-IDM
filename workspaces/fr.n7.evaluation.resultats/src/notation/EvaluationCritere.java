/**
 */
package notation;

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
 *   <li>{@link notation.EvaluationCritere#getValeur <em>Valeur</em>}</li>
 *   <li>{@link notation.EvaluationCritere#isNotApplicable <em>Not Applicable</em>}</li>
 *   <li>{@link notation.EvaluationCritere#getCommentaire <em>Commentaire</em>}</li>
 *   <li>{@link notation.EvaluationCritere#getOrigine <em>Origine</em>}</li>
 * </ul>
 *
 * @see notation.NotationPackage#getEvaluationCritere()
 * @model
 * @generated
 */
public interface EvaluationCritere extends EObject {
	/**
	 * Returns the value of the '<em><b>Valeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Valeur</em>' attribute.
	 * @see #setValeur(String)
	 * @see notation.NotationPackage#getEvaluationCritere_Valeur()
	 * @model
	 * @generated
	 */
	String getValeur();

	/**
	 * Sets the value of the '{@link notation.EvaluationCritere#getValeur <em>Valeur</em>}' attribute.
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
	 * @see notation.NotationPackage#getEvaluationCritere_NotApplicable()
	 * @model default="false" required="true"
	 * @generated
	 */
	boolean isNotApplicable();

	/**
	 * Sets the value of the '{@link notation.EvaluationCritere#isNotApplicable <em>Not Applicable</em>}' attribute.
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
	 * @see notation.NotationPackage#getEvaluationCritere_Commentaire()
	 * @model
	 * @generated
	 */
	String getCommentaire();

	/**
	 * Sets the value of the '{@link notation.EvaluationCritere#getCommentaire <em>Commentaire</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Commentaire</em>' attribute.
	 * @see #getCommentaire()
	 * @generated
	 */
	void setCommentaire(String value);

	/**
	 * Returns the value of the '<em><b>Origine</b></em>' attribute.
	 * The literals are from the enumeration {@link notation.Origine}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Origine</em>' attribute.
	 * @see notation.Origine
	 * @see #setOrigine(Origine)
	 * @see notation.NotationPackage#getEvaluationCritere_Origine()
	 * @model required="true"
	 * @generated
	 */
	Origine getOrigine();

	/**
	 * Sets the value of the '{@link notation.EvaluationCritere#getOrigine <em>Origine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Origine</em>' attribute.
	 * @see notation.Origine
	 * @see #getOrigine()
	 * @generated
	 */
	void setOrigine(Origine value);

} // EvaluationCritere
