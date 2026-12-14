/**
 */
package fr.n7.evaluation.matiere;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Elements</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.matiere.Elements#getMetaDonnees <em>Meta Donnees</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.matiere.MatierePackage#getElements()
 * @model abstract="true"
 * @generated
 */
public interface Elements extends EObject {
	/**
	 * Returns the value of the '<em><b>Meta Donnees</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evaluation.matiere.MetaDonnee}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Meta Donnees</em>' containment reference list.
	 * @see fr.n7.evaluation.matiere.MatierePackage#getElements_MetaDonnees()
	 * @model containment="true"
	 * @generated
	 */
	EList<MetaDonnee> getMetaDonnees();

} // Elements
