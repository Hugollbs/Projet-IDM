/**
 */
package fr.n7.evaluation.matiere;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Matiere</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.matiere.Matiere#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.Matiere#getEtudiants <em>Etudiants</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.Matiere#getIntervenants <em>Intervenants</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.Matiere#getGroupes <em>Groupes</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.Matiere#getEpreuves <em>Epreuves</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.matiere.MatierePackage#getMatiere()
 * @model
 * @generated
 */
public interface Matiere extends Elements {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see fr.n7.evaluation.matiere.MatierePackage#getMatiere_Nom()
	 * @model required="true"
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.matiere.Matiere#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Etudiants</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evaluation.matiere.Etudiant}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Etudiants</em>' containment reference list.
	 * @see fr.n7.evaluation.matiere.MatierePackage#getMatiere_Etudiants()
	 * @model containment="true"
	 * @generated
	 */
	EList<Etudiant> getEtudiants();

	/**
	 * Returns the value of the '<em><b>Intervenants</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evaluation.matiere.Intervenant}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Intervenants</em>' containment reference list.
	 * @see fr.n7.evaluation.matiere.MatierePackage#getMatiere_Intervenants()
	 * @model containment="true"
	 * @generated
	 */
	EList<Intervenant> getIntervenants();

	/**
	 * Returns the value of the '<em><b>Groupes</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evaluation.matiere.Groupe}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Groupes</em>' containment reference list.
	 * @see fr.n7.evaluation.matiere.MatierePackage#getMatiere_Groupes()
	 * @model containment="true"
	 * @generated
	 */
	EList<Groupe> getGroupes();

	/**
	 * Returns the value of the '<em><b>Epreuves</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evaluation.matiere.Epreuve}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Epreuves</em>' containment reference list.
	 * @see fr.n7.evaluation.matiere.MatierePackage#getMatiere_Epreuves()
	 * @model containment="true"
	 * @generated
	 */
	EList<Epreuve> getEpreuves();

} // Matiere
