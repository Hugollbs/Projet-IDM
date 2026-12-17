/**
 */
package fr.n7.evaluation.resultats.impl;

import fr.n7.evaluation.matiere.impl.ElementsImpl;

import fr.n7.evaluation.resultats.ResultatsPackage;
import fr.n7.evaluation.resultats.Traitement;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Traitement</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.resultats.impl.TraitementImpl#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.TraitementImpl#getFormule <em>Formule</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.TraitementImpl#getCondition <em>Condition</em>}</li>
 * </ul>
 *
 * @generated
 */
public class TraitementImpl extends ElementsImpl implements Traitement {
	/**
	 * The default value of the '{@link #getNom() <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNom()
	 * @generated
	 * @ordered
	 */
	protected static final String NOM_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getNom() <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNom()
	 * @generated
	 * @ordered
	 */
	protected String nom = NOM_EDEFAULT;

	/**
	 * The default value of the '{@link #getFormule() <em>Formule</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFormule()
	 * @generated
	 * @ordered
	 */
	protected static final String FORMULE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getFormule() <em>Formule</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFormule()
	 * @generated
	 * @ordered
	 */
	protected String formule = FORMULE_EDEFAULT;

	/**
	 * The default value of the '{@link #getCondition() <em>Condition</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCondition()
	 * @generated
	 * @ordered
	 */
	protected static final String CONDITION_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getCondition() <em>Condition</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCondition()
	 * @generated
	 * @ordered
	 */
	protected String condition = CONDITION_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected TraitementImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ResultatsPackage.Literals.TRAITEMENT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getNom() {
		return nom;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNom(String newNom) {
		String oldNom = nom;
		nom = newNom;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.TRAITEMENT__NOM, oldNom, nom));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getFormule() {
		return formule;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFormule(String newFormule) {
		String oldFormule = formule;
		formule = newFormule;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.TRAITEMENT__FORMULE, oldFormule, formule));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getCondition() {
		return condition;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCondition(String newCondition) {
		String oldCondition = condition;
		condition = newCondition;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.TRAITEMENT__CONDITION, oldCondition, condition));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ResultatsPackage.TRAITEMENT__NOM:
				return getNom();
			case ResultatsPackage.TRAITEMENT__FORMULE:
				return getFormule();
			case ResultatsPackage.TRAITEMENT__CONDITION:
				return getCondition();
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
			case ResultatsPackage.TRAITEMENT__NOM:
				setNom((String)newValue);
				return;
			case ResultatsPackage.TRAITEMENT__FORMULE:
				setFormule((String)newValue);
				return;
			case ResultatsPackage.TRAITEMENT__CONDITION:
				setCondition((String)newValue);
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
			case ResultatsPackage.TRAITEMENT__NOM:
				setNom(NOM_EDEFAULT);
				return;
			case ResultatsPackage.TRAITEMENT__FORMULE:
				setFormule(FORMULE_EDEFAULT);
				return;
			case ResultatsPackage.TRAITEMENT__CONDITION:
				setCondition(CONDITION_EDEFAULT);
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
			case ResultatsPackage.TRAITEMENT__NOM:
				return NOM_EDEFAULT == null ? nom != null : !NOM_EDEFAULT.equals(nom);
			case ResultatsPackage.TRAITEMENT__FORMULE:
				return FORMULE_EDEFAULT == null ? formule != null : !FORMULE_EDEFAULT.equals(formule);
			case ResultatsPackage.TRAITEMENT__CONDITION:
				return CONDITION_EDEFAULT == null ? condition != null : !CONDITION_EDEFAULT.equals(condition);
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
		result.append(" (nom: ");
		result.append(nom);
		result.append(", formule: ");
		result.append(formule);
		result.append(", condition: ");
		result.append(condition);
		result.append(')');
		return result.toString();
	}

} //TraitementImpl
