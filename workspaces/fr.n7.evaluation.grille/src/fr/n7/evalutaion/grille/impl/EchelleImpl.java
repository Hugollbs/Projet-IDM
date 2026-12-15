/**
 */
package fr.n7.evalutaion.grille.impl;

import fr.n7.evalutaion.grille.Echelle;
import fr.n7.evalutaion.grille.GrillePackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Echelle</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evalutaion.grille.impl.EchelleImpl#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evalutaion.grille.impl.EchelleImpl#isNaAutorise <em>Na Autorise</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class EchelleImpl extends MinimalEObjectImpl.Container implements Echelle {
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
	 * The default value of the '{@link #isNaAutorise() <em>Na Autorise</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNaAutorise()
	 * @generated
	 * @ordered
	 */
	protected static final boolean NA_AUTORISE_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isNaAutorise() <em>Na Autorise</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNaAutorise()
	 * @generated
	 * @ordered
	 */
	protected boolean naAutorise = NA_AUTORISE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EchelleImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return GrillePackage.Literals.ECHELLE;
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
			eNotify(new ENotificationImpl(this, Notification.SET, GrillePackage.ECHELLE__NOM, oldNom, nom));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isNaAutorise() {
		return naAutorise;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNaAutorise(boolean newNaAutorise) {
		boolean oldNaAutorise = naAutorise;
		naAutorise = newNaAutorise;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, GrillePackage.ECHELLE__NA_AUTORISE, oldNaAutorise, naAutorise));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case GrillePackage.ECHELLE__NOM:
				return getNom();
			case GrillePackage.ECHELLE__NA_AUTORISE:
				return isNaAutorise();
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
			case GrillePackage.ECHELLE__NOM:
				setNom((String)newValue);
				return;
			case GrillePackage.ECHELLE__NA_AUTORISE:
				setNaAutorise((Boolean)newValue);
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
			case GrillePackage.ECHELLE__NOM:
				setNom(NOM_EDEFAULT);
				return;
			case GrillePackage.ECHELLE__NA_AUTORISE:
				setNaAutorise(NA_AUTORISE_EDEFAULT);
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
			case GrillePackage.ECHELLE__NOM:
				return NOM_EDEFAULT == null ? nom != null : !NOM_EDEFAULT.equals(nom);
			case GrillePackage.ECHELLE__NA_AUTORISE:
				return naAutorise != NA_AUTORISE_EDEFAULT;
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
		result.append(", naAutorise: ");
		result.append(naAutorise);
		result.append(')');
		return result.toString();
	}

} //EchelleImpl
