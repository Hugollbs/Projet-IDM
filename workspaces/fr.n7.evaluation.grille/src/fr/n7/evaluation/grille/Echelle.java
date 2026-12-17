/**
 */
package fr.n7.evaluation.grille;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Echelle</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.grille.Echelle#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evaluation.grille.Echelle#isNaAutorise <em>Na Autorise</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.grille.GrillePackage#getEchelle()
 * @model abstract="true"
 * @generated
 */
public interface Echelle extends EObject {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see fr.n7.evaluation.grille.GrillePackage#getEchelle_Nom()
	 * @model
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.grille.Echelle#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Na Autorise</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Na Autorise</em>' attribute.
	 * @see #setNaAutorise(boolean)
	 * @see fr.n7.evaluation.grille.GrillePackage#getEchelle_NaAutorise()
	 * @model
	 * @generated
	 */
	boolean isNaAutorise();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.grille.Echelle#isNaAutorise <em>Na Autorise</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Na Autorise</em>' attribute.
	 * @see #isNaAutorise()
	 * @generated
	 */
	void setNaAutorise(boolean value);

} // Echelle
