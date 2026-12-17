/**
 */
package fr.n7.evaluation.vue;

import fr.n7.evaluation.resultats.Absence;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Requete Absence</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.RequeteAbsence#getAbsence <em>Absence</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.vue.VuePackage#getRequeteAbsence()
 * @model
 * @generated
 */
public interface RequeteAbsence extends Requete {
	/**
	 * Returns the value of the '<em><b>Absence</b></em>' attribute.
	 * The literals are from the enumeration {@link fr.n7.evaluation.resultats.Absence}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Absence</em>' attribute.
	 * @see fr.n7.evaluation.resultats.Absence
	 * @see #setAbsence(Absence)
	 * @see fr.n7.evaluation.vue.VuePackage#getRequeteAbsence_Absence()
	 * @model required="true"
	 * @generated
	 */
	Absence getAbsence();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.RequeteAbsence#getAbsence <em>Absence</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Absence</em>' attribute.
	 * @see fr.n7.evaluation.resultats.Absence
	 * @see #getAbsence()
	 * @generated
	 */
	void setAbsence(Absence value);

} // RequeteAbsence
