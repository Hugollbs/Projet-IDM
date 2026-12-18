/**
 */
package fr.n7.evaluation.vue;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Histogramme</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.Histogramme#getLargeurIntervalle <em>Largeur Intervalle</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.Histogramme#getCategorieDecoupage <em>Categorie Decoupage</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.vue.VuePackage#getHistogramme()
 * @model
 * @generated
 */
public interface Histogramme extends Graphique {
	/**
	 * Returns the value of the '<em><b>Largeur Intervalle</b></em>' attribute.
	 * The default value is <code>"2.0"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Largeur Intervalle</em>' attribute.
	 * @see #setLargeurIntervalle(double)
	 * @see fr.n7.evaluation.vue.VuePackage#getHistogramme_LargeurIntervalle()
	 * @model default="2.0" required="true"
	 * @generated
	 */
	double getLargeurIntervalle();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.Histogramme#getLargeurIntervalle <em>Largeur Intervalle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Largeur Intervalle</em>' attribute.
	 * @see #getLargeurIntervalle()
	 * @generated
	 */
	void setLargeurIntervalle(double value);

	/**
	 * Returns the value of the '<em><b>Categorie Decoupage</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Categorie Decoupage</em>' attribute.
	 * @see #setCategorieDecoupage(String)
	 * @see fr.n7.evaluation.vue.VuePackage#getHistogramme_CategorieDecoupage()
	 * @model
	 * @generated
	 */
	String getCategorieDecoupage();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.Histogramme#getCategorieDecoupage <em>Categorie Decoupage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Categorie Decoupage</em>' attribute.
	 * @see #getCategorieDecoupage()
	 * @generated
	 */
	void setCategorieDecoupage(String value);

} // Histogramme
