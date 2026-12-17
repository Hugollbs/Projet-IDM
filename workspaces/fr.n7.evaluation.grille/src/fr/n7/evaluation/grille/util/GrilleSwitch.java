/**
 */
package fr.n7.evaluation.grille.util;

import fr.n7.evaluation.matiere.Elements;

import fr.n7.evaluation.grille.*;

import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.util.Switch;

/**
 * <!-- begin-user-doc -->
 * The <b>Switch</b> for the model's inheritance hierarchy.
 * It supports the call {@link #doSwitch(EObject) doSwitch(object)}
 * to invoke the <code>caseXXX</code> method for each class of the model,
 * starting with the actual class of the object
 * and proceeding up the inheritance hierarchy
 * until a non-null result is returned,
 * which is the result of the switch.
 * <!-- end-user-doc -->
 * @see fr.n7.evaluation.grille.GrillePackage
 * @generated
 */
public class GrilleSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static GrillePackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public GrilleSwitch() {
		if (modelPackage == null) {
			modelPackage = GrillePackage.eINSTANCE;
		}
	}

	/**
	 * Checks whether this is a switch for the given package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param ePackage the package in question.
	 * @return whether this is a switch for the given package.
	 * @generated
	 */
	@Override
	protected boolean isSwitchFor(EPackage ePackage) {
		return ePackage == modelPackage;
	}

	/**
	 * Calls <code>caseXXX</code> for each class of the model until one returns a non null result; it yields that result.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the first non-null result returned by a <code>caseXXX</code> call.
	 * @generated
	 */
	@Override
	protected T doSwitch(int classifierID, EObject theEObject) {
		switch (classifierID) {
			case GrillePackage.RUBRIQUE: {
				Rubrique rubrique = (Rubrique)theEObject;
				T result = caseRubrique(rubrique);
				if (result == null) result = caseElements(rubrique);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case GrillePackage.GRILLE: {
				Grille grille = (Grille)theEObject;
				T result = caseGrille(grille);
				if (result == null) result = caseElements(grille);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case GrillePackage.CRITERE: {
				Critere critere = (Critere)theEObject;
				T result = caseCritere(critere);
				if (result == null) result = caseElements(critere);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case GrillePackage.ECHELLE: {
				Echelle echelle = (Echelle)theEObject;
				T result = caseEchelle(echelle);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case GrillePackage.ECHELLE_BOOLEENNE: {
				EchelleBooleenne echelleBooleenne = (EchelleBooleenne)theEObject;
				T result = caseEchelleBooleenne(echelleBooleenne);
				if (result == null) result = caseEchelle(echelleBooleenne);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case GrillePackage.ECHELLE_ENUMEREE: {
				EchelleEnumeree echelleEnumeree = (EchelleEnumeree)theEObject;
				T result = caseEchelleEnumeree(echelleEnumeree);
				if (result == null) result = caseEchelle(echelleEnumeree);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case GrillePackage.ECHELLE_INTERVALLE: {
				EchelleIntervalle echelleIntervalle = (EchelleIntervalle)theEObject;
				T result = caseEchelleIntervalle(echelleIntervalle);
				if (result == null) result = caseEchelle(echelleIntervalle);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case GrillePackage.NIVEAU: {
				Niveau niveau = (Niveau)theEObject;
				T result = caseNiveau(niveau);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case GrillePackage.EVALUATION_AUTOMATIQUE: {
				EvaluationAutomatique evaluationAutomatique = (EvaluationAutomatique)theEObject;
				T result = caseEvaluationAutomatique(evaluationAutomatique);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Rubrique</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Rubrique</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRubrique(Rubrique object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Grille</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Grille</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseGrille(Grille object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Critere</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Critere</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseCritere(Critere object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Echelle</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Echelle</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEchelle(Echelle object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Echelle Booleenne</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Echelle Booleenne</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEchelleBooleenne(EchelleBooleenne object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Echelle Enumeree</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Echelle Enumeree</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEchelleEnumeree(EchelleEnumeree object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Echelle Intervalle</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Echelle Intervalle</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEchelleIntervalle(EchelleIntervalle object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Niveau</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Niveau</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseNiveau(Niveau object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Evaluation Automatique</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Evaluation Automatique</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseEvaluationAutomatique(EvaluationAutomatique object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Elements</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Elements</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseElements(Elements object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch, but this is the last case anyway.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>EObject</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject)
	 * @generated
	 */
	@Override
	public T defaultCase(EObject object) {
		return null;
	}

} //GrilleSwitch
