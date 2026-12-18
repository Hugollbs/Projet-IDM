/**
 */
package fr.n7.evaluation.vue.impl;

import fr.n7.evaluation.vue.Couleur;
import fr.n7.evaluation.vue.MiseEnEvidence;
import fr.n7.evaluation.vue.Requete;
import fr.n7.evaluation.vue.VuePackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Mise En Evidence</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.impl.MiseEnEvidenceImpl#getRequete <em>Requete</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.MiseEnEvidenceImpl#getCouleur <em>Couleur</em>}</li>
 * </ul>
 *
 * @generated
 */
public class MiseEnEvidenceImpl extends MinimalEObjectImpl.Container implements MiseEnEvidence {
	/**
	 * The cached value of the '{@link #getRequete() <em>Requete</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRequete()
	 * @generated
	 * @ordered
	 */
	protected Requete requete;

	/**
	 * The default value of the '{@link #getCouleur() <em>Couleur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCouleur()
	 * @generated
	 * @ordered
	 */
	protected static final Couleur COULEUR_EDEFAULT = Couleur.ROUGE;

	/**
	 * The cached value of the '{@link #getCouleur() <em>Couleur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCouleur()
	 * @generated
	 * @ordered
	 */
	protected Couleur couleur = COULEUR_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MiseEnEvidenceImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return VuePackage.Literals.MISE_EN_EVIDENCE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Requete getRequete() {
		if (requete != null && requete.eIsProxy()) {
			InternalEObject oldRequete = (InternalEObject)requete;
			requete = (Requete)eResolveProxy(oldRequete);
			if (requete != oldRequete) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, VuePackage.MISE_EN_EVIDENCE__REQUETE, oldRequete, requete));
			}
		}
		return requete;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Requete basicGetRequete() {
		return requete;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setRequete(Requete newRequete) {
		Requete oldRequete = requete;
		requete = newRequete;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.MISE_EN_EVIDENCE__REQUETE, oldRequete, requete));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Couleur getCouleur() {
		return couleur;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCouleur(Couleur newCouleur) {
		Couleur oldCouleur = couleur;
		couleur = newCouleur == null ? COULEUR_EDEFAULT : newCouleur;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.MISE_EN_EVIDENCE__COULEUR, oldCouleur, couleur));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case VuePackage.MISE_EN_EVIDENCE__REQUETE:
				if (resolve) return getRequete();
				return basicGetRequete();
			case VuePackage.MISE_EN_EVIDENCE__COULEUR:
				return getCouleur();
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
			case VuePackage.MISE_EN_EVIDENCE__REQUETE:
				setRequete((Requete)newValue);
				return;
			case VuePackage.MISE_EN_EVIDENCE__COULEUR:
				setCouleur((Couleur)newValue);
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
			case VuePackage.MISE_EN_EVIDENCE__REQUETE:
				setRequete((Requete)null);
				return;
			case VuePackage.MISE_EN_EVIDENCE__COULEUR:
				setCouleur(COULEUR_EDEFAULT);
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
			case VuePackage.MISE_EN_EVIDENCE__REQUETE:
				return requete != null;
			case VuePackage.MISE_EN_EVIDENCE__COULEUR:
				return couleur != COULEUR_EDEFAULT;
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
		result.append(" (couleur: ");
		result.append(couleur);
		result.append(')');
		return result.toString();
	}

} //MiseEnEvidenceImpl
