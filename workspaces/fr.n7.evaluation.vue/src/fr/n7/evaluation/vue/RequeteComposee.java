/**
 */
package fr.n7.evaluation.vue;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Requete Composee</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.RequeteComposee#getOperateur <em>Operateur</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.RequeteComposee#getOperandes <em>Operandes</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.vue.VuePackage#getRequeteComposee()
 * @model
 * @generated
 */
public interface RequeteComposee extends Requete {
	/**
	 * Returns the value of the '<em><b>Operateur</b></em>' attribute.
	 * The literals are from the enumeration {@link fr.n7.evaluation.vue.OperateurLogique}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Operateur</em>' attribute.
	 * @see fr.n7.evaluation.vue.OperateurLogique
	 * @see #setOperateur(OperateurLogique)
	 * @see fr.n7.evaluation.vue.VuePackage#getRequeteComposee_Operateur()
	 * @model required="true"
	 * @generated
	 */
	OperateurLogique getOperateur();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.RequeteComposee#getOperateur <em>Operateur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Operateur</em>' attribute.
	 * @see fr.n7.evaluation.vue.OperateurLogique
	 * @see #getOperateur()
	 * @generated
	 */
	void setOperateur(OperateurLogique value);

	/**
	 * Returns the value of the '<em><b>Operandes</b></em>' reference list.
	 * The list contents are of type {@link fr.n7.evaluation.vue.Requete}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Operandes</em>' reference list.
	 * @see fr.n7.evaluation.vue.VuePackage#getRequeteComposee_Operandes()
	 * @model lower="2"
	 * @generated
	 */
	EList<Requete> getOperandes();

} // RequeteComposee
