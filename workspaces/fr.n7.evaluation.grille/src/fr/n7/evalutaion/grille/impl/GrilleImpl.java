/**
 */
package fr.n7.evalutaion.grille.impl;

import fr.n7.evaluation.matiere.Epreuve;

import fr.n7.evaluation.matiere.impl.ElementsImpl;

import fr.n7.evalutaion.grille.Echelle;
import fr.n7.evalutaion.grille.Grille;
import fr.n7.evalutaion.grille.GrillePackage;
import fr.n7.evalutaion.grille.Rubrique;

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
 * An implementation of the model object '<em><b>Grille</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evalutaion.grille.impl.GrilleImpl#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evalutaion.grille.impl.GrilleImpl#getNoteMax <em>Note Max</em>}</li>
 *   <li>{@link fr.n7.evalutaion.grille.impl.GrilleImpl#getEpreuve <em>Epreuve</em>}</li>
 *   <li>{@link fr.n7.evalutaion.grille.impl.GrilleImpl#getRubriques <em>Rubriques</em>}</li>
 *   <li>{@link fr.n7.evalutaion.grille.impl.GrilleImpl#getEchelles <em>Echelles</em>}</li>
 * </ul>
 *
 * @generated
 */
public class GrilleImpl extends ElementsImpl implements Grille {
	/**
	 * The default value of the '{@link #getNom() <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNom()
	 * @generated
	 * @ordered
	 */
	protected static final String NOM_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getNom() <em>Nom</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNom()
	 * @generated
	 * @ordered
	 */
	protected String nom = NOM_EDEFAULT;

	/**
	 * The default value of the '{@link #getNoteMax() <em>Note Max</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNoteMax()
	 * @generated
	 * @ordered
	 */
	protected static final double NOTE_MAX_EDEFAULT = 20.0;

	/**
	 * The cached value of the '{@link #getNoteMax() <em>Note Max</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNoteMax()
	 * @generated
	 * @ordered
	 */
	protected double noteMax = NOTE_MAX_EDEFAULT;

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
	 * The cached value of the '{@link #getRubriques() <em>Rubriques</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRubriques()
	 * @generated
	 * @ordered
	 */
	protected EList<Rubrique> rubriques;

	/**
	 * The cached value of the '{@link #getEchelles() <em>Echelles</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEchelles()
	 * @generated
	 * @ordered
	 */
	protected EList<Echelle> echelles;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected GrilleImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return GrillePackage.Literals.GRILLE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getNom() {
		return nom;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNom(String newNom) {
		String oldNom = nom;
		nom = newNom;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, GrillePackage.GRILLE__NOM, oldNom, nom));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getNoteMax() {
		return noteMax;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNoteMax(double newNoteMax) {
		double oldNoteMax = noteMax;
		noteMax = newNoteMax;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, GrillePackage.GRILLE__NOTE_MAX, oldNoteMax, noteMax));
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
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, GrillePackage.GRILLE__EPREUVE, oldEpreuve, epreuve));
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
			eNotify(new ENotificationImpl(this, Notification.SET, GrillePackage.GRILLE__EPREUVE, oldEpreuve, epreuve));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Rubrique> getRubriques() {
		if (rubriques == null) {
			rubriques = new EObjectContainmentEList<Rubrique>(Rubrique.class, this, GrillePackage.GRILLE__RUBRIQUES);
		}
		return rubriques;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Echelle> getEchelles() {
		if (echelles == null) {
			echelles = new EObjectContainmentEList<Echelle>(Echelle.class, this, GrillePackage.GRILLE__ECHELLES);
		}
		return echelles;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case GrillePackage.GRILLE__RUBRIQUES:
				return ((InternalEList<?>)getRubriques()).basicRemove(otherEnd, msgs);
			case GrillePackage.GRILLE__ECHELLES:
				return ((InternalEList<?>)getEchelles()).basicRemove(otherEnd, msgs);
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
			case GrillePackage.GRILLE__NOM:
				return getNom();
			case GrillePackage.GRILLE__NOTE_MAX:
				return getNoteMax();
			case GrillePackage.GRILLE__EPREUVE:
				if (resolve) return getEpreuve();
				return basicGetEpreuve();
			case GrillePackage.GRILLE__RUBRIQUES:
				return getRubriques();
			case GrillePackage.GRILLE__ECHELLES:
				return getEchelles();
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
			case GrillePackage.GRILLE__NOM:
				setNom((String)newValue);
				return;
			case GrillePackage.GRILLE__NOTE_MAX:
				setNoteMax((Double)newValue);
				return;
			case GrillePackage.GRILLE__EPREUVE:
				setEpreuve((Epreuve)newValue);
				return;
			case GrillePackage.GRILLE__RUBRIQUES:
				getRubriques().clear();
				getRubriques().addAll((Collection<? extends Rubrique>)newValue);
				return;
			case GrillePackage.GRILLE__ECHELLES:
				getEchelles().clear();
				getEchelles().addAll((Collection<? extends Echelle>)newValue);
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
			case GrillePackage.GRILLE__NOM:
				setNom(NOM_EDEFAULT);
				return;
			case GrillePackage.GRILLE__NOTE_MAX:
				setNoteMax(NOTE_MAX_EDEFAULT);
				return;
			case GrillePackage.GRILLE__EPREUVE:
				setEpreuve((Epreuve)null);
				return;
			case GrillePackage.GRILLE__RUBRIQUES:
				getRubriques().clear();
				return;
			case GrillePackage.GRILLE__ECHELLES:
				getEchelles().clear();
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
			case GrillePackage.GRILLE__NOM:
				return NOM_EDEFAULT == null ? nom != null : !NOM_EDEFAULT.equals(nom);
			case GrillePackage.GRILLE__NOTE_MAX:
				return noteMax != NOTE_MAX_EDEFAULT;
			case GrillePackage.GRILLE__EPREUVE:
				return epreuve != null;
			case GrillePackage.GRILLE__RUBRIQUES:
				return rubriques != null && !rubriques.isEmpty();
			case GrillePackage.GRILLE__ECHELLES:
				return echelles != null && !echelles.isEmpty();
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
		result.append(" (nom: ");
		result.append(nom);
		result.append(", noteMax: ");
		result.append(noteMax);
		result.append(')');
		return result.toString();
	}

} //GrilleImpl
