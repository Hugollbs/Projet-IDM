/**
 */
package fr.n7.evalutaion.grille;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Niveau</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evalutaion.grille.Niveau#getLabel <em>Label</em>}</li>
 *   <li>{@link fr.n7.evalutaion.grille.Niveau#getValeur <em>Valeur</em>}</li>
 * </ul>
 *
 * @see fr.n7.evalutaion.grille.GrillePackage#getNiveau()
 * @model
 * @generated
 */
public interface Niveau extends EObject {
	/**
	 * Returns the value of the '<em><b>Label</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Label</em>' attribute.
	 * @see #setLabel(String)
	 * @see fr.n7.evalutaion.grille.GrillePackage#getNiveau_Label()
	 * @model
	 * @generated
	 */
	String getLabel();

	/**
	 * Sets the value of the '{@link fr.n7.evalutaion.grille.Niveau#getLabel <em>Label</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Label</em>' attribute.
	 * @see #getLabel()
	 * @generated
	 */
	void setLabel(String value);

	/**
	 * Returns the value of the '<em><b>Valeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Valeur</em>' attribute.
	 * @see #setValeur(double)
	 * @see fr.n7.evalutaion.grille.GrillePackage#getNiveau_Valeur()
	 * @model
	 * @generated
	 */
	double getValeur();

	/**
	 * Sets the value of the '{@link fr.n7.evalutaion.grille.Niveau#getValeur <em>Valeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Valeur</em>' attribute.
	 * @see #getValeur()
	 * @generated
	 */
	void setValeur(double value);

} // Niveau
