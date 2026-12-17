/**
 */
package fr.n7.evaluation.resultats;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Statistiques</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.resultats.Statistiques#getCondition <em>Condition</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.Statistiques#getMinimum <em>Minimum</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.Statistiques#getMaximum <em>Maximum</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.Statistiques#getMoyenne <em>Moyenne</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.Statistiques#getMediane <em>Mediane</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.Statistiques#getEcartType <em>Ecart Type</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.Statistiques#getQuartile1 <em>Quartile1</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.Statistiques#getQuartile3 <em>Quartile3</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.resultats.ResultatsPackage#getStatistiques()
 * @model
 * @generated
 */
public interface Statistiques extends EObject {
	/**
	 * Returns the value of the '<em><b>Condition</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Condition</em>' attribute.
	 * @see #setCondition(String)
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getStatistiques_Condition()
	 * @model
	 * @generated
	 */
	String getCondition();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.resultats.Statistiques#getCondition <em>Condition</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Condition</em>' attribute.
	 * @see #getCondition()
	 * @generated
	 */
	void setCondition(String value);

	/**
	 * Returns the value of the '<em><b>Minimum</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Minimum</em>' attribute.
	 * @see #setMinimum(double)
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getStatistiques_Minimum()
	 * @model
	 * @generated
	 */
	double getMinimum();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.resultats.Statistiques#getMinimum <em>Minimum</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Minimum</em>' attribute.
	 * @see #getMinimum()
	 * @generated
	 */
	void setMinimum(double value);

	/**
	 * Returns the value of the '<em><b>Maximum</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Maximum</em>' attribute.
	 * @see #setMaximum(double)
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getStatistiques_Maximum()
	 * @model
	 * @generated
	 */
	double getMaximum();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.resultats.Statistiques#getMaximum <em>Maximum</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Maximum</em>' attribute.
	 * @see #getMaximum()
	 * @generated
	 */
	void setMaximum(double value);

	/**
	 * Returns the value of the '<em><b>Moyenne</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Moyenne</em>' attribute.
	 * @see #setMoyenne(double)
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getStatistiques_Moyenne()
	 * @model
	 * @generated
	 */
	double getMoyenne();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.resultats.Statistiques#getMoyenne <em>Moyenne</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Moyenne</em>' attribute.
	 * @see #getMoyenne()
	 * @generated
	 */
	void setMoyenne(double value);

	/**
	 * Returns the value of the '<em><b>Mediane</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Mediane</em>' attribute.
	 * @see #setMediane(double)
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getStatistiques_Mediane()
	 * @model
	 * @generated
	 */
	double getMediane();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.resultats.Statistiques#getMediane <em>Mediane</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Mediane</em>' attribute.
	 * @see #getMediane()
	 * @generated
	 */
	void setMediane(double value);

	/**
	 * Returns the value of the '<em><b>Ecart Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Ecart Type</em>' attribute.
	 * @see #setEcartType(double)
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getStatistiques_EcartType()
	 * @model
	 * @generated
	 */
	double getEcartType();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.resultats.Statistiques#getEcartType <em>Ecart Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Ecart Type</em>' attribute.
	 * @see #getEcartType()
	 * @generated
	 */
	void setEcartType(double value);

	/**
	 * Returns the value of the '<em><b>Quartile1</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Quartile1</em>' attribute.
	 * @see #setQuartile1(double)
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getStatistiques_Quartile1()
	 * @model
	 * @generated
	 */
	double getQuartile1();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.resultats.Statistiques#getQuartile1 <em>Quartile1</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Quartile1</em>' attribute.
	 * @see #getQuartile1()
	 * @generated
	 */
	void setQuartile1(double value);

	/**
	 * Returns the value of the '<em><b>Quartile3</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Quartile3</em>' attribute.
	 * @see #setQuartile3(double)
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getStatistiques_Quartile3()
	 * @model
	 * @generated
	 */
	double getQuartile3();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.resultats.Statistiques#getQuartile3 <em>Quartile3</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Quartile3</em>' attribute.
	 * @see #getQuartile3()
	 * @generated
	 */
	void setQuartile3(double value);

} // Statistiques
