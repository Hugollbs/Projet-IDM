/**
 */
package fr.n7.evaluation.grille;

import fr.n7.evaluation.matiere.Elements;
import fr.n7.evaluation.matiere.Epreuve;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Grille</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.grille.Grille#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evaluation.grille.Grille#getNoteMax <em>Note Max</em>}</li>
 *   <li>{@link fr.n7.evaluation.grille.Grille#getEpreuve <em>Epreuve</em>}</li>
 *   <li>{@link fr.n7.evaluation.grille.Grille#getRubriques <em>Rubriques</em>}</li>
 *   <li>{@link fr.n7.evaluation.grille.Grille#getEchelles <em>Echelles</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.grille.GrillePackage#getGrille()
 * @model
 * @generated
 */
public interface Grille extends Elements {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see fr.n7.evaluation.grille.GrillePackage#getGrille_Nom()
	 * @model
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.grille.Grille#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Note Max</b></em>' attribute.
	 * The default value is <code>"20"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Note Max</em>' attribute.
	 * @see #setNoteMax(double)
	 * @see fr.n7.evaluation.grille.GrillePackage#getGrille_NoteMax()
	 * @model default="20"
	 * @generated
	 */
	double getNoteMax();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.grille.Grille#getNoteMax <em>Note Max</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Note Max</em>' attribute.
	 * @see #getNoteMax()
	 * @generated
	 */
	void setNoteMax(double value);

	/**
	 * Returns the value of the '<em><b>Epreuve</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Epreuve</em>' reference.
	 * @see #setEpreuve(Epreuve)
	 * @see fr.n7.evaluation.grille.GrillePackage#getGrille_Epreuve()
	 * @model required="true"
	 * @generated
	 */
	Epreuve getEpreuve();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.grille.Grille#getEpreuve <em>Epreuve</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Epreuve</em>' reference.
	 * @see #getEpreuve()
	 * @generated
	 */
	void setEpreuve(Epreuve value);

	/**
	 * Returns the value of the '<em><b>Rubriques</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evaluation.grille.Rubrique}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Rubriques</em>' containment reference list.
	 * @see fr.n7.evaluation.grille.GrillePackage#getGrille_Rubriques()
	 * @model containment="true" required="true"
	 * @generated
	 */
	EList<Rubrique> getRubriques();

	/**
	 * Returns the value of the '<em><b>Echelles</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evaluation.grille.Echelle}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Echelles</em>' containment reference list.
	 * @see fr.n7.evaluation.grille.GrillePackage#getGrille_Echelles()
	 * @model containment="true"
	 * @generated
	 */
	EList<Echelle> getEchelles();

} // Grille
