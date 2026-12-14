/**
 */
package fr.n7.evaluation.matiere;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Epreuve</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.matiere.Epreuve#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.Epreuve#getType <em>Type</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.Epreuve#getCoefficient <em>Coefficient</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.matiere.MatierePackage#getEpreuve()
 * @model
 * @generated
 */
public interface Epreuve extends Elements {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see fr.n7.evaluation.matiere.MatierePackage#getEpreuve_Nom()
	 * @model required="true"
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.matiere.Epreuve#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * The literals are from the enumeration {@link fr.n7.evaluation.matiere.TypeEpreuve}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see fr.n7.evaluation.matiere.TypeEpreuve
	 * @see #setType(TypeEpreuve)
	 * @see fr.n7.evaluation.matiere.MatierePackage#getEpreuve_Type()
	 * @model required="true"
	 * @generated
	 */
	TypeEpreuve getType();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.matiere.Epreuve#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see fr.n7.evaluation.matiere.TypeEpreuve
	 * @see #getType()
	 * @generated
	 */
	void setType(TypeEpreuve value);

	/**
	 * Returns the value of the '<em><b>Coefficient</b></em>' attribute.
	 * The default value is <code>"1.0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Coefficient</em>' attribute.
	 * @see #setCoefficient(double)
	 * @see fr.n7.evaluation.matiere.MatierePackage#getEpreuve_Coefficient()
	 * @model default="1.0" required="true"
	 * @generated
	 */
	double getCoefficient();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.matiere.Epreuve#getCoefficient <em>Coefficient</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Coefficient</em>' attribute.
	 * @see #getCoefficient()
	 * @generated
	 */
	void setCoefficient(double value);

} // Epreuve
