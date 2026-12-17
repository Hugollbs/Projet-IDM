/**
 */
package fr.n7.evaluation.grille;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Echelle Booleenne</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.grille.EchelleBooleenne#getVrai <em>Vrai</em>}</li>
 *   <li>{@link fr.n7.evaluation.grille.EchelleBooleenne#getFaux <em>Faux</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.grille.GrillePackage#getEchelleBooleenne()
 * @model
 * @generated
 */
public interface EchelleBooleenne extends Echelle {
	/**
	 * Returns the value of the '<em><b>Vrai</b></em>' attribute.
	 * The default value is <code>"1"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Vrai</em>' attribute.
	 * @see #setVrai(double)
	 * @see fr.n7.evaluation.grille.GrillePackage#getEchelleBooleenne_Vrai()
	 * @model default="1"
	 * @generated
	 */
	double getVrai();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.grille.EchelleBooleenne#getVrai <em>Vrai</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Vrai</em>' attribute.
	 * @see #getVrai()
	 * @generated
	 */
	void setVrai(double value);

	/**
	 * Returns the value of the '<em><b>Faux</b></em>' attribute.
	 * The default value is <code>"0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Faux</em>' attribute.
	 * @see #setFaux(double)
	 * @see fr.n7.evaluation.grille.GrillePackage#getEchelleBooleenne_Faux()
	 * @model default="0"
	 * @generated
	 */
	double getFaux();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.grille.EchelleBooleenne#getFaux <em>Faux</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Faux</em>' attribute.
	 * @see #getFaux()
	 * @generated
	 */
	void setFaux(double value);

} // EchelleBooleenne
