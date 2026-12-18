/**
 */
package fr.n7.evaluation.vue.impl;

import fr.n7.evaluation.vue.OperateurLogique;
import fr.n7.evaluation.vue.Requete;
import fr.n7.evaluation.vue.RequeteComposee;
import fr.n7.evaluation.vue.VuePackage;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectResolvingEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Requete Composee</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.impl.RequeteComposeeImpl#getOperateur <em>Operateur</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.RequeteComposeeImpl#getOperandes <em>Operandes</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RequeteComposeeImpl extends RequeteImpl implements RequeteComposee {
	/**
	 * The default value of the '{@link #getOperateur() <em>Operateur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOperateur()
	 * @generated
	 * @ordered
	 */
	protected static final OperateurLogique OPERATEUR_EDEFAULT = OperateurLogique.ET;

	/**
	 * The cached value of the '{@link #getOperateur() <em>Operateur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOperateur()
	 * @generated
	 * @ordered
	 */
	protected OperateurLogique operateur = OPERATEUR_EDEFAULT;

	/**
	 * The cached value of the '{@link #getOperandes() <em>Operandes</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOperandes()
	 * @generated
	 * @ordered
	 */
	protected EList<Requete> operandes;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RequeteComposeeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return VuePackage.Literals.REQUETE_COMPOSEE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public OperateurLogique getOperateur() {
		return operateur;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOperateur(OperateurLogique newOperateur) {
		OperateurLogique oldOperateur = operateur;
		operateur = newOperateur == null ? OPERATEUR_EDEFAULT : newOperateur;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.REQUETE_COMPOSEE__OPERATEUR, oldOperateur, operateur));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Requete> getOperandes() {
		if (operandes == null) {
			operandes = new EObjectResolvingEList<Requete>(Requete.class, this, VuePackage.REQUETE_COMPOSEE__OPERANDES);
		}
		return operandes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case VuePackage.REQUETE_COMPOSEE__OPERATEUR:
				return getOperateur();
			case VuePackage.REQUETE_COMPOSEE__OPERANDES:
				return getOperandes();
		}
		return super.eGet(featureID, resolve, coreType);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@SuppressWarnings("unchecked")
	@Override
	public void eSet(int featureID, Object newValue) {
		switch (featureID) {
			case VuePackage.REQUETE_COMPOSEE__OPERATEUR:
				setOperateur((OperateurLogique)newValue);
				return;
			case VuePackage.REQUETE_COMPOSEE__OPERANDES:
				getOperandes().clear();
				getOperandes().addAll((Collection<? extends Requete>)newValue);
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
			case VuePackage.REQUETE_COMPOSEE__OPERATEUR:
				setOperateur(OPERATEUR_EDEFAULT);
				return;
			case VuePackage.REQUETE_COMPOSEE__OPERANDES:
				getOperandes().clear();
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
			case VuePackage.REQUETE_COMPOSEE__OPERATEUR:
				return operateur != OPERATEUR_EDEFAULT;
			case VuePackage.REQUETE_COMPOSEE__OPERANDES:
				return operandes != null && !operandes.isEmpty();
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
		result.append(" (operateur: ");
		result.append(operateur);
		result.append(')');
		return result.toString();
	}

} //RequeteComposeeImpl
