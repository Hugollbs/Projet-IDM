/**
 */
package fr.n7.evaluation.resultats;

import fr.n7.evaluation.matiere.Elements;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Traitement</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.resultats.Traitement#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.Traitement#getFormule <em>Formule</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.Traitement#getCondition <em>Condition</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.resultats.ResultatsPackage#getTraitement()
 * @model
 * @generated
 */
public interface Traitement extends Elements {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getTraitement_Nom()
	 * @model required="true"
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.resultats.Traitement#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Formule</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Formule</em>' attribute.
	 * @see #setFormule(String)
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getTraitement_Formule()
	 * @model required="true"
	 * @generated
	 */
	String getFormule();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.resultats.Traitement#getFormule <em>Formule</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Formule</em>' attribute.
	 * @see #getFormule()
	 * @generated
	 */
	void setFormule(String value);

	/**
	 * Returns the value of the '<em><b>Condition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Condition</em>' attribute.
	 * @see #setCondition(String)
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getTraitement_Condition()
	 * @model
	 * @generated
	 */
	String getCondition();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.resultats.Traitement#getCondition <em>Condition</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Condition</em>' attribute.
	 * @see #getCondition()
	 * @generated
	 */
	void setCondition(String value);

} // Traitement
