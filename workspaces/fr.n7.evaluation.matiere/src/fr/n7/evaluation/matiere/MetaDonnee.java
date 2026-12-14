/**
 */
package fr.n7.evaluation.matiere;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Meta Donnee</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.matiere.MetaDonnee#getCle <em>Cle</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.MetaDonnee#getValeur <em>Valeur</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.matiere.MatierePackage#getMetaDonnee()
 * @model
 * @generated
 */
public interface MetaDonnee extends EObject {
	/**
	 * Returns the value of the '<em><b>Cle</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Cle</em>' attribute.
	 * @see #setCle(String)
	 * @see fr.n7.evaluation.matiere.MatierePackage#getMetaDonnee_Cle()
	 * @model required="true"
	 * @generated
	 */
	String getCle();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.matiere.MetaDonnee#getCle <em>Cle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Cle</em>' attribute.
	 * @see #getCle()
	 * @generated
	 */
	void setCle(String value);

	/**
	 * Returns the value of the '<em><b>Valeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Valeur</em>' attribute.
	 * @see #setValeur(String)
	 * @see fr.n7.evaluation.matiere.MatierePackage#getMetaDonnee_Valeur()
	 * @model
	 * @generated
	 */
	String getValeur();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.matiere.MetaDonnee#getValeur <em>Valeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Valeur</em>' attribute.
	 * @see #getValeur()
	 * @generated
	 */
	void setValeur(String value);

} // MetaDonnee
