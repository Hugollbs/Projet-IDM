/**
 */
package fr.n7.evaluation.vue;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Requete Seuil</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.RequeteSeuil#getSource <em>Source</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.RequeteSeuil#getComparateur <em>Comparateur</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.RequeteSeuil#getSeuil <em>Seuil</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.vue.VuePackage#getRequeteSeuil()
 * @model
 * @generated
 */
public interface RequeteSeuil extends Requete {
	/**
	 * Returns the value of the '<em><b>Source</b></em>' attribute.
	 * The literals are from the enumeration {@link fr.n7.evaluation.vue.SourceNote}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Source</em>' attribute.
	 * @see fr.n7.evaluation.vue.SourceNote
	 * @see #setSource(SourceNote)
	 * @see fr.n7.evaluation.vue.VuePackage#getRequeteSeuil_Source()
	 * @model required="true"
	 * @generated
	 */
	SourceNote getSource();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.RequeteSeuil#getSource <em>Source</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Source</em>' attribute.
	 * @see fr.n7.evaluation.vue.SourceNote
	 * @see #getSource()
	 * @generated
	 */
	void setSource(SourceNote value);

	/**
	 * Returns the value of the '<em><b>Comparateur</b></em>' attribute.
	 * The literals are from the enumeration {@link fr.n7.evaluation.vue.Comparateur}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Comparateur</em>' attribute.
	 * @see fr.n7.evaluation.vue.Comparateur
	 * @see #setComparateur(Comparateur)
	 * @see fr.n7.evaluation.vue.VuePackage#getRequeteSeuil_Comparateur()
	 * @model required="true"
	 * @generated
	 */
	Comparateur getComparateur();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.RequeteSeuil#getComparateur <em>Comparateur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Comparateur</em>' attribute.
	 * @see fr.n7.evaluation.vue.Comparateur
	 * @see #getComparateur()
	 * @generated
	 */
	void setComparateur(Comparateur value);

	/**
	 * Returns the value of the '<em><b>Seuil</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Seuil</em>' attribute.
	 * @see #setSeuil(double)
	 * @see fr.n7.evaluation.vue.VuePackage#getRequeteSeuil_Seuil()
	 * @model required="true"
	 * @generated
	 */
	double getSeuil();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.RequeteSeuil#getSeuil <em>Seuil</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Seuil</em>' attribute.
	 * @see #getSeuil()
	 * @generated
	 */
	void setSeuil(double value);

} // RequeteSeuil
