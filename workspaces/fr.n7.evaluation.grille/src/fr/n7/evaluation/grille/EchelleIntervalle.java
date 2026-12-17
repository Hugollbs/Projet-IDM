/**
 */
package fr.n7.evaluation.grille;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Echelle Intervalle</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.grille.EchelleIntervalle#getMin <em>Min</em>}</li>
 *   <li>{@link fr.n7.evaluation.grille.EchelleIntervalle#getMax <em>Max</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.grille.GrillePackage#getEchelleIntervalle()
 * @model
 * @generated
 */
public interface EchelleIntervalle extends Echelle {
	/**
	 * Returns the value of the '<em><b>Min</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Min</em>' attribute.
	 * @see #setMin(double)
	 * @see fr.n7.evaluation.grille.GrillePackage#getEchelleIntervalle_Min()
	 * @model
	 * @generated
	 */
	double getMin();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.grille.EchelleIntervalle#getMin <em>Min</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Min</em>' attribute.
	 * @see #getMin()
	 * @generated
	 */
	void setMin(double value);

	/**
	 * Returns the value of the '<em><b>Max</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Max</em>' attribute.
	 * @see #setMax(double)
	 * @see fr.n7.evaluation.grille.GrillePackage#getEchelleIntervalle_Max()
	 * @model
	 * @generated
	 */
	double getMax();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.grille.EchelleIntervalle#getMax <em>Max</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Max</em>' attribute.
	 * @see #getMax()
	 * @generated
	 */
	void setMax(double value);

} // EchelleIntervalle
