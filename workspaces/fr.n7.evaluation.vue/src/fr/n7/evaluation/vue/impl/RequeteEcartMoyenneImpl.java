/**
 */
package fr.n7.evaluation.vue.impl;

import fr.n7.evaluation.vue.RequeteEcartMoyenne;
import fr.n7.evaluation.vue.SourceNote;
import fr.n7.evaluation.vue.VuePackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Requete Ecart Moyenne</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.impl.RequeteEcartMoyenneImpl#getSource <em>Source</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.RequeteEcartMoyenneImpl#getMultipleEcartType <em>Multiple Ecart Type</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RequeteEcartMoyenneImpl extends RequeteImpl implements RequeteEcartMoyenne {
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
	 * The default value of the '{@link #getMultipleEcartType() <em>Multiple Ecart Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMultipleEcartType()
	 * @generated
	 * @ordered
	 */
	protected static final double MULTIPLE_ECART_TYPE_EDEFAULT = 1.0;

	/**
	 * The cached value of the '{@link #getMultipleEcartType() <em>Multiple Ecart Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMultipleEcartType()
	 * @generated
	 * @ordered
	 */
	protected double multipleEcartType = MULTIPLE_ECART_TYPE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RequeteEcartMoyenneImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return VuePackage.Literals.REQUETE_ECART_MOYENNE;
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
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.REQUETE_ECART_MOYENNE__SOURCE, oldSource, source));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getMultipleEcartType() {
		return multipleEcartType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMultipleEcartType(double newMultipleEcartType) {
		double oldMultipleEcartType = multipleEcartType;
		multipleEcartType = newMultipleEcartType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.REQUETE_ECART_MOYENNE__MULTIPLE_ECART_TYPE, oldMultipleEcartType, multipleEcartType));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case VuePackage.REQUETE_ECART_MOYENNE__SOURCE:
				return getSource();
			case VuePackage.REQUETE_ECART_MOYENNE__MULTIPLE_ECART_TYPE:
				return getMultipleEcartType();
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
			case VuePackage.REQUETE_ECART_MOYENNE__SOURCE:
				setSource((SourceNote)newValue);
				return;
			case VuePackage.REQUETE_ECART_MOYENNE__MULTIPLE_ECART_TYPE:
				setMultipleEcartType((Double)newValue);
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
			case VuePackage.REQUETE_ECART_MOYENNE__SOURCE:
				setSource(SOURCE_EDEFAULT);
				return;
			case VuePackage.REQUETE_ECART_MOYENNE__MULTIPLE_ECART_TYPE:
				setMultipleEcartType(MULTIPLE_ECART_TYPE_EDEFAULT);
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
			case VuePackage.REQUETE_ECART_MOYENNE__SOURCE:
				return source != SOURCE_EDEFAULT;
			case VuePackage.REQUETE_ECART_MOYENNE__MULTIPLE_ECART_TYPE:
				return multipleEcartType != MULTIPLE_ECART_TYPE_EDEFAULT;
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
		result.append(", multipleEcartType: ");
		result.append(multipleEcartType);
		result.append(')');
		return result.toString();
	}

} //RequeteEcartMoyenneImpl
