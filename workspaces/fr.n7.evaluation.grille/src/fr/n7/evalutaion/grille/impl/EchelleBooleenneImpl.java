/**
 */
package fr.n7.evalutaion.grille.impl;

import fr.n7.evalutaion.grille.EchelleBooleenne;
import fr.n7.evalutaion.grille.GrillePackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Echelle Booleenne</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evalutaion.grille.impl.EchelleBooleenneImpl#getVrai <em>Vrai</em>}</li>
 *   <li>{@link fr.n7.evalutaion.grille.impl.EchelleBooleenneImpl#getFaux <em>Faux</em>}</li>
 * </ul>
 *
 * @generated
 */
public class EchelleBooleenneImpl extends EchelleImpl implements EchelleBooleenne {
	/**
	 * The default value of the '{@link #getVrai() <em>Vrai</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVrai()
	 * @generated
	 * @ordered
	 */
	protected static final double VRAI_EDEFAULT = 1.0;

	/**
	 * The cached value of the '{@link #getVrai() <em>Vrai</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getVrai()
	 * @generated
	 * @ordered
	 */
	protected double vrai = VRAI_EDEFAULT;

	/**
	 * The default value of the '{@link #getFaux() <em>Faux</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFaux()
	 * @generated
	 * @ordered
	 */
	protected static final double FAUX_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getFaux() <em>Faux</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFaux()
	 * @generated
	 * @ordered
	 */
	protected double faux = FAUX_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EchelleBooleenneImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return GrillePackage.Literals.ECHELLE_BOOLEENNE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getVrai() {
		return vrai;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setVrai(double newVrai) {
		double oldVrai = vrai;
		vrai = newVrai;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, GrillePackage.ECHELLE_BOOLEENNE__VRAI, oldVrai, vrai));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getFaux() {
		return faux;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFaux(double newFaux) {
		double oldFaux = faux;
		faux = newFaux;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, GrillePackage.ECHELLE_BOOLEENNE__FAUX, oldFaux, faux));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case GrillePackage.ECHELLE_BOOLEENNE__VRAI:
				return getVrai();
			case GrillePackage.ECHELLE_BOOLEENNE__FAUX:
				return getFaux();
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
			case GrillePackage.ECHELLE_BOOLEENNE__VRAI:
				setVrai((Double)newValue);
				return;
			case GrillePackage.ECHELLE_BOOLEENNE__FAUX:
				setFaux((Double)newValue);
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
			case GrillePackage.ECHELLE_BOOLEENNE__VRAI:
				setVrai(VRAI_EDEFAULT);
				return;
			case GrillePackage.ECHELLE_BOOLEENNE__FAUX:
				setFaux(FAUX_EDEFAULT);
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
			case GrillePackage.ECHELLE_BOOLEENNE__VRAI:
				return vrai != VRAI_EDEFAULT;
			case GrillePackage.ECHELLE_BOOLEENNE__FAUX:
				return faux != FAUX_EDEFAULT;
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
		result.append(" (vrai: ");
		result.append(vrai);
		result.append(", faux: ");
		result.append(faux);
		result.append(')');
		return result.toString();
	}

} //EchelleBooleenneImpl
