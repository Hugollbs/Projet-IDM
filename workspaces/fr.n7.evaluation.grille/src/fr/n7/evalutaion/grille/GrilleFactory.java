/**
 */
package fr.n7.evalutaion.grille;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see fr.n7.evalutaion.grille.GrillePackage
 * @generated
 */
public interface GrilleFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	GrilleFactory eINSTANCE = fr.n7.evalutaion.grille.impl.GrilleFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Rubrique</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Rubrique</em>'.
	 * @generated
	 */
	Rubrique createRubrique();

	/**
	 * Returns a new object of class '<em>Grille</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Grille</em>'.
	 * @generated
	 */
	Grille createGrille();

	/**
	 * Returns a new object of class '<em>Critere</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Critere</em>'.
	 * @generated
	 */
	Critere createCritere();

	/**
	 * Returns a new object of class '<em>Echelle Booleenne</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Echelle Booleenne</em>'.
	 * @generated
	 */
	EchelleBooleenne createEchelleBooleenne();

	/**
	 * Returns a new object of class '<em>Echelle Enumeree</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Echelle Enumeree</em>'.
	 * @generated
	 */
	EchelleEnumeree createEchelleEnumeree();

	/**
	 * Returns a new object of class '<em>Echelle Intervalle</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Echelle Intervalle</em>'.
	 * @generated
	 */
	EchelleIntervalle createEchelleIntervalle();

	/**
	 * Returns a new object of class '<em>Niveau</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Niveau</em>'.
	 * @generated
	 */
	Niveau createNiveau();

	/**
	 * Returns a new object of class '<em>Evaluation Automatique</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Evaluation Automatique</em>'.
	 * @generated
	 */
	EvaluationAutomatique createEvaluationAutomatique();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	GrillePackage getGrillePackage();

} //GrilleFactory
