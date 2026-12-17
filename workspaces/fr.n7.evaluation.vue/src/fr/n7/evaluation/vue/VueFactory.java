/**
 */
package fr.n7.evaluation.vue;

import org.eclipse.emf.ecore.EFactory;

/**
 * <!-- begin-user-doc -->
 * The <b>Factory</b> for the model.
 * It provides a create method for each non-abstract class of the model.
 * <!-- end-user-doc -->
 * @see fr.n7.evaluation.vue.VuePackage
 * @generated
 */
public interface VueFactory extends EFactory {
	/**
	 * The singleton instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	VueFactory eINSTANCE = fr.n7.evaluation.vue.impl.VueFactoryImpl.init();

	/**
	 * Returns a new object of class '<em>Vue</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Vue</em>'.
	 * @generated
	 */
	Vue createVue();

	/**
	 * Returns a new object of class '<em>Requete Seuil</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Requete Seuil</em>'.
	 * @generated
	 */
	RequeteSeuil createRequeteSeuil();

	/**
	 * Returns a new object of class '<em>Requete Ecart Moyenne</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Requete Ecart Moyenne</em>'.
	 * @generated
	 */
	RequeteEcartMoyenne createRequeteEcartMoyenne();

	/**
	 * Returns a new object of class '<em>Requete Groupe</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Requete Groupe</em>'.
	 * @generated
	 */
	RequeteGroupe createRequeteGroupe();

	/**
	 * Returns a new object of class '<em>Requete Absence</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Requete Absence</em>'.
	 * @generated
	 */
	RequeteAbsence createRequeteAbsence();

	/**
	 * Returns a new object of class '<em>Requete Composee</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Requete Composee</em>'.
	 * @generated
	 */
	RequeteComposee createRequeteComposee();

	/**
	 * Returns a new object of class '<em>Mise En Evidence</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Mise En Evidence</em>'.
	 * @generated
	 */
	MiseEnEvidence createMiseEnEvidence();

	/**
	 * Returns a new object of class '<em>Histogramme</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Histogramme</em>'.
	 * @generated
	 */
	Histogramme createHistogramme();

	/**
	 * Returns a new object of class '<em>Secteurs</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Secteurs</em>'.
	 * @generated
	 */
	Secteurs createSecteurs();

	/**
	 * Returns a new object of class '<em>Format Export</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Format Export</em>'.
	 * @generated
	 */
	FormatExport createFormatExport();

	/**
	 * Returns a new object of class '<em>Colonne Export</em>'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return a new object of class '<em>Colonne Export</em>'.
	 * @generated
	 */
	ColonneExport createColonneExport();

	/**
	 * Returns the package supported by this factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the package supported by this factory.
	 * @generated
	 */
	VuePackage getVuePackage();

} //VueFactory
