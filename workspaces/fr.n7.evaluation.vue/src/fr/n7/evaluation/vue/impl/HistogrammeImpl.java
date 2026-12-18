/**
 */
package fr.n7.evaluation.vue.impl;

import fr.n7.evaluation.vue.Histogramme;
import fr.n7.evaluation.vue.VuePackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Histogramme</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.impl.HistogrammeImpl#getLargeurIntervalle <em>Largeur Intervalle</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.HistogrammeImpl#getCategorieDecoupage <em>Categorie Decoupage</em>}</li>
 * </ul>
 *
 * @generated
 */
public class HistogrammeImpl extends GraphiqueImpl implements Histogramme {
	/**
	 * The default value of the '{@link #getLargeurIntervalle() <em>Largeur Intervalle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLargeurIntervalle()
	 * @generated
	 * @ordered
	 */
	protected static final double LARGEUR_INTERVALLE_EDEFAULT = 2.0;

	/**
	 * The cached value of the '{@link #getLargeurIntervalle() <em>Largeur Intervalle</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getLargeurIntervalle()
	 * @generated
	 * @ordered
	 */
	protected double largeurIntervalle = LARGEUR_INTERVALLE_EDEFAULT;

	/**
	 * The default value of the '{@link #getCategorieDecoupage() <em>Categorie Decoupage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCategorieDecoupage()
	 * @generated
	 * @ordered
	 */
	protected static final String CATEGORIE_DECOUPAGE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getCategorieDecoupage() <em>Categorie Decoupage</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCategorieDecoupage()
	 * @generated
	 * @ordered
	 */
	protected String categorieDecoupage = CATEGORIE_DECOUPAGE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected HistogrammeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return VuePackage.Literals.HISTOGRAMME;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getLargeurIntervalle() {
		return largeurIntervalle;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setLargeurIntervalle(double newLargeurIntervalle) {
		double oldLargeurIntervalle = largeurIntervalle;
		largeurIntervalle = newLargeurIntervalle;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.HISTOGRAMME__LARGEUR_INTERVALLE, oldLargeurIntervalle, largeurIntervalle));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getCategorieDecoupage() {
		return categorieDecoupage;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCategorieDecoupage(String newCategorieDecoupage) {
		String oldCategorieDecoupage = categorieDecoupage;
		categorieDecoupage = newCategorieDecoupage;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.HISTOGRAMME__CATEGORIE_DECOUPAGE, oldCategorieDecoupage, categorieDecoupage));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case VuePackage.HISTOGRAMME__LARGEUR_INTERVALLE:
				return getLargeurIntervalle();
			case VuePackage.HISTOGRAMME__CATEGORIE_DECOUPAGE:
				return getCategorieDecoupage();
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
			case VuePackage.HISTOGRAMME__LARGEUR_INTERVALLE:
				setLargeurIntervalle((Double)newValue);
				return;
			case VuePackage.HISTOGRAMME__CATEGORIE_DECOUPAGE:
				setCategorieDecoupage((String)newValue);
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
			case VuePackage.HISTOGRAMME__LARGEUR_INTERVALLE:
				setLargeurIntervalle(LARGEUR_INTERVALLE_EDEFAULT);
				return;
			case VuePackage.HISTOGRAMME__CATEGORIE_DECOUPAGE:
				setCategorieDecoupage(CATEGORIE_DECOUPAGE_EDEFAULT);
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
			case VuePackage.HISTOGRAMME__LARGEUR_INTERVALLE:
				return largeurIntervalle != LARGEUR_INTERVALLE_EDEFAULT;
			case VuePackage.HISTOGRAMME__CATEGORIE_DECOUPAGE:
				return CATEGORIE_DECOUPAGE_EDEFAULT == null ? categorieDecoupage != null : !CATEGORIE_DECOUPAGE_EDEFAULT.equals(categorieDecoupage);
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
		result.append(" (largeurIntervalle: ");
		result.append(largeurIntervalle);
		result.append(", categorieDecoupage: ");
		result.append(categorieDecoupage);
		result.append(')');
		return result.toString();
	}

} //HistogrammeImpl
