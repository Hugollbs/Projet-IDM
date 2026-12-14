/**
 */
package fr.n7.evaluation.matiere;


/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Etudiant</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.matiere.Etudiant#getPrenom <em>Prenom</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.matiere.MatierePackage#getEtudiant()
 * @model
 * @generated
 */
public interface Etudiant extends Personne {
	/**
	 * Returns the value of the '<em><b>Prenom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Prenom</em>' attribute.
	 * @see #setPrenom(String)
	 * @see fr.n7.evaluation.matiere.MatierePackage#getEtudiant_Prenom()
	 * @model required="true"
	 * @generated
	 */
	String getPrenom();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.matiere.Etudiant#getPrenom <em>Prenom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Prenom</em>' attribute.
	 * @see #getPrenom()
	 * @generated
	 */
	void setPrenom(String value);

} // Etudiant
