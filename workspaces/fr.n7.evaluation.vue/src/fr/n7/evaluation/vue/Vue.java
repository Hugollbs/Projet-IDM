/**
 */
package fr.n7.evaluation.vue;

import fr.n7.evaluation.matiere.Elements;

import fr.n7.evaluation.resultats.Releve;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Vue</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.Vue#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.Vue#getReleve <em>Releve</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.Vue#getRequetes <em>Requetes</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.Vue#getMiseEnEvidence <em>Mise En Evidence</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.Vue#getGraphiques <em>Graphiques</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.Vue#getFormatsExport <em>Formats Export</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.vue.VuePackage#getVue()
 * @model
 * @generated
 */
public interface Vue extends Elements {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see fr.n7.evaluation.vue.VuePackage#getVue_Nom()
	 * @model required="true"
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.Vue#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Releve</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Releve</em>' reference.
	 * @see #setReleve(Releve)
	 * @see fr.n7.evaluation.vue.VuePackage#getVue_Releve()
	 * @model required="true"
	 * @generated
	 */
	Releve getReleve();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.Vue#getReleve <em>Releve</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Releve</em>' reference.
	 * @see #getReleve()
	 * @generated
	 */
	void setReleve(Releve value);

	/**
	 * Returns the value of the '<em><b>Requetes</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evaluation.vue.Requete}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Requetes</em>' containment reference list.
	 * @see fr.n7.evaluation.vue.VuePackage#getVue_Requetes()
	 * @model containment="true"
	 * @generated
	 */
	EList<Requete> getRequetes();

	/**
	 * Returns the value of the '<em><b>Mise En Evidence</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evaluation.vue.MiseEnEvidence}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Mise En Evidence</em>' containment reference list.
	 * @see fr.n7.evaluation.vue.VuePackage#getVue_MiseEnEvidence()
	 * @model containment="true"
	 * @generated
	 */
	EList<MiseEnEvidence> getMiseEnEvidence();

	/**
	 * Returns the value of the '<em><b>Graphiques</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evaluation.vue.Graphique}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Graphiques</em>' containment reference list.
	 * @see fr.n7.evaluation.vue.VuePackage#getVue_Graphiques()
	 * @model containment="true"
	 * @generated
	 */
	EList<Graphique> getGraphiques();

	/**
	 * Returns the value of the '<em><b>Formats Export</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evaluation.vue.FormatExport}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Formats Export</em>' containment reference list.
	 * @see fr.n7.evaluation.vue.VuePackage#getVue_FormatsExport()
	 * @model containment="true"
	 * @generated
	 */
	EList<FormatExport> getFormatsExport();

} // Vue
