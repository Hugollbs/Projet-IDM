/**
 */
package fr.n7.evaluation.vue;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Graphique</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.Graphique#getTitre <em>Titre</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.Graphique#getSource <em>Source</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.Graphique#getFichierSortie <em>Fichier Sortie</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.Graphique#getFiltre <em>Filtre</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.vue.VuePackage#getGraphique()
 * @model abstract="true"
 * @generated
 */
public interface Graphique extends EObject {
	/**
	 * Returns the value of the '<em><b>Titre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Titre</em>' attribute.
	 * @see #setTitre(String)
	 * @see fr.n7.evaluation.vue.VuePackage#getGraphique_Titre()
	 * @model required="true"
	 * @generated
	 */
	String getTitre();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.Graphique#getTitre <em>Titre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Titre</em>' attribute.
	 * @see #getTitre()
	 * @generated
	 */
	void setTitre(String value);

	/**
	 * Returns the value of the '<em><b>Source</b></em>' attribute.
	 * The literals are from the enumeration {@link fr.n7.evaluation.vue.SourceNote}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Source</em>' attribute.
	 * @see fr.n7.evaluation.vue.SourceNote
	 * @see #setSource(SourceNote)
	 * @see fr.n7.evaluation.vue.VuePackage#getGraphique_Source()
	 * @model required="true"
	 * @generated
	 */
	SourceNote getSource();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.Graphique#getSource <em>Source</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Source</em>' attribute.
	 * @see fr.n7.evaluation.vue.SourceNote
	 * @see #getSource()
	 * @generated
	 */
	void setSource(SourceNote value);

	/**
	 * Returns the value of the '<em><b>Fichier Sortie</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Fichier Sortie</em>' attribute.
	 * @see #setFichierSortie(String)
	 * @see fr.n7.evaluation.vue.VuePackage#getGraphique_FichierSortie()
	 * @model required="true"
	 * @generated
	 */
	String getFichierSortie();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.Graphique#getFichierSortie <em>Fichier Sortie</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Fichier Sortie</em>' attribute.
	 * @see #getFichierSortie()
	 * @generated
	 */
	void setFichierSortie(String value);

	/**
	 * Returns the value of the '<em><b>Filtre</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Filtre</em>' reference.
	 * @see #setFiltre(Requete)
	 * @see fr.n7.evaluation.vue.VuePackage#getGraphique_Filtre()
	 * @model
	 * @generated
	 */
	Requete getFiltre();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.Graphique#getFiltre <em>Filtre</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Filtre</em>' reference.
	 * @see #getFiltre()
	 * @generated
	 */
	void setFiltre(Requete value);

} // Graphique
