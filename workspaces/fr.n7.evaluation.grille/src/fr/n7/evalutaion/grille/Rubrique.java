/**
 */
package fr.n7.evalutaion.grille;

import fr.n7.evaluation.matiere.Elements;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Rubrique</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evalutaion.grille.Rubrique#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evalutaion.grille.Rubrique#getCoefficient <em>Coefficient</em>}</li>
 *   <li>{@link fr.n7.evalutaion.grille.Rubrique#getSousRubriques <em>Sous Rubriques</em>}</li>
 *   <li>{@link fr.n7.evalutaion.grille.Rubrique#getCriteres <em>Criteres</em>}</li>
 * </ul>
 *
 * @see fr.n7.evalutaion.grille.GrillePackage#getRubrique()
 * @model
 * @generated
 */
public interface Rubrique extends Elements {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see fr.n7.evalutaion.grille.GrillePackage#getRubrique_Nom()
	 * @model
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link fr.n7.evalutaion.grille.Rubrique#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Coefficient</b></em>' attribute.
	 * The default value is <code>"1"</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Coefficient</em>' attribute.
	 * @see #setCoefficient(double)
	 * @see fr.n7.evalutaion.grille.GrillePackage#getRubrique_Coefficient()
	 * @model default="1"
	 * @generated
	 */
	double getCoefficient();

	/**
	 * Sets the value of the '{@link fr.n7.evalutaion.grille.Rubrique#getCoefficient <em>Coefficient</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Coefficient</em>' attribute.
	 * @see #getCoefficient()
	 * @generated
	 */
	void setCoefficient(double value);

	/**
	 * Returns the value of the '<em><b>Sous Rubriques</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evalutaion.grille.Rubrique}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Sous Rubriques</em>' containment reference list.
	 * @see fr.n7.evalutaion.grille.GrillePackage#getRubrique_SousRubriques()
	 * @model containment="true"
	 * @generated
	 */
	EList<Rubrique> getSousRubriques();

	/**
	 * Returns the value of the '<em><b>Criteres</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evalutaion.grille.Critere}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Criteres</em>' containment reference list.
	 * @see fr.n7.evalutaion.grille.GrillePackage#getRubrique_Criteres()
	 * @model containment="true"
	 * @generated
	 */
	EList<Critere> getCriteres();

} // Rubrique
