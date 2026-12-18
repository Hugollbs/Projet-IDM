/**
 */
package fr.n7.evaluation.vue;

import fr.n7.evaluation.matiere.Groupe;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Requete Groupe</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.RequeteGroupe#getGroupe <em>Groupe</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.vue.VuePackage#getRequeteGroupe()
 * @model
 * @generated
 */
public interface RequeteGroupe extends Requete {
	/**
	 * Returns the value of the '<em><b>Groupe</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Groupe</em>' reference.
	 * @see #setGroupe(Groupe)
	 * @see fr.n7.evaluation.vue.VuePackage#getRequeteGroupe_Groupe()
	 * @model required="true"
	 * @generated
	 */
	Groupe getGroupe();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.RequeteGroupe#getGroupe <em>Groupe</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Groupe</em>' reference.
	 * @see #getGroupe()
	 * @generated
	 */
	void setGroupe(Groupe value);

} // RequeteGroupe
