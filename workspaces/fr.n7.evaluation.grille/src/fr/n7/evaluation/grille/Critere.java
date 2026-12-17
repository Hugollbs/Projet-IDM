/**
 */
package fr.n7.evaluation.grille;

import fr.n7.evaluation.matiere.Elements;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Critere</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.grille.Critere#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evaluation.grille.Critere#getCoefficient <em>Coefficient</em>}</li>
 *   <li>{@link fr.n7.evaluation.grille.Critere#isAutomatique <em>Automatique</em>}</li>
 *   <li>{@link fr.n7.evaluation.grille.Critere#getEchelle <em>Echelle</em>}</li>
 *   <li>{@link fr.n7.evaluation.grille.Critere#getEvaluationAutomatique <em>Evaluation Automatique</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.grille.GrillePackage#getCritere()
 * @model
 * @generated
 */
public interface Critere extends Elements {
	/**
	 * Returns the value of the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Nom</em>' attribute.
	 * @see #setNom(String)
	 * @see fr.n7.evaluation.grille.GrillePackage#getCritere_Nom()
	 * @model
	 * @generated
	 */
	String getNom();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.grille.Critere#getNom <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Nom</em>' attribute.
	 * @see #getNom()
	 * @generated
	 */
	void setNom(String value);

	/**
	 * Returns the value of the '<em><b>Coefficient</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Coefficient</em>' attribute.
	 * @see #setCoefficient(double)
	 * @see fr.n7.evaluation.grille.GrillePackage#getCritere_Coefficient()
	 * @model
	 * @generated
	 */
	double getCoefficient();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.grille.Critere#getCoefficient <em>Coefficient</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Coefficient</em>' attribute.
	 * @see #getCoefficient()
	 * @generated
	 */
	void setCoefficient(double value);

	/**
	 * Returns the value of the '<em><b>Automatique</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Automatique</em>' attribute.
	 * @see #setAutomatique(boolean)
	 * @see fr.n7.evaluation.grille.GrillePackage#getCritere_Automatique()
	 * @model
	 * @generated
	 */
	boolean isAutomatique();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.grille.Critere#isAutomatique <em>Automatique</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Automatique</em>' attribute.
	 * @see #isAutomatique()
	 * @generated
	 */
	void setAutomatique(boolean value);

	/**
	 * Returns the value of the '<em><b>Echelle</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Echelle</em>' reference.
	 * @see #setEchelle(Echelle)
	 * @see fr.n7.evaluation.grille.GrillePackage#getCritere_Echelle()
	 * @model required="true"
	 * @generated
	 */
	Echelle getEchelle();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.grille.Critere#getEchelle <em>Echelle</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Echelle</em>' reference.
	 * @see #getEchelle()
	 * @generated
	 */
	void setEchelle(Echelle value);

	/**
	 * Returns the value of the '<em><b>Evaluation Automatique</b></em>' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Evaluation Automatique</em>' containment reference.
	 * @see #setEvaluationAutomatique(EvaluationAutomatique)
	 * @see fr.n7.evaluation.grille.GrillePackage#getCritere_EvaluationAutomatique()
	 * @model containment="true"
	 * @generated
	 */
	EvaluationAutomatique getEvaluationAutomatique();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.grille.Critere#getEvaluationAutomatique <em>Evaluation Automatique</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Evaluation Automatique</em>' containment reference.
	 * @see #getEvaluationAutomatique()
	 * @generated
	 */
	void setEvaluationAutomatique(EvaluationAutomatique value);

} // Critere
