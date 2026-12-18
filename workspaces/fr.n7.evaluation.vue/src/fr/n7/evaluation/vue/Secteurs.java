/**
 */
package fr.n7.evaluation.vue;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Secteurs</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.Secteurs#getSeuilReussite <em>Seuil Reussite</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.vue.VuePackage#getSecteurs()
 * @model
 * @generated
 */
public interface Secteurs extends Graphique {
	/**
	 * Returns the value of the '<em><b>Seuil Reussite</b></em>' attribute.
	 * The default value is <code>"10.0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Seuil Reussite</em>' attribute.
	 * @see #setSeuilReussite(double)
	 * @see fr.n7.evaluation.vue.VuePackage#getSecteurs_SeuilReussite()
	 * @model default="10.0" required="true"
	 * @generated
	 */
	double getSeuilReussite();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.Secteurs#getSeuilReussite <em>Seuil Reussite</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Seuil Reussite</em>' attribute.
	 * @see #getSeuilReussite()
	 * @generated
	 */
	void setSeuilReussite(double value);

} // Secteurs
