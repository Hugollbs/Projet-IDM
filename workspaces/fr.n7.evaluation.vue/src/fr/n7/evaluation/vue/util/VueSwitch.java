/**
 */
package fr.n7.evaluation.vue.util;

import fr.n7.evaluation.matiere.Elements;

import fr.n7.evaluation.vue.*;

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
 * @see fr.n7.evaluation.vue.VuePackage
 * @generated
 */
public class VueSwitch<T> extends Switch<T> {
	/**
	 * The cached model package
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static VuePackage modelPackage;

	/**
	 * Creates an instance of the switch.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VueSwitch() {
		if (modelPackage == null) {
			modelPackage = VuePackage.eINSTANCE;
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
			case VuePackage.VUE: {
				Vue vue = (Vue)theEObject;
				T result = caseVue(vue);
				if (result == null) result = caseElements(vue);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case VuePackage.REQUETE: {
				Requete requete = (Requete)theEObject;
				T result = caseRequete(requete);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case VuePackage.REQUETE_SEUIL: {
				RequeteSeuil requeteSeuil = (RequeteSeuil)theEObject;
				T result = caseRequeteSeuil(requeteSeuil);
				if (result == null) result = caseRequete(requeteSeuil);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case VuePackage.REQUETE_ECART_MOYENNE: {
				RequeteEcartMoyenne requeteEcartMoyenne = (RequeteEcartMoyenne)theEObject;
				T result = caseRequeteEcartMoyenne(requeteEcartMoyenne);
				if (result == null) result = caseRequete(requeteEcartMoyenne);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case VuePackage.REQUETE_GROUPE: {
				RequeteGroupe requeteGroupe = (RequeteGroupe)theEObject;
				T result = caseRequeteGroupe(requeteGroupe);
				if (result == null) result = caseRequete(requeteGroupe);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case VuePackage.REQUETE_ABSENCE: {
				RequeteAbsence requeteAbsence = (RequeteAbsence)theEObject;
				T result = caseRequeteAbsence(requeteAbsence);
				if (result == null) result = caseRequete(requeteAbsence);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case VuePackage.REQUETE_COMPOSEE: {
				RequeteComposee requeteComposee = (RequeteComposee)theEObject;
				T result = caseRequeteComposee(requeteComposee);
				if (result == null) result = caseRequete(requeteComposee);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case VuePackage.MISE_EN_EVIDENCE: {
				MiseEnEvidence miseEnEvidence = (MiseEnEvidence)theEObject;
				T result = caseMiseEnEvidence(miseEnEvidence);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case VuePackage.GRAPHIQUE: {
				Graphique graphique = (Graphique)theEObject;
				T result = caseGraphique(graphique);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case VuePackage.HISTOGRAMME: {
				Histogramme histogramme = (Histogramme)theEObject;
				T result = caseHistogramme(histogramme);
				if (result == null) result = caseGraphique(histogramme);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case VuePackage.SECTEURS: {
				Secteurs secteurs = (Secteurs)theEObject;
				T result = caseSecteurs(secteurs);
				if (result == null) result = caseGraphique(secteurs);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case VuePackage.FORMAT_EXPORT: {
				FormatExport formatExport = (FormatExport)theEObject;
				T result = caseFormatExport(formatExport);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			case VuePackage.COLONNE_EXPORT: {
				ColonneExport colonneExport = (ColonneExport)theEObject;
				T result = caseColonneExport(colonneExport);
				if (result == null) result = defaultCase(theEObject);
				return result;
			}
			default: return defaultCase(theEObject);
		}
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Vue</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Vue</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseVue(Vue object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Requete</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Requete</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRequete(Requete object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Requete Seuil</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Requete Seuil</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRequeteSeuil(RequeteSeuil object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Requete Ecart Moyenne</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Requete Ecart Moyenne</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRequeteEcartMoyenne(RequeteEcartMoyenne object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Requete Groupe</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Requete Groupe</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRequeteGroupe(RequeteGroupe object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Requete Absence</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Requete Absence</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRequeteAbsence(RequeteAbsence object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Requete Composee</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Requete Composee</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseRequeteComposee(RequeteComposee object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Mise En Evidence</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Mise En Evidence</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseMiseEnEvidence(MiseEnEvidence object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Graphique</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Graphique</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseGraphique(Graphique object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Histogramme</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Histogramme</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseHistogramme(Histogramme object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Secteurs</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Secteurs</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseSecteurs(Secteurs object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Format Export</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Format Export</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseFormatExport(FormatExport object) {
		return null;
	}

	/**
	 * Returns the result of interpreting the object as an instance of '<em>Colonne Export</em>'.
	 * <!-- begin-user-doc -->
	 * This implementation returns null;
	 * returning a non-null result will terminate the switch.
	 * <!-- end-user-doc -->
	 * @param object the target of the switch.
	 * @return the result of interpreting the object as an instance of '<em>Colonne Export</em>'.
	 * @see #doSwitch(org.eclipse.emf.ecore.EObject) doSwitch(EObject)
	 * @generated
	 */
	public T caseColonneExport(ColonneExport object) {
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

} //VueSwitch
