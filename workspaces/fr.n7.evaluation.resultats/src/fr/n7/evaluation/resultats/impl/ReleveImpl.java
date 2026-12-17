/**
 */
package fr.n7.evaluation.resultats.impl;

import fr.n7.evaluation.matiere.Epreuve;

import fr.n7.evaluation.matiere.impl.ElementsImpl;

import fr.n7.evaluation.resultats.Releve;
import fr.n7.evaluation.resultats.ResultatEtudiant;
import fr.n7.evaluation.resultats.ResultatsPackage;
import fr.n7.evaluation.resultats.Statistiques;
import fr.n7.evaluation.resultats.Traitement;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Releve</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.resultats.impl.ReleveImpl#getEpreuve <em>Epreuve</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.ReleveImpl#getResultats <em>Resultats</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.ReleveImpl#getTraitements <em>Traitements</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.ReleveImpl#getStatistiques <em>Statistiques</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ReleveImpl extends ElementsImpl implements Releve {
	/**
	 * The cached value of the '{@link #getEpreuve() <em>Epreuve</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEpreuve()
	 * @generated
	 * @ordered
	 */
	protected Epreuve epreuve;

	/**
	 * The cached value of the '{@link #getResultats() <em>Resultats</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getResultats()
	 * @generated
	 * @ordered
	 */
	protected EList<ResultatEtudiant> resultats;

	/**
	 * The cached value of the '{@link #getTraitements() <em>Traitements</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTraitements()
	 * @generated
	 * @ordered
	 */
	protected EList<Traitement> traitements;

	/**
	 * The cached value of the '{@link #getStatistiques() <em>Statistiques</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getStatistiques()
	 * @generated
	 * @ordered
	 */
	protected EList<Statistiques> statistiques;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ReleveImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ResultatsPackage.Literals.RELEVE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Epreuve getEpreuve() {
		if (epreuve != null && epreuve.eIsProxy()) {
			InternalEObject oldEpreuve = (InternalEObject)epreuve;
			epreuve = (Epreuve)eResolveProxy(oldEpreuve);
			if (epreuve != oldEpreuve) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ResultatsPackage.RELEVE__EPREUVE, oldEpreuve, epreuve));
			}
		}
		return epreuve;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Epreuve basicGetEpreuve() {
		return epreuve;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEpreuve(Epreuve newEpreuve) {
		Epreuve oldEpreuve = epreuve;
		epreuve = newEpreuve;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.RELEVE__EPREUVE, oldEpreuve, epreuve));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ResultatEtudiant> getResultats() {
		if (resultats == null) {
			resultats = new EObjectContainmentEList<ResultatEtudiant>(ResultatEtudiant.class, this, ResultatsPackage.RELEVE__RESULTATS);
		}
		return resultats;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Traitement> getTraitements() {
		if (traitements == null) {
			traitements = new EObjectContainmentEList<Traitement>(Traitement.class, this, ResultatsPackage.RELEVE__TRAITEMENTS);
		}
		return traitements;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Statistiques> getStatistiques() {
		if (statistiques == null) {
			statistiques = new EObjectContainmentEList<Statistiques>(Statistiques.class, this, ResultatsPackage.RELEVE__STATISTIQUES);
		}
		return statistiques;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ResultatsPackage.RELEVE__RESULTATS:
				return ((InternalEList<?>)getResultats()).basicRemove(otherEnd, msgs);
			case ResultatsPackage.RELEVE__TRAITEMENTS:
				return ((InternalEList<?>)getTraitements()).basicRemove(otherEnd, msgs);
			case ResultatsPackage.RELEVE__STATISTIQUES:
				return ((InternalEList<?>)getStatistiques()).basicRemove(otherEnd, msgs);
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
			case ResultatsPackage.RELEVE__EPREUVE:
				if (resolve) return getEpreuve();
				return basicGetEpreuve();
			case ResultatsPackage.RELEVE__RESULTATS:
				return getResultats();
			case ResultatsPackage.RELEVE__TRAITEMENTS:
				return getTraitements();
			case ResultatsPackage.RELEVE__STATISTIQUES:
				return getStatistiques();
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
			case ResultatsPackage.RELEVE__EPREUVE:
				setEpreuve((Epreuve)newValue);
				return;
			case ResultatsPackage.RELEVE__RESULTATS:
				getResultats().clear();
				getResultats().addAll((Collection<? extends ResultatEtudiant>)newValue);
				return;
			case ResultatsPackage.RELEVE__TRAITEMENTS:
				getTraitements().clear();
				getTraitements().addAll((Collection<? extends Traitement>)newValue);
				return;
			case ResultatsPackage.RELEVE__STATISTIQUES:
				getStatistiques().clear();
				getStatistiques().addAll((Collection<? extends Statistiques>)newValue);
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
			case ResultatsPackage.RELEVE__EPREUVE:
				setEpreuve((Epreuve)null);
				return;
			case ResultatsPackage.RELEVE__RESULTATS:
				getResultats().clear();
				return;
			case ResultatsPackage.RELEVE__TRAITEMENTS:
				getTraitements().clear();
				return;
			case ResultatsPackage.RELEVE__STATISTIQUES:
				getStatistiques().clear();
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
			case ResultatsPackage.RELEVE__EPREUVE:
				return epreuve != null;
			case ResultatsPackage.RELEVE__RESULTATS:
				return resultats != null && !resultats.isEmpty();
			case ResultatsPackage.RELEVE__TRAITEMENTS:
				return traitements != null && !traitements.isEmpty();
			case ResultatsPackage.RELEVE__STATISTIQUES:
				return statistiques != null && !statistiques.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //ReleveImpl
