/**
 */
package simplepdl;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Ressources</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link simplepdl.Ressources#getName <em>Name</em>}</li>
 *   <li>{@link simplepdl.Ressources#getNbr <em>Nbr</em>}</li>
 * </ul>
 *
 * @see simplepdl.SimplepdlPackage#getRessources()
 * @model
 * @generated
 */
public interface Ressources extends ProcessElement {
	/**
	 * Returns the value of the '<em><b>Name</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Name</em>' attribute.
	 * @see #setName(String)
	 * @see simplepdl.SimplepdlPackage#getRessources_Name()
	 * @model
	 * @generated
	 */
	String getName();

	/**
	 * Sets the value of the '{@link simplepdl.Ressources#getName <em>Name</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Name</em>' attribute.
	 * @see #getName()
	 * @generated
	 */
	void setName(String value);

	/**
	 * Returns the value of the '<em><b>Nbr</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nbr</em>' attribute.
	 * @see #setNbr(int)
	 * @see simplepdl.SimplepdlPackage#getRessources_Nbr()
	 * @model
	 * @generated
	 */
	int getNbr();

	/**
	 * Sets the value of the '{@link simplepdl.Ressources#getNbr <em>Nbr</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nbr</em>' attribute.
	 * @see #getNbr()
	 * @generated
	 */
	void setNbr(int value);

} // Ressources
