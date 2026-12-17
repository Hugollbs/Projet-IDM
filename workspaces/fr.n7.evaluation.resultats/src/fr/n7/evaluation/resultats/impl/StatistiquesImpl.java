/**
 */
package fr.n7.evaluation.resultats.impl;

import fr.n7.evaluation.resultats.ResultatsPackage;
import fr.n7.evaluation.resultats.Statistiques;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Statistiques</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.resultats.impl.StatistiquesImpl#getCondition <em>Condition</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.StatistiquesImpl#getMinimum <em>Minimum</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.StatistiquesImpl#getMaximum <em>Maximum</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.StatistiquesImpl#getMoyenne <em>Moyenne</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.StatistiquesImpl#getMediane <em>Mediane</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.StatistiquesImpl#getEcartType <em>Ecart Type</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.StatistiquesImpl#getQuartile1 <em>Quartile1</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.StatistiquesImpl#getQuartile3 <em>Quartile3</em>}</li>
 * </ul>
 *
 * @generated
 */
public class StatistiquesImpl extends MinimalEObjectImpl.Container implements Statistiques {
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
	 * The default value of the '{@link #getMinimum() <em>Minimum</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMinimum()
	 * @generated
	 * @ordered
	 */
	protected static final double MINIMUM_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getMinimum() <em>Minimum</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMinimum()
	 * @generated
	 * @ordered
	 */
	protected double minimum = MINIMUM_EDEFAULT;

	/**
	 * The default value of the '{@link #getMaximum() <em>Maximum</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaximum()
	 * @generated
	 * @ordered
	 */
	protected static final double MAXIMUM_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getMaximum() <em>Maximum</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMaximum()
	 * @generated
	 * @ordered
	 */
	protected double maximum = MAXIMUM_EDEFAULT;

	/**
	 * The default value of the '{@link #getMoyenne() <em>Moyenne</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMoyenne()
	 * @generated
	 * @ordered
	 */
	protected static final double MOYENNE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getMoyenne() <em>Moyenne</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMoyenne()
	 * @generated
	 * @ordered
	 */
	protected double moyenne = MOYENNE_EDEFAULT;

	/**
	 * The default value of the '{@link #getMediane() <em>Mediane</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMediane()
	 * @generated
	 * @ordered
	 */
	protected static final double MEDIANE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getMediane() <em>Mediane</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMediane()
	 * @generated
	 * @ordered
	 */
	protected double mediane = MEDIANE_EDEFAULT;

	/**
	 * The default value of the '{@link #getEcartType() <em>Ecart Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEcartType()
	 * @generated
	 * @ordered
	 */
	protected static final double ECART_TYPE_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getEcartType() <em>Ecart Type</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEcartType()
	 * @generated
	 * @ordered
	 */
	protected double ecartType = ECART_TYPE_EDEFAULT;

	/**
	 * The default value of the '{@link #getQuartile1() <em>Quartile1</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getQuartile1()
	 * @generated
	 * @ordered
	 */
	protected static final double QUARTILE1_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getQuartile1() <em>Quartile1</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getQuartile1()
	 * @generated
	 * @ordered
	 */
	protected double quartile1 = QUARTILE1_EDEFAULT;

	/**
	 * The default value of the '{@link #getQuartile3() <em>Quartile3</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getQuartile3()
	 * @generated
	 * @ordered
	 */
	protected static final double QUARTILE3_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getQuartile3() <em>Quartile3</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getQuartile3()
	 * @generated
	 * @ordered
	 */
	protected double quartile3 = QUARTILE3_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected StatistiquesImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ResultatsPackage.Literals.STATISTIQUES;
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
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.STATISTIQUES__CONDITION, oldCondition, condition));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getMinimum() {
		return minimum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMinimum(double newMinimum) {
		double oldMinimum = minimum;
		minimum = newMinimum;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.STATISTIQUES__MINIMUM, oldMinimum, minimum));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getMaximum() {
		return maximum;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMaximum(double newMaximum) {
		double oldMaximum = maximum;
		maximum = newMaximum;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.STATISTIQUES__MAXIMUM, oldMaximum, maximum));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getMoyenne() {
		return moyenne;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMoyenne(double newMoyenne) {
		double oldMoyenne = moyenne;
		moyenne = newMoyenne;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.STATISTIQUES__MOYENNE, oldMoyenne, moyenne));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getMediane() {
		return mediane;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setMediane(double newMediane) {
		double oldMediane = mediane;
		mediane = newMediane;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.STATISTIQUES__MEDIANE, oldMediane, mediane));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getEcartType() {
		return ecartType;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEcartType(double newEcartType) {
		double oldEcartType = ecartType;
		ecartType = newEcartType;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.STATISTIQUES__ECART_TYPE, oldEcartType, ecartType));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getQuartile1() {
		return quartile1;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setQuartile1(double newQuartile1) {
		double oldQuartile1 = quartile1;
		quartile1 = newQuartile1;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.STATISTIQUES__QUARTILE1, oldQuartile1, quartile1));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getQuartile3() {
		return quartile3;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setQuartile3(double newQuartile3) {
		double oldQuartile3 = quartile3;
		quartile3 = newQuartile3;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.STATISTIQUES__QUARTILE3, oldQuartile3, quartile3));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ResultatsPackage.STATISTIQUES__CONDITION:
				return getCondition();
			case ResultatsPackage.STATISTIQUES__MINIMUM:
				return getMinimum();
			case ResultatsPackage.STATISTIQUES__MAXIMUM:
				return getMaximum();
			case ResultatsPackage.STATISTIQUES__MOYENNE:
				return getMoyenne();
			case ResultatsPackage.STATISTIQUES__MEDIANE:
				return getMediane();
			case ResultatsPackage.STATISTIQUES__ECART_TYPE:
				return getEcartType();
			case ResultatsPackage.STATISTIQUES__QUARTILE1:
				return getQuartile1();
			case ResultatsPackage.STATISTIQUES__QUARTILE3:
				return getQuartile3();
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
			case ResultatsPackage.STATISTIQUES__CONDITION:
				setCondition((String)newValue);
				return;
			case ResultatsPackage.STATISTIQUES__MINIMUM:
				setMinimum((Double)newValue);
				return;
			case ResultatsPackage.STATISTIQUES__MAXIMUM:
				setMaximum((Double)newValue);
				return;
			case ResultatsPackage.STATISTIQUES__MOYENNE:
				setMoyenne((Double)newValue);
				return;
			case ResultatsPackage.STATISTIQUES__MEDIANE:
				setMediane((Double)newValue);
				return;
			case ResultatsPackage.STATISTIQUES__ECART_TYPE:
				setEcartType((Double)newValue);
				return;
			case ResultatsPackage.STATISTIQUES__QUARTILE1:
				setQuartile1((Double)newValue);
				return;
			case ResultatsPackage.STATISTIQUES__QUARTILE3:
				setQuartile3((Double)newValue);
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
			case ResultatsPackage.STATISTIQUES__CONDITION:
				setCondition(CONDITION_EDEFAULT);
				return;
			case ResultatsPackage.STATISTIQUES__MINIMUM:
				setMinimum(MINIMUM_EDEFAULT);
				return;
			case ResultatsPackage.STATISTIQUES__MAXIMUM:
				setMaximum(MAXIMUM_EDEFAULT);
				return;
			case ResultatsPackage.STATISTIQUES__MOYENNE:
				setMoyenne(MOYENNE_EDEFAULT);
				return;
			case ResultatsPackage.STATISTIQUES__MEDIANE:
				setMediane(MEDIANE_EDEFAULT);
				return;
			case ResultatsPackage.STATISTIQUES__ECART_TYPE:
				setEcartType(ECART_TYPE_EDEFAULT);
				return;
			case ResultatsPackage.STATISTIQUES__QUARTILE1:
				setQuartile1(QUARTILE1_EDEFAULT);
				return;
			case ResultatsPackage.STATISTIQUES__QUARTILE3:
				setQuartile3(QUARTILE3_EDEFAULT);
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
			case ResultatsPackage.STATISTIQUES__CONDITION:
				return CONDITION_EDEFAULT == null ? condition != null : !CONDITION_EDEFAULT.equals(condition);
			case ResultatsPackage.STATISTIQUES__MINIMUM:
				return minimum != MINIMUM_EDEFAULT;
			case ResultatsPackage.STATISTIQUES__MAXIMUM:
				return maximum != MAXIMUM_EDEFAULT;
			case ResultatsPackage.STATISTIQUES__MOYENNE:
				return moyenne != MOYENNE_EDEFAULT;
			case ResultatsPackage.STATISTIQUES__MEDIANE:
				return mediane != MEDIANE_EDEFAULT;
			case ResultatsPackage.STATISTIQUES__ECART_TYPE:
				return ecartType != ECART_TYPE_EDEFAULT;
			case ResultatsPackage.STATISTIQUES__QUARTILE1:
				return quartile1 != QUARTILE1_EDEFAULT;
			case ResultatsPackage.STATISTIQUES__QUARTILE3:
				return quartile3 != QUARTILE3_EDEFAULT;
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
		result.append(" (condition: ");
		result.append(condition);
		result.append(", minimum: ");
		result.append(minimum);
		result.append(", maximum: ");
		result.append(maximum);
		result.append(", moyenne: ");
		result.append(moyenne);
		result.append(", mediane: ");
		result.append(mediane);
		result.append(", ecartType: ");
		result.append(ecartType);
		result.append(", quartile1: ");
		result.append(quartile1);
		result.append(", quartile3: ");
		result.append(quartile3);
		result.append(')');
		return result.toString();
	}

} //StatistiquesImpl
