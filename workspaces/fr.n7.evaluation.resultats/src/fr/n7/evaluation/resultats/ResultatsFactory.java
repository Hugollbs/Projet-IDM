/**
 */
package fr.n7.evaluation.resultats;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see fr.n7.evaluation.resultats.ResultatsPackage
 * @generated
 */
public interface ResultatsFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	ResultatsFactory eINSTANCE = fr.n7.evaluation.resultats.impl.ResultatsFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Releve</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Releve</em>'.
	 * @generated
	 */
	Releve createReleve();

	/**
	 * Returns a new object of class '<em>Resultat Etudiant</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Resultat Etudiant</em>'.
	 * @generated
	 */
	ResultatEtudiant createResultatEtudiant();

	/**
	 * Returns a new object of class '<em>Note</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Note</em>'.
	 * @generated
	 */
	Note createNote();

	/**
	 * Returns a new object of class '<em>Traitement</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Traitement</em>'.
	 * @generated
	 */
	Traitement createTraitement();

	/**
	 * Returns a new object of class '<em>Statistiques</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Statistiques</em>'.
	 * @generated
	 */
	Statistiques createStatistiques();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	ResultatsPackage getResultatsPackage();

} //ResultatsFactory
