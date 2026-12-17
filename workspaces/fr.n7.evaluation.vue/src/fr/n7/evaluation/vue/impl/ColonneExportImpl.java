/**
 */
package fr.n7.evaluation.vue.impl;

import fr.n7.evaluation.vue.ColonneExport;
import fr.n7.evaluation.vue.TypeColonne;
import fr.n7.evaluation.vue.VuePackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Colonne Export</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.impl.ColonneExportImpl#getEnTete <em>En Tete</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.ColonneExportImpl#getType <em>Type</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.ColonneExportImpl#getValeur <em>Valeur</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.ColonneExportImpl#isNormaliser <em>Normaliser</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ColonneExportImpl extends MinimalEObjectImpl.Container implements ColonneExport {
	/**
	 * The default value of the '{@link #getEnTete() <em>En Tete</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEnTete()
	 * @generated
	 * @ordered
	 */
	protected static final String EN_TETE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getEnTete() <em>En Tete</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEnTete()
	 * @generated
	 * @ordered
	 */
	protected String enTete = EN_TETE_EDEFAULT;

	/**
	 * The default value of the '{@link #getType() <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType()
	 * @generated
	 * @ordered
	 */
	protected static final TypeColonne TYPE_EDEFAULT = TypeColonne.CONSTANTE;

	/**
	 * The cached value of the '{@link #getType() <em>Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getType()
	 * @generated
	 * @ordered
	 */
	protected TypeColonne type = TYPE_EDEFAULT;

	/**
	 * The default value of the '{@link #getValeur() <em>Valeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getValeur()
	 * @generated
	 * @ordered
	 */
	protected static final String VALEUR_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getValeur() <em>Valeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getValeur()
	 * @generated
	 * @ordered
	 */
	protected String valeur = VALEUR_EDEFAULT;

	/**
	 * The default value of the '{@link #isNormaliser() <em>Normaliser</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNormaliser()
	 * @generated
	 * @ordered
	 */
	protected static final boolean NORMALISER_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isNormaliser() <em>Normaliser</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNormaliser()
	 * @generated
	 * @ordered
	 */
	protected boolean normaliser = NORMALISER_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ColonneExportImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return VuePackage.Literals.COLONNE_EXPORT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getEnTete() {
		return enTete;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEnTete(String newEnTete) {
		String oldEnTete = enTete;
		enTete = newEnTete;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.COLONNE_EXPORT__EN_TETE, oldEnTete, enTete));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public TypeColonne getType() {
		return type;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setType(TypeColonne newType) {
		TypeColonne oldType = type;
		type = newType == null ? TYPE_EDEFAULT : newType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.COLONNE_EXPORT__TYPE, oldType, type));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getValeur() {
		return valeur;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setValeur(String newValeur) {
		String oldValeur = valeur;
		valeur = newValeur;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.COLONNE_EXPORT__VALEUR, oldValeur, valeur));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isNormaliser() {
		return normaliser;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNormaliser(boolean newNormaliser) {
		boolean oldNormaliser = normaliser;
		normaliser = newNormaliser;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.COLONNE_EXPORT__NORMALISER, oldNormaliser, normaliser));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case VuePackage.COLONNE_EXPORT__EN_TETE:
				return getEnTete();
			case VuePackage.COLONNE_EXPORT__TYPE:
				return getType();
			case VuePackage.COLONNE_EXPORT__VALEUR:
				return getValeur();
			case VuePackage.COLONNE_EXPORT__NORMALISER:
				return isNormaliser();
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
			case VuePackage.COLONNE_EXPORT__EN_TETE:
				setEnTete((String)newValue);
				return;
			case VuePackage.COLONNE_EXPORT__TYPE:
				setType((TypeColonne)newValue);
				return;
			case VuePackage.COLONNE_EXPORT__VALEUR:
				setValeur((String)newValue);
				return;
			case VuePackage.COLONNE_EXPORT__NORMALISER:
				setNormaliser((Boolean)newValue);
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
			case VuePackage.COLONNE_EXPORT__EN_TETE:
				setEnTete(EN_TETE_EDEFAULT);
				return;
			case VuePackage.COLONNE_EXPORT__TYPE:
				setType(TYPE_EDEFAULT);
				return;
			case VuePackage.COLONNE_EXPORT__VALEUR:
				setValeur(VALEUR_EDEFAULT);
				return;
			case VuePackage.COLONNE_EXPORT__NORMALISER:
				setNormaliser(NORMALISER_EDEFAULT);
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
			case VuePackage.COLONNE_EXPORT__EN_TETE:
				return EN_TETE_EDEFAULT == null ? enTete != null : !EN_TETE_EDEFAULT.equals(enTete);
			case VuePackage.COLONNE_EXPORT__TYPE:
				return type != TYPE_EDEFAULT;
			case VuePackage.COLONNE_EXPORT__VALEUR:
				return VALEUR_EDEFAULT == null ? valeur != null : !VALEUR_EDEFAULT.equals(valeur);
			case VuePackage.COLONNE_EXPORT__NORMALISER:
				return normaliser != NORMALISER_EDEFAULT;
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
		result.append(" (enTete: ");
		result.append(enTete);
		result.append(", type: ");
		result.append(type);
		result.append(", valeur: ");
		result.append(valeur);
		result.append(", normaliser: ");
		result.append(normaliser);
		result.append(')');
		return result.toString();
	}

} //ColonneExportImpl
