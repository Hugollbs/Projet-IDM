/**
 */
package fr.n7.evaluation.vue;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Format Export</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.FormatExport#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.FormatExport#getFichierSortie <em>Fichier Sortie</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.FormatExport#getSeparateur <em>Separateur</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.FormatExport#isEnTete <em>En Tete</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.FormatExport#getSource <em>Source</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.FormatExport#getFiltre <em>Filtre</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.FormatExport#getColonnes <em>Colonnes</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.vue.VuePackage#getFormatExport()
 * @model
 * @generated
 */
public interface FormatExport extends EObject {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see fr.n7.evaluation.vue.VuePackage#getFormatExport_Nom()
	 * @model required="true"
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.FormatExport#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Fichier Sortie</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Fichier Sortie</em>' attribute.
	 * @see #setFichierSortie(String)
	 * @see fr.n7.evaluation.vue.VuePackage#getFormatExport_FichierSortie()
	 * @model required="true"
	 * @generated
	 */
	String getFichierSortie();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.FormatExport#getFichierSortie <em>Fichier Sortie</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Fichier Sortie</em>' attribute.
	 * @see #getFichierSortie()
	 * @generated
	 */
	void setFichierSortie(String value);

	/**
	 * Returns the value of the '<em><b>Separateur</b></em>' attribute.
	 * The default value is <code>","</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Separateur</em>' attribute.
	 * @see #setSeparateur(String)
	 * @see fr.n7.evaluation.vue.VuePackage#getFormatExport_Separateur()
	 * @model default="," required="true"
	 * @generated
	 */
	String getSeparateur();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.FormatExport#getSeparateur <em>Separateur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Separateur</em>' attribute.
	 * @see #getSeparateur()
	 * @generated
	 */
	void setSeparateur(String value);

	/**
	 * Returns the value of the '<em><b>En Tete</b></em>' attribute.
	 * The default value is <code>"true"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>En Tete</em>' attribute.
	 * @see #setEnTete(boolean)
	 * @see fr.n7.evaluation.vue.VuePackage#getFormatExport_EnTete()
	 * @model default="true" required="true"
	 * @generated
	 */
	boolean isEnTete();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.FormatExport#isEnTete <em>En Tete</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>En Tete</em>' attribute.
	 * @see #isEnTete()
	 * @generated
	 */
	void setEnTete(boolean value);

	/**
	 * Returns the value of the '<em><b>Source</b></em>' attribute.
	 * The literals are from the enumeration {@link fr.n7.evaluation.vue.SourceNote}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Source</em>' attribute.
	 * @see fr.n7.evaluation.vue.SourceNote
	 * @see #setSource(SourceNote)
	 * @see fr.n7.evaluation.vue.VuePackage#getFormatExport_Source()
	 * @model required="true"
	 * @generated
	 */
	SourceNote getSource();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.FormatExport#getSource <em>Source</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Source</em>' attribute.
	 * @see fr.n7.evaluation.vue.SourceNote
	 * @see #getSource()
	 * @generated
	 */
	void setSource(SourceNote value);

	/**
	 * Returns the value of the '<em><b>Filtre</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Filtre</em>' reference.
	 * @see #setFiltre(Requete)
	 * @see fr.n7.evaluation.vue.VuePackage#getFormatExport_Filtre()
	 * @model
	 * @generated
	 */
	Requete getFiltre();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.vue.FormatExport#getFiltre <em>Filtre</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Filtre</em>' reference.
	 * @see #getFiltre()
	 * @generated
	 */
	void setFiltre(Requete value);

	/**
	 * Returns the value of the '<em><b>Colonnes</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evaluation.vue.ColonneExport}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Colonnes</em>' containment reference list.
	 * @see fr.n7.evaluation.vue.VuePackage#getFormatExport_Colonnes()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<ColonneExport> getColonnes();

} // FormatExport
