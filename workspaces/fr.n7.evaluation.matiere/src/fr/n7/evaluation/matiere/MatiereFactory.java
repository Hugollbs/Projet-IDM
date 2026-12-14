/**
 */
package fr.n7.evaluation.matiere;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see fr.n7.evaluation.matiere.MatierePackage
 * @generated
 */
public interface MatiereFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	MatiereFactory eINSTANCE = fr.n7.evaluation.matiere.impl.MatiereFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Meta Donnee</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Meta Donnee</em>'.
	 * @generated
	 */
	MetaDonnee createMetaDonnee();

	/**
	 * Returns a new object of class '<em>Matiere</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Matiere</em>'.
	 * @generated
	 */
	Matiere createMatiere();

	/**
	 * Returns a new object of class '<em>Etudiant</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Etudiant</em>'.
	 * @generated
	 */
	Etudiant createEtudiant();

	/**
	 * Returns a new object of class '<em>Intervenant</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Intervenant</em>'.
	 * @generated
	 */
	Intervenant createIntervenant();

	/**
	 * Returns a new object of class '<em>Groupe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Groupe</em>'.
	 * @generated
	 */
	Groupe createGroupe();

	/**
	 * Returns a new object of class '<em>Epreuve</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Epreuve</em>'.
	 * @generated
	 */
	Epreuve createEpreuve();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	MatierePackage getMatierePackage();

} //MatiereFactory
