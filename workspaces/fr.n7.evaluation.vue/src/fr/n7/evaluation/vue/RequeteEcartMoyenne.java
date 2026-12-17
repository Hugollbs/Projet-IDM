/**
 */
package fr.n7.evaluation.vue;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Requete Ecart Moyenne</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.RequeteEcartMoyenne#getSource <em>Source</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.RequeteEcartMoyenne#getMultipleEcartType <em>Multiple Ecart Type</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.vue.VuePackage#getRequeteEcartMoyenne()
 * @model
 * @generated
 */
public interface RequeteEcartMoyenne extends Requete {
	/**
	 * Returns the value of the '<em><b>Source</b></em>' attribute.
	 * The literals are from the enumeration {@link fr.n7.evaluation.vue.SourceNote}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Source</em>' attribute.
	 * @see fr.n7.evaluation.vue.SourceNote
	 * @see #setSource(SourceNote)
	 * @see fr.n7.evaluation.vue.VuePackage#getRequeteEcartMoyenne_Source()
	 * @model required="true"
	 * @generated
	 */
	SourceNote getSource();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.RequeteEcartMoyenne#getSource <em>Source</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Source</em>' attribute.
	 * @see fr.n7.evaluation.vue.SourceNote
	 * @see #getSource()
	 * @generated
	 */
	void setSource(SourceNote value);

	/**
	 * Returns the value of the '<em><b>Multiple Ecart Type</b></em>' attribute.
	 * The default value is <code>"1.0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Multiple Ecart Type</em>' attribute.
	 * @see #setMultipleEcartType(double)
	 * @see fr.n7.evaluation.vue.VuePackage#getRequeteEcartMoyenne_MultipleEcartType()
	 * @model default="1.0" required="true"
	 * @generated
	 */
	double getMultipleEcartType();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.RequeteEcartMoyenne#getMultipleEcartType <em>Multiple Ecart Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Multiple Ecart Type</em>' attribute.
	 * @see #getMultipleEcartType()
	 * @generated
	 */
	void setMultipleEcartType(double value);

} // RequeteEcartMoyenne
