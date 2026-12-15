/**
 */
package grille;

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
 *   <li>{@link grille.Echelle#getNom <em>Nom</em>}</li>
 *   <li>{@link grille.Echelle#isNaAutorise <em>Na Autorise</em>}</li>
 * </ul>
 *
 * @see grille.GrillePackage#getEchelle()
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
	 * @see grille.GrillePackage#getEchelle_Nom()
	 * @model
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link grille.Echelle#getNom <em>Nom</em>}' attribute.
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
	 * @see grille.GrillePackage#getEchelle_NaAutorise()
	 * @model
	 * @generated
	 */
	boolean isNaAutorise();

	/**
	 * Sets the value of the '{@link grille.Echelle#isNaAutorise <em>Na Autorise</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Na Autorise</em>' attribute.
	 * @see #isNaAutorise()
	 * @generated
	 */
	void setNaAutorise(boolean value);

} // Echelle
