/**
 */
package fr.n7.evaluation.notation.impl;

import fr.n7.evaluation.matiere.Elements;
import fr.n7.evaluation.matiere.Intervenant;

import fr.n7.evaluation.matiere.impl.ElementsImpl;

import fr.n7.evaluation.notation.EvaluationCritere;
import fr.n7.evaluation.notation.Notation;
import fr.n7.evaluation.notation.NotationPackage;

import fr.n7.evalutaion.grille.Grille;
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
 * An implementation of the model object '<em><b>Notation</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.notation.impl.NotationImpl#getCorrecteur <em>Correcteur</em>}</li>
 *   <li>{@link fr.n7.evaluation.notation.impl.NotationImpl#getCible <em>Cible</em>}</li>
 *   <li>{@link fr.n7.evaluation.notation.impl.NotationImpl#getGrille <em>Grille</em>}</li>
 *   <li>{@link fr.n7.evaluation.notation.impl.NotationImpl#getEvaluations <em>Evaluations</em>}</li>
 * </ul>
 *
 * @generated
 */
public class NotationImpl extends ElementsImpl implements Notation {
	/**
	 * The cached value of the '{@link #getCorrecteur() <em>Correcteur</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCorrecteur()
	 * @generated
	 * @ordered
	 */
	protected Intervenant correcteur;

	/**
	 * The cached value of the '{@link #getCible() <em>Cible</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCible()
	 * @generated
	 * @ordered
	 */
	protected Elements cible;

	/**
	 * The cached value of the '{@link #getGrille() <em>Grille</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGrille()
	 * @generated
	 * @ordered
	 */
	protected Grille grille;

	/**
	 * The cached value of the '{@link #getEvaluations() <em>Evaluations</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEvaluations()
	 * @generated
	 * @ordered
	 */
	protected EList<EvaluationCritere> evaluations;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected NotationImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return NotationPackage.Literals.NOTATION;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Intervenant getCorrecteur() {
		if (correcteur != null && correcteur.eIsProxy()) {
			InternalEObject oldCorrecteur = (InternalEObject)correcteur;
			correcteur = (Intervenant)eResolveProxy(oldCorrecteur);
			if (correcteur != oldCorrecteur) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, NotationPackage.NOTATION__CORRECTEUR, oldCorrecteur, correcteur));
			}
		}
		return correcteur;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Intervenant basicGetCorrecteur() {
		return correcteur;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCorrecteur(Intervenant newCorrecteur) {
		Intervenant oldCorrecteur = correcteur;
		correcteur = newCorrecteur;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, NotationPackage.NOTATION__CORRECTEUR, oldCorrecteur, correcteur));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Elements getCible() {
		if (cible != null && cible.eIsProxy()) {
			InternalEObject oldCible = (InternalEObject)cible;
			cible = (Elements)eResolveProxy(oldCible);
			if (cible != oldCible) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, NotationPackage.NOTATION__CIBLE, oldCible, cible));
			}
		}
		return cible;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Elements basicGetCible() {
		return cible;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCible(Elements newCible) {
		Elements oldCible = cible;
		cible = newCible;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, NotationPackage.NOTATION__CIBLE, oldCible, cible));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Grille getGrille() {
		if (grille != null && grille.eIsProxy()) {
			InternalEObject oldGrille = (InternalEObject)grille;
			grille = (Grille)eResolveProxy(oldGrille);
			if (grille != oldGrille) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, NotationPackage.NOTATION__GRILLE, oldGrille, grille));
			}
		}
		return grille;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Grille basicGetGrille() {
		return grille;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setGrille(Grille newGrille) {
		Grille oldGrille = grille;
		grille = newGrille;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, NotationPackage.NOTATION__GRILLE, oldGrille, grille));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<EvaluationCritere> getEvaluations() {
		if (evaluations == null) {
			evaluations = new EObjectContainmentEList<EvaluationCritere>(EvaluationCritere.class, this, NotationPackage.NOTATION__EVALUATIONS);
		}
		return evaluations;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case NotationPackage.NOTATION__EVALUATIONS:
				return ((InternalEList<?>)getEvaluations()).basicRemove(otherEnd, msgs);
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
			case NotationPackage.NOTATION__CORRECTEUR:
				if (resolve) return getCorrecteur();
				return basicGetCorrecteur();
			case NotationPackage.NOTATION__CIBLE:
				if (resolve) return getCible();
				return basicGetCible();
			case NotationPackage.NOTATION__GRILLE:
				if (resolve) return getGrille();
				return basicGetGrille();
			case NotationPackage.NOTATION__EVALUATIONS:
				return getEvaluations();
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
			case NotationPackage.NOTATION__CORRECTEUR:
				setCorrecteur((Intervenant)newValue);
				return;
			case NotationPackage.NOTATION__CIBLE:
				setCible((Elements)newValue);
				return;
			case NotationPackage.NOTATION__GRILLE:
				setGrille((Grille)newValue);
				return;
			case NotationPackage.NOTATION__EVALUATIONS:
				getEvaluations().clear();
				getEvaluations().addAll((Collection<? extends EvaluationCritere>)newValue);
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
			case NotationPackage.NOTATION__CORRECTEUR:
				setCorrecteur((Intervenant)null);
				return;
			case NotationPackage.NOTATION__CIBLE:
				setCible((Elements)null);
				return;
			case NotationPackage.NOTATION__GRILLE:
				setGrille((Grille)null);
				return;
			case NotationPackage.NOTATION__EVALUATIONS:
				getEvaluations().clear();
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
			case NotationPackage.NOTATION__CORRECTEUR:
				return correcteur != null;
			case NotationPackage.NOTATION__CIBLE:
				return cible != null;
			case NotationPackage.NOTATION__GRILLE:
				return grille != null;
			case NotationPackage.NOTATION__EVALUATIONS:
				return evaluations != null && !evaluations.isEmpty();
		}
		return super.eIsSet(featureID);
	}

} //NotationImpl
