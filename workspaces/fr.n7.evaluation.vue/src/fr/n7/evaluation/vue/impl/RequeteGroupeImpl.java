/**
 */
package fr.n7.evaluation.vue.impl;

import fr.n7.evaluation.matiere.Groupe;

import fr.n7.evaluation.vue.RequeteGroupe;
import fr.n7.evaluation.vue.VuePackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Requete Groupe</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.impl.RequeteGroupeImpl#getGroupe <em>Groupe</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RequeteGroupeImpl extends RequeteImpl implements RequeteGroupe {
	/**
	 * The cached value of the '{@link #getGroupe() <em>Groupe</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGroupe()
	 * @generated
	 * @ordered
	 */
	protected Groupe groupe;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RequeteGroupeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return VuePackage.Literals.REQUETE_GROUPE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Groupe getGroupe() {
		if (groupe != null && groupe.eIsProxy()) {
			InternalEObject oldGroupe = (InternalEObject)groupe;
			groupe = (Groupe)eResolveProxy(oldGroupe);
			if (groupe != oldGroupe) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, VuePackage.REQUETE_GROUPE__GROUPE, oldGroupe, groupe));
			}
		}
		return groupe;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Groupe basicGetGroupe() {
		return groupe;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setGroupe(Groupe newGroupe) {
		Groupe oldGroupe = groupe;
		groupe = newGroupe;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.REQUETE_GROUPE__GROUPE, oldGroupe, groupe));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case VuePackage.REQUETE_GROUPE__GROUPE:
				if (resolve) return getGroupe();
				return basicGetGroupe();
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
			case VuePackage.REQUETE_GROUPE__GROUPE:
				setGroupe((Groupe)newValue);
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
			case VuePackage.REQUETE_GROUPE__GROUPE:
				setGroupe((Groupe)null);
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
			case VuePackage.REQUETE_GROUPE__GROUPE:
				return groupe != null;
		}
		return super.eIsSet(featureID);
	}

} //RequeteGroupeImpl
