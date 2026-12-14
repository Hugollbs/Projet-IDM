/**
 */
package fr.n7.evaluation.matiere;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Groupe</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.matiere.Groupe#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.Groupe#getCategorie <em>Categorie</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.Groupe#getSousGroupes <em>Sous Groupes</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.Groupe#getEtudiants <em>Etudiants</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.Groupe#getIntervenants <em>Intervenants</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.matiere.MatierePackage#getGroupe()
 * @model
 * @generated
 */
public interface Groupe extends Elements {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see fr.n7.evaluation.matiere.MatierePackage#getGroupe_Nom()
	 * @model required="true"
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.matiere.Groupe#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Categorie</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Categorie</em>' attribute.
	 * @see #setCategorie(String)
	 * @see fr.n7.evaluation.matiere.MatierePackage#getGroupe_Categorie()
	 * @model
	 * @generated
	 */
	String getCategorie();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.matiere.Groupe#getCategorie <em>Categorie</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Categorie</em>' attribute.
	 * @see #getCategorie()
	 * @generated
	 */
	void setCategorie(String value);

	/**
	 * Returns the value of the '<em><b>Sous Groupes</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evaluation.matiere.Groupe}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sous Groupes</em>' containment reference list.
	 * @see fr.n7.evaluation.matiere.MatierePackage#getGroupe_SousGroupes()
	 * @model containment="true"
	 * @generated
	 */
	EList<Groupe> getSousGroupes();

	/**
	 * Returns the value of the '<em><b>Etudiants</b></em>' reference list.
	 * The list contents are of type {@link fr.n7.evaluation.matiere.Etudiant}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Etudiants</em>' reference list.
	 * @see fr.n7.evaluation.matiere.MatierePackage#getGroupe_Etudiants()
	 * @model
	 * @generated
	 */
	EList<Etudiant> getEtudiants();

	/**
	 * Returns the value of the '<em><b>Intervenants</b></em>' reference list.
	 * The list contents are of type {@link fr.n7.evaluation.matiere.Intervenant}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Intervenants</em>' reference list.
	 * @see fr.n7.evaluation.matiere.MatierePackage#getGroupe_Intervenants()
	 * @model
	 * @generated
	 */
	EList<Intervenant> getIntervenants();

} // Groupe
