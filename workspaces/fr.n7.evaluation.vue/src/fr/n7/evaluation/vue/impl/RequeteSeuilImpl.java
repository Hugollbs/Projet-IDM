/**
 */
package fr.n7.evaluation.vue.impl;

import fr.n7.evaluation.vue.Comparateur;
import fr.n7.evaluation.vue.RequeteSeuil;
import fr.n7.evaluation.vue.SourceNote;
import fr.n7.evaluation.vue.VuePackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Requete Seuil</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.impl.RequeteSeuilImpl#getSource <em>Source</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.RequeteSeuilImpl#getComparateur <em>Comparateur</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.RequeteSeuilImpl#getSeuil <em>Seuil</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RequeteSeuilImpl extends RequeteImpl implements RequeteSeuil {
	/**
	 * The default value of the '{@link #getSource() <em>Source</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSource()
	 * @generated
	 * @ordered
	 */
	protected static final SourceNote SOURCE_EDEFAULT = SourceNote.INITIALE;

	/**
	 * The cached value of the '{@link #getSource() <em>Source</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSource()
	 * @generated
	 * @ordered
	 */
	protected SourceNote source = SOURCE_EDEFAULT;

	/**
	 * The default value of the '{@link #getComparateur() <em>Comparateur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getComparateur()
	 * @generated
	 * @ordered
	 */
	protected static final Comparateur COMPARATEUR_EDEFAULT = Comparateur.INFERIEUR;

	/**
	 * The cached value of the '{@link #getComparateur() <em>Comparateur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getComparateur()
	 * @generated
	 * @ordered
	 */
	protected Comparateur comparateur = COMPARATEUR_EDEFAULT;

	/**
	 * The default value of the '{@link #getSeuil() <em>Seuil</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSeuil()
	 * @generated
	 * @ordered
	 */
	protected static final double SEUIL_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getSeuil() <em>Seuil</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSeuil()
	 * @generated
	 * @ordered
	 */
	protected double seuil = SEUIL_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RequeteSeuilImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return VuePackage.Literals.REQUETE_SEUIL;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SourceNote getSource() {
		return source;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSource(SourceNote newSource) {
		SourceNote oldSource = source;
		source = newSource == null ? SOURCE_EDEFAULT : newSource;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.REQUETE_SEUIL__SOURCE, oldSource, source));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Comparateur getComparateur() {
		return comparateur;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setComparateur(Comparateur newComparateur) {
		Comparateur oldComparateur = comparateur;
		comparateur = newComparateur == null ? COMPARATEUR_EDEFAULT : newComparateur;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.REQUETE_SEUIL__COMPARATEUR, oldComparateur, comparateur));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getSeuil() {
		return seuil;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSeuil(double newSeuil) {
		double oldSeuil = seuil;
		seuil = newSeuil;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.REQUETE_SEUIL__SEUIL, oldSeuil, seuil));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case VuePackage.REQUETE_SEUIL__SOURCE:
				return getSource();
			case VuePackage.REQUETE_SEUIL__COMPARATEUR:
				return getComparateur();
			case VuePackage.REQUETE_SEUIL__SEUIL:
				return getSeuil();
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
			case VuePackage.REQUETE_SEUIL__SOURCE:
				setSource((SourceNote)newValue);
				return;
			case VuePackage.REQUETE_SEUIL__COMPARATEUR:
				setComparateur((Comparateur)newValue);
				return;
			case VuePackage.REQUETE_SEUIL__SEUIL:
				setSeuil((Double)newValue);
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
			case VuePackage.REQUETE_SEUIL__SOURCE:
				setSource(SOURCE_EDEFAULT);
				return;
			case VuePackage.REQUETE_SEUIL__COMPARATEUR:
				setComparateur(COMPARATEUR_EDEFAULT);
				return;
			case VuePackage.REQUETE_SEUIL__SEUIL:
				setSeuil(SEUIL_EDEFAULT);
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
			case VuePackage.REQUETE_SEUIL__SOURCE:
				return source != SOURCE_EDEFAULT;
			case VuePackage.REQUETE_SEUIL__COMPARATEUR:
				return comparateur != COMPARATEUR_EDEFAULT;
			case VuePackage.REQUETE_SEUIL__SEUIL:
				return seuil != SEUIL_EDEFAULT;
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
		result.append(" (source: ");
		result.append(source);
		result.append(", comparateur: ");
		result.append(comparateur);
		result.append(", seuil: ");
		result.append(seuil);
		result.append(')');
		return result.toString();
	}

} //RequeteSeuilImpl
