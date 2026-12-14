/**
 */
package fr.n7.evaluation.matiere.impl;

import fr.n7.evaluation.matiere.Elements;
import fr.n7.evaluation.matiere.MatierePackage;
import fr.n7.evaluation.matiere.MetaDonnee;

import java.util.Collection;

import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Elements</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.matiere.impl.ElementsImpl#getMetaDonnees <em>Meta Donnees</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class ElementsImpl extends MinimalEObjectImpl.Container implements Elements {
	/**
	 * The cached value of the '{@link #getMetaDonnees() <em>Meta Donnees</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMetaDonnees()
	 * @generated
	 * @ordered
	 */
	protected EList<MetaDonnee> metaDonnees;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ElementsImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MatierePackage.Literals.ELEMENTS;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<MetaDonnee> getMetaDonnees() {
		if (metaDonnees == null) {
			metaDonnees = new EObjectContainmentEList<MetaDonnee>(MetaDonnee.class, this, MatierePackage.ELEMENTS__META_DONNEES);
		}
		return metaDonnees;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MatierePackage.ELEMENTS__META_DONNEES:
				return ((InternalEList<?>)getMetaDonnees()).basicRemove(otherEnd, msgs);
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
			case MatierePackage.ELEMENTS__META_DONNEES:
				return getMetaDonnees();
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
			case MatierePackage.ELEMENTS__META_DONNEES:
				getMetaDonnees().clear();
				getMetaDonnees().addAll((Collection<? extends MetaDonnee>)newValue);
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
			case MatierePackage.ELEMENTS__META_DONNEES:
				getMetaDonnees().clear();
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
			case MatierePackage.ELEMENTS__META_DONNEES:
				return metaDonnees != null && !metaDonnees.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //ElementsImpl
