/**
 */
package fr.n7.evaluation.resultats;

import fr.n7.evaluation.matiere.Elements;
import fr.n7.evaluation.matiere.Epreuve;

import org.eclipse.emf.common.util.EList;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Releve</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.resultats.Releve#getEpreuve <em>Epreuve</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.Releve#getResultats <em>Resultats</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.Releve#getTraitements <em>Traitements</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.Releve#getStatistiques <em>Statistiques</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.resultats.ResultatsPackage#getReleve()
 * @model
 * @generated
 */
public interface Releve extends Elements {
	/**
	 * Returns the value of the '<em><b>Epreuve</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Epreuve</em>' reference.
	 * @see #setEpreuve(Epreuve)
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getReleve_Epreuve()
	 * @model required="true"
	 * @generated
	 */
	Epreuve getEpreuve();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.resultats.Releve#getEpreuve <em>Epreuve</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Epreuve</em>' reference.
	 * @see #getEpreuve()
	 * @generated
	 */
	void setEpreuve(Epreuve value);

	/**
	 * Returns the value of the '<em><b>Resultats</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evaluation.resultats.ResultatEtudiant}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Resultats</em>' containment reference list.
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getReleve_Resultats()
	 * @model containment="true"
	 * @generated
	 */
	EList<ResultatEtudiant> getResultats();

	/**
	 * Returns the value of the '<em><b>Traitements</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evaluation.resultats.Traitement}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Traitements</em>' containment reference list.
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getReleve_Traitements()
	 * @model containment="true"
	 * @generated
	 */
	EList<Traitement> getTraitements();

	/**
	 * Returns the value of the '<em><b>Statistiques</b></em>' containment reference list.
	 * The list contents are of type {@link fr.n7.evaluation.resultats.Statistiques}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Statistiques</em>' containment reference list.
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getReleve_Statistiques()
	 * @model containment="true"
	 * @generated
	 */
	EList<Statistiques> getStatistiques();

} // Releve
