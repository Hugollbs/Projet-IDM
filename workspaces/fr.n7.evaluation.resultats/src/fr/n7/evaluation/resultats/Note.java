/**
 */
package fr.n7.evaluation.resultats;

import fr.n7.evaluation.notation.Notation;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * A representation of the model object '<em><b>Note</b></em>'.
 * <!-- end-user-doc -->
 *
 * <p>
 * The following features are supported:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.resultats.Note#getValeur <em>Valeur</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.Note#getOrigine <em>Origine</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.Note#getPrecedente <em>Precedente</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.Note#getNotation <em>Notation</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.Note#getTraitement <em>Traitement</em>}</li>
 * </ul>
 *
 * @see fr.n7.evaluation.resultats.ResultatsPackage#getNote()
 * @model
 * @generated
 */
public interface Note extends EObject {
	/**
	 * Returns the value of the '<em><b>Valeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Valeur</em>' attribute.
	 * @see #setValeur(double)
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getNote_Valeur()
	 * @model required="true"
	 * @generated
	 */
	double getValeur();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.resultats.Note#getValeur <em>Valeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Valeur</em>' attribute.
	 * @see #getValeur()
	 * @generated
	 */
	void setValeur(double value);

	/**
	 * Returns the value of the '<em><b>Origine</b></em>' attribute.
	 * The literals are from the enumeration {@link fr.n7.evaluation.resultats.OrigineNote}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Origine</em>' attribute.
	 * @see fr.n7.evaluation.resultats.OrigineNote
	 * @see #setOrigine(OrigineNote)
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getNote_Origine()
	 * @model required="true"
	 * @generated
	 */
	OrigineNote getOrigine();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.resultats.Note#getOrigine <em>Origine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Origine</em>' attribute.
	 * @see fr.n7.evaluation.resultats.OrigineNote
	 * @see #getOrigine()
	 * @generated
	 */
	void setOrigine(OrigineNote value);

	/**
	 * Returns the value of the '<em><b>Precedente</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Precedente</em>' reference.
	 * @see #setPrecedente(Note)
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getNote_Precedente()
	 * @model
	 * @generated
	 */
	Note getPrecedente();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.resultats.Note#getPrecedente <em>Precedente</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Precedente</em>' reference.
	 * @see #getPrecedente()
	 * @generated
	 */
	void setPrecedente(Note value);

	/**
	 * Returns the value of the '<em><b>Notation</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Notation</em>' reference.
	 * @see #setNotation(Notation)
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getNote_Notation()
	 * @model
	 * @generated
	 */
	Notation getNotation();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.resultats.Note#getNotation <em>Notation</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Notation</em>' reference.
	 * @see #getNotation()
	 * @generated
	 */
	void setNotation(Notation value);

	/**
	 * Returns the value of the '<em><b>Traitement</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the value of the '<em>Traitement</em>' reference.
	 * @see #setTraitement(Traitement)
	 * @see fr.n7.evaluation.resultats.ResultatsPackage#getNote_Traitement()
	 * @model
	 * @generated
	 */
	Traitement getTraitement();

	/**
	 * Sets the value of the '{@link fr.n7.evaluation.resultats.Note#getTraitement <em>Traitement</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the new value of the '<em>Traitement</em>' reference.
	 * @see #getTraitement()
	 * @generated
	 */
	void setTraitement(Traitement value);

} // Note
