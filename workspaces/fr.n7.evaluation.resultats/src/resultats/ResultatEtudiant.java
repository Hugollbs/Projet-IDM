/**
 */
package resultats;

import matiere.Etudiant;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Resultat Etudiant</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link resultats.ResultatEtudiant#getEtudiant <em>Etudiant</em>}</li>
 *   <li>{@link resultats.ResultatEtudiant#getAbsence <em>Absence</em>}</li>
 *   <li>{@link resultats.ResultatEtudiant#getCommentaire <em>Commentaire</em>}</li>
 *   <li>{@link resultats.ResultatEtudiant#getNotes <em>Notes</em>}</li>
 * </ul>
 *
 * @see resultats.ResultatsPackage#getResultatEtudiant()
 * @model
 * @generated
 */
public interface ResultatEtudiant extends EObject {
	/**
	 * Returns the value of the '<em><b>Etudiant</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Etudiant</em>' reference.
	 * @see #setEtudiant(Etudiant)
	 * @see resultats.ResultatsPackage#getResultatEtudiant_Etudiant()
	 * @model required="true"
	 * @generated
	 */
	Etudiant getEtudiant();

	/**
	 * Sets the value of the '{@link resultats.ResultatEtudiant#getEtudiant <em>Etudiant</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Etudiant</em>' reference.
	 * @see #getEtudiant()
	 * @generated
	 */
	void setEtudiant(Etudiant value);

	/**
	 * Returns the value of the '<em><b>Absence</b></em>' attribute.
	 * The literals are from the enumeration {@link resultats.Absence}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Absence</em>' attribute.
	 * @see resultats.Absence
	 * @see #setAbsence(Absence)
	 * @see resultats.ResultatsPackage#getResultatEtudiant_Absence()
	 * @model required="true"
	 * @generated
	 */
	Absence getAbsence();

	/**
	 * Sets the value of the '{@link resultats.ResultatEtudiant#getAbsence <em>Absence</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Absence</em>' attribute.
	 * @see resultats.Absence
	 * @see #getAbsence()
	 * @generated
	 */
	void setAbsence(Absence value);

	/**
	 * Returns the value of the '<em><b>Commentaire</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Commentaire</em>' attribute.
	 * @see #setCommentaire(String)
	 * @see resultats.ResultatsPackage#getResultatEtudiant_Commentaire()
	 * @model
	 * @generated
	 */
	String getCommentaire();

	/**
	 * Sets the value of the '{@link resultats.ResultatEtudiant#getCommentaire <em>Commentaire</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Commentaire</em>' attribute.
	 * @see #getCommentaire()
	 * @generated
	 */
	void setCommentaire(String value);

	/**
	 * Returns the value of the '<em><b>Notes</b></em>' containment reference list.
	 * The list contents are of type {@link resultats.Note}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Notes</em>' containment reference list.
	 * @see resultats.ResultatsPackage#getResultatEtudiant_Notes()
	 * @model containment="true"
	 * @generated
	 */
	EList<Note> getNotes();

} // ResultatEtudiant
