/**
 */
package fr.n7.evaluation.vue.impl;

import fr.n7.evaluation.vue.Secteurs;
import fr.n7.evaluation.vue.VuePackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Secteurs</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.impl.SecteursImpl#getSeuilReussite <em>Seuil Reussite</em>}</li>
 * </ul>
 *
 * @generated
 */
public class SecteursImpl extends GraphiqueImpl implements Secteurs {
	/**
	 * The default value of the '{@link #getSeuilReussite() <em>Seuil Reussite</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSeuilReussite()
	 * @generated
	 * @ordered
	 */
	protected static final double SEUIL_REUSSITE_EDEFAULT = 10.0;

	/**
	 * The cached value of the '{@link #getSeuilReussite() <em>Seuil Reussite</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSeuilReussite()
	 * @generated
	 * @ordered
	 */
	protected double seuilReussite = SEUIL_REUSSITE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected SecteursImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return VuePackage.Literals.SECTEURS;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getSeuilReussite() {
		return seuilReussite;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSeuilReussite(double newSeuilReussite) {
		double oldSeuilReussite = seuilReussite;
		seuilReussite = newSeuilReussite;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.SECTEURS__SEUIL_REUSSITE, oldSeuilReussite, seuilReussite));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case VuePackage.SECTEURS__SEUIL_REUSSITE:
				return getSeuilReussite();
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
			case VuePackage.SECTEURS__SEUIL_REUSSITE:
				setSeuilReussite((Double)newValue);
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
			case VuePackage.SECTEURS__SEUIL_REUSSITE:
				setSeuilReussite(SEUIL_REUSSITE_EDEFAULT);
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
			case VuePackage.SECTEURS__SEUIL_REUSSITE:
				return seuilReussite != SEUIL_REUSSITE_EDEFAULT;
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
		result.append(" (seuilReussite: ");
		result.append(seuilReussite);
		result.append(')');
		return result.toString();
	}

} //SecteursImpl
