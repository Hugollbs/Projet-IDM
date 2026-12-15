/**
 */
package fr.n7.evalutaion.grille;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Echelle Enumeree</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evalutaion.grille.EchelleEnumeree#getNiveaux <em>Niveaux</em>}</li>
 * </ul>
 *
 * @see fr.n7.evalutaion.grille.GrillePackage#getEchelleEnumeree()
 * @model
 * @generated
 */
public interface EchelleEnumeree extends Echelle {
	/**
	 * Returns the value of the '<em><b>Niveaux</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evalutaion.grille.Niveau}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Niveaux</em>' containment reference list.
	 * @see fr.n7.evalutaion.grille.GrillePackage#getEchelleEnumeree_Niveaux()
	 * @model containment="true" lower="2"
	 * @generated
	 */
	EList<Niveau> getNiveaux();

} // EchelleEnumeree
