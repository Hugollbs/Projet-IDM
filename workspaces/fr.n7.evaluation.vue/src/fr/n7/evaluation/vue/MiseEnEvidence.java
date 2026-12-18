/**
 */
package fr.n7.evaluation.vue;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Mise En Evidence</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.MiseEnEvidence#getRequete <em>Requete</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.MiseEnEvidence#getCouleur <em>Couleur</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.vue.VuePackage#getMiseEnEvidence()
 * @model
 * @generated
 */
public interface MiseEnEvidence extends EObject {
	/**
	 * Returns the value of the '<em><b>Requete</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Requete</em>' reference.
	 * @see #setRequete(Requete)
	 * @see fr.n7.evaluation.vue.VuePackage#getMiseEnEvidence_Requete()
	 * @model required="true"
	 * @generated
	 */
	Requete getRequete();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.MiseEnEvidence#getRequete <em>Requete</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Requete</em>' reference.
	 * @see #getRequete()
	 * @generated
	 */
	void setRequete(Requete value);

	/**
	 * Returns the value of the '<em><b>Couleur</b></em>' attribute.
	 * The literals are from the enumeration {@link fr.n7.evaluation.vue.Couleur}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Couleur</em>' attribute.
	 * @see fr.n7.evaluation.vue.Couleur
	 * @see #setCouleur(Couleur)
	 * @see fr.n7.evaluation.vue.VuePackage#getMiseEnEvidence_Couleur()
	 * @model required="true"
	 * @generated
	 */
	Couleur getCouleur();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.MiseEnEvidence#getCouleur <em>Couleur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Couleur</em>' attribute.
	 * @see fr.n7.evaluation.vue.Couleur
	 * @see #getCouleur()
	 * @generated
	 */
	void setCouleur(Couleur value);

} // MiseEnEvidence
