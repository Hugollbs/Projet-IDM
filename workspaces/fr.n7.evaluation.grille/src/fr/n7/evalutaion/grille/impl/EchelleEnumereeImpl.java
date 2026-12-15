/**
 */
package fr.n7.evalutaion.grille.impl;

import fr.n7.evalutaion.grille.EchelleEnumeree;
import fr.n7.evalutaion.grille.GrillePackage;
import fr.n7.evalutaion.grille.Niveau;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Echelle Enumeree</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evalutaion.grille.impl.EchelleEnumereeImpl#getNiveaux <em>Niveaux</em>}</li>
 * </ul>
 *
 * @generated
 */
public class EchelleEnumereeImpl extends EchelleImpl implements EchelleEnumeree {
	/**
	 * The cached value of the '{@link #getNiveaux() <em>Niveaux</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNiveaux()
	 * @generated
	 * @ordered
	 */
	protected EList<Niveau> niveaux;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EchelleEnumereeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return GrillePackage.Literals.ECHELLE_ENUMEREE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Niveau> getNiveaux() {
		if (niveaux == null) {
			niveaux = new EObjectContainmentEList<Niveau>(Niveau.class, this, GrillePackage.ECHELLE_ENUMEREE__NIVEAUX);
		}
		return niveaux;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case GrillePackage.ECHELLE_ENUMEREE__NIVEAUX:
				return ((InternalEList<?>)getNiveaux()).basicRemove(otherEnd, msgs);
		}
		return super.eInverseRemove(otherEnd, featureID, msgs);
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case GrillePackage.ECHELLE_ENUMEREE__NIVEAUX:
				return getNiveaux();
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
			case GrillePackage.ECHELLE_ENUMEREE__NIVEAUX:
				getNiveaux().clear();
				getNiveaux().addAll((Collection<? extends Niveau>)newValue);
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
			case GrillePackage.ECHELLE_ENUMEREE__NIVEAUX:
				getNiveaux().clear();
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
			case GrillePackage.ECHELLE_ENUMEREE__NIVEAUX:
				return niveaux != null && !niveaux.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //EchelleEnumereeImpl
