/**
 */
package fr.n7.evaluation.vue;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Colonne Export</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.ColonneExport#getEnTete <em>En Tete</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.ColonneExport#getType <em>Type</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.ColonneExport#getValeur <em>Valeur</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.ColonneExport#isNormaliser <em>Normaliser</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.vue.VuePackage#getColonneExport()
 * @model
 * @generated
 */
public interface ColonneExport extends EObject {
	/**
	 * Returns the value of the '<em><b>En Tete</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>En Tete</em>' attribute.
	 * @see #setEnTete(String)
	 * @see fr.n7.evaluation.vue.VuePackage#getColonneExport_EnTete()
	 * @model required="true"
	 * @generated
	 */
	String getEnTete();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.ColonneExport#getEnTete <em>En Tete</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>En Tete</em>' attribute.
	 * @see #getEnTete()
	 * @generated
	 */
	void setEnTete(String value);

	/**
	 * Returns the value of the '<em><b>Type</b></em>' attribute.
	 * The literals are from the enumeration {@link fr.n7.evaluation.vue.TypeColonne}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Type</em>' attribute.
	 * @see fr.n7.evaluation.vue.TypeColonne
	 * @see #setType(TypeColonne)
	 * @see fr.n7.evaluation.vue.VuePackage#getColonneExport_Type()
	 * @model required="true"
	 * @generated
	 */
	TypeColonne getType();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.ColonneExport#getType <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Type</em>' attribute.
	 * @see fr.n7.evaluation.vue.TypeColonne
	 * @see #getType()
	 * @generated
	 */
	void setType(TypeColonne value);

	/**
	 * Returns the value of the '<em><b>Valeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Valeur</em>' attribute.
	 * @see #setValeur(String)
	 * @see fr.n7.evaluation.vue.VuePackage#getColonneExport_Valeur()
	 * @model
	 * @generated
	 */
	String getValeur();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.ColonneExport#getValeur <em>Valeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Valeur</em>' attribute.
	 * @see #getValeur()
	 * @generated
	 */
	void setValeur(String value);

	/**
	 * Returns the value of the '<em><b>Normaliser</b></em>' attribute.
	 * The default value is <code>"false"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Normaliser</em>' attribute.
	 * @see #setNormaliser(boolean)
	 * @see fr.n7.evaluation.vue.VuePackage#getColonneExport_Normaliser()
	 * @model default="false" required="true"
	 * @generated
	 */
	boolean isNormaliser();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.ColonneExport#isNormaliser <em>Normaliser</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Normaliser</em>' attribute.
	 * @see #isNormaliser()
	 * @generated
	 */
	void setNormaliser(boolean value);

} // ColonneExport
