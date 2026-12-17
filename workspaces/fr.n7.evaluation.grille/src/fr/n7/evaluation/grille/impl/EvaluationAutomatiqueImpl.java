/**
 */
package fr.n7.evaluation.grille.impl;

import fr.n7.evaluation.grille.EvaluationAutomatique;
import fr.n7.evaluation.grille.GrillePackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Evaluation Automatique</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.grille.impl.EvaluationAutomatiqueImpl#getScript <em>Script</em>}</li>
 *   <li>{@link fr.n7.evaluation.grille.impl.EvaluationAutomatiqueImpl#getTraceFichier <em>Trace Fichier</em>}</li>
 *   <li>{@link fr.n7.evaluation.grille.impl.EvaluationAutomatiqueImpl#getRegleExtraction <em>Regle Extraction</em>}</li>
 * </ul>
 *
 * @generated
 */
public class EvaluationAutomatiqueImpl extends MinimalEObjectImpl.Container implements EvaluationAutomatique {
	/**
	 * The default value of the '{@link #getScript() <em>Script</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScript()
	 * @generated
	 * @ordered
	 */
	protected static final String SCRIPT_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getScript() <em>Script</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getScript()
	 * @generated
	 * @ordered
	 */
	protected String script = SCRIPT_EDEFAULT;

	/**
	 * The default value of the '{@link #getTraceFichier() <em>Trace Fichier</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTraceFichier()
	 * @generated
	 * @ordered
	 */
	protected static final String TRACE_FICHIER_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getTraceFichier() <em>Trace Fichier</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTraceFichier()
	 * @generated
	 * @ordered
	 */
	protected String traceFichier = TRACE_FICHIER_EDEFAULT;

	/**
	 * The default value of the '{@link #getRegleExtraction() <em>Regle Extraction</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRegleExtraction()
	 * @generated
	 * @ordered
	 */
	protected static final String REGLE_EXTRACTION_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getRegleExtraction() <em>Regle Extraction</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRegleExtraction()
	 * @generated
	 * @ordered
	 */
	protected String regleExtraction = REGLE_EXTRACTION_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EvaluationAutomatiqueImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return GrillePackage.Literals.EVALUATION_AUTOMATIQUE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getScript() {
		return script;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setScript(String newScript) {
		String oldScript = script;
		script = newScript;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, GrillePackage.EVALUATION_AUTOMATIQUE__SCRIPT, oldScript, script));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getTraceFichier() {
		return traceFichier;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTraceFichier(String newTraceFichier) {
		String oldTraceFichier = traceFichier;
		traceFichier = newTraceFichier;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, GrillePackage.EVALUATION_AUTOMATIQUE__TRACE_FICHIER, oldTraceFichier, traceFichier));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getRegleExtraction() {
		return regleExtraction;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRegleExtraction(String newRegleExtraction) {
		String oldRegleExtraction = regleExtraction;
		regleExtraction = newRegleExtraction;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, GrillePackage.EVALUATION_AUTOMATIQUE__REGLE_EXTRACTION, oldRegleExtraction, regleExtraction));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case GrillePackage.EVALUATION_AUTOMATIQUE__SCRIPT:
				return getScript();
			case GrillePackage.EVALUATION_AUTOMATIQUE__TRACE_FICHIER:
				return getTraceFichier();
			case GrillePackage.EVALUATION_AUTOMATIQUE__REGLE_EXTRACTION:
				return getRegleExtraction();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case GrillePackage.EVALUATION_AUTOMATIQUE__SCRIPT:
				setScript((String)newValue);
				return;
			case GrillePackage.EVALUATION_AUTOMATIQUE__TRACE_FICHIER:
				setTraceFichier((String)newValue);
				return;
			case GrillePackage.EVALUATION_AUTOMATIQUE__REGLE_EXTRACTION:
				setRegleExtraction((String)newValue);
				return;
		}
		super.eSet(featureID, newValue);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void eUnset(int featureID) {
		switch (featureID) {
			case GrillePackage.EVALUATION_AUTOMATIQUE__SCRIPT:
				setScript(SCRIPT_EDEFAULT);
				return;
			case GrillePackage.EVALUATION_AUTOMATIQUE__TRACE_FICHIER:
				setTraceFichier(TRACE_FICHIER_EDEFAULT);
				return;
			case GrillePackage.EVALUATION_AUTOMATIQUE__REGLE_EXTRACTION:
				setRegleExtraction(REGLE_EXTRACTION_EDEFAULT);
				return;
		}
		super.eUnset(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean eIsSet(int featureID) {
		switch (featureID) {
			case GrillePackage.EVALUATION_AUTOMATIQUE__SCRIPT:
				return SCRIPT_EDEFAULT == null ? script != null : !SCRIPT_EDEFAULT.equals(script);
			case GrillePackage.EVALUATION_AUTOMATIQUE__TRACE_FICHIER:
				return TRACE_FICHIER_EDEFAULT == null ? traceFichier != null : !TRACE_FICHIER_EDEFAULT.equals(traceFichier);
			case GrillePackage.EVALUATION_AUTOMATIQUE__REGLE_EXTRACTION:
				return REGLE_EXTRACTION_EDEFAULT == null ? regleExtraction != null : !REGLE_EXTRACTION_EDEFAULT.equals(regleExtraction);
		}
		return super.eIsSet(featureID);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		if (eIsProxy()) return super.toString();

		StringBuilder result = new StringBuilder(super.toString());
		result.append(" (script: ");
		result.append(script);
		result.append(", traceFichier: ");
		result.append(traceFichier);
		result.append(", regleExtraction: ");
		result.append(regleExtraction);
		result.append(')');
		return result.toString();
	}

} //EvaluationAutomatiqueImpl
