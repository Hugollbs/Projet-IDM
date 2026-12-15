/**
 */
package fr.n7.evalutaion.grille;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Evaluation Automatique</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evalutaion.grille.EvaluationAutomatique#getScript <em>Script</em>}</li>
 *   <li>{@link fr.n7.evalutaion.grille.EvaluationAutomatique#getTraceFichier <em>Trace Fichier</em>}</li>
 *   <li>{@link fr.n7.evalutaion.grille.EvaluationAutomatique#getRegleExtraction <em>Regle Extraction</em>}</li>
 * </ul>
 *
 * @see fr.n7.evalutaion.grille.GrillePackage#getEvaluationAutomatique()
 * @model
 * @generated
 */
public interface EvaluationAutomatique extends EObject {
	/**
	 * Returns the value of the '<em><b>Script</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Script</em>' attribute.
	 * @see #setScript(String)
	 * @see fr.n7.evalutaion.grille.GrillePackage#getEvaluationAutomatique_Script()
	 * @model
	 * @generated
	 */
	String getScript();

	/**
	 * Sets the value of the '{@link fr.n7.evalutaion.grille.EvaluationAutomatique#getScript <em>Script</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Script</em>' attribute.
	 * @see #getScript()
	 * @generated
	 */
	void setScript(String value);

	/**
	 * Returns the value of the '<em><b>Trace Fichier</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Trace Fichier</em>' attribute.
	 * @see #setTraceFichier(String)
	 * @see fr.n7.evalutaion.grille.GrillePackage#getEvaluationAutomatique_TraceFichier()
	 * @model
	 * @generated
	 */
	String getTraceFichier();

	/**
	 * Sets the value of the '{@link fr.n7.evalutaion.grille.EvaluationAutomatique#getTraceFichier <em>Trace Fichier</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Trace Fichier</em>' attribute.
	 * @see #getTraceFichier()
	 * @generated
	 */
	void setTraceFichier(String value);

	/**
	 * Returns the value of the '<em><b>Regle Extraction</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Regle Extraction</em>' attribute.
	 * @see #setRegleExtraction(String)
	 * @see fr.n7.evalutaion.grille.GrillePackage#getEvaluationAutomatique_RegleExtraction()
	 * @model
	 * @generated
	 */
	String getRegleExtraction();

	/**
	 * Sets the value of the '{@link fr.n7.evalutaion.grille.EvaluationAutomatique#getRegleExtraction <em>Regle Extraction</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Regle Extraction</em>' attribute.
	 * @see #getRegleExtraction()
	 * @generated
	 */
	void setRegleExtraction(String value);

} // EvaluationAutomatique
