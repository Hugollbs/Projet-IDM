/**
 */
package fr.n7.evaluation.resultats.impl;

import fr.n7.evaluation.notation.Notation;

import fr.n7.evaluation.resultats.Note;
import fr.n7.evaluation.resultats.OrigineNote;
import fr.n7.evaluation.resultats.ResultatsPackage;
import fr.n7.evaluation.resultats.Traitement;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Note</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.resultats.impl.NoteImpl#getValeur <em>Valeur</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.NoteImpl#getOrigine <em>Origine</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.NoteImpl#getPrecedente <em>Precedente</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.NoteImpl#getNotation <em>Notation</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.NoteImpl#getTraitement <em>Traitement</em>}</li>
 * </ul>
 *
 * @generated
 */
public class NoteImpl extends MinimalEObjectImpl.Container implements Note {
	/**
	 * The default value of the '{@link #getValeur() <em>Valeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getValeur()
	 * @generated
	 * @ordered
	 */
	protected static final double VALEUR_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getValeur() <em>Valeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getValeur()
	 * @generated
	 * @ordered
	 */
	protected double valeur = VALEUR_EDEFAULT;

	/**
	 * The default value of the '{@link #getOrigine() <em>Origine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOrigine()
	 * @generated
	 * @ordered
	 */
	protected static final OrigineNote ORIGINE_EDEFAULT = OrigineNote.INITIALE;

	/**
	 * The cached value of the '{@link #getOrigine() <em>Origine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOrigine()
	 * @generated
	 * @ordered
	 */
	protected OrigineNote origine = ORIGINE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getPrecedente() <em>Precedente</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getPrecedente()
	 * @generated
	 * @ordered
	 */
	protected Note precedente;

	/**
	 * The cached value of the '{@link #getNotation() <em>Notation</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNotation()
	 * @generated
	 * @ordered
	 */
	protected Notation notation;

	/**
	 * The cached value of the '{@link #getTraitement() <em>Traitement</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTraitement()
	 * @generated
	 * @ordered
	 */
	protected Traitement traitement;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected NoteImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ResultatsPackage.Literals.NOTE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getValeur() {
		return valeur;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setValeur(double newValeur) {
		double oldValeur = valeur;
		valeur = newValeur;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.NOTE__VALEUR, oldValeur, valeur));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public OrigineNote getOrigine() {
		return origine;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOrigine(OrigineNote newOrigine) {
		OrigineNote oldOrigine = origine;
		origine = newOrigine == null ? ORIGINE_EDEFAULT : newOrigine;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.NOTE__ORIGINE, oldOrigine, origine));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Note getPrecedente() {
		if (precedente != null && precedente.eIsProxy()) {
			InternalEObject oldPrecedente = (InternalEObject)precedente;
			precedente = (Note)eResolveProxy(oldPrecedente);
			if (precedente != oldPrecedente) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ResultatsPackage.NOTE__PRECEDENTE, oldPrecedente, precedente));
			}
		}
		return precedente;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Note basicGetPrecedente() {
		return precedente;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setPrecedente(Note newPrecedente) {
		Note oldPrecedente = precedente;
		precedente = newPrecedente;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.NOTE__PRECEDENTE, oldPrecedente, precedente));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Notation getNotation() {
		if (notation != null && notation.eIsProxy()) {
			InternalEObject oldNotation = (InternalEObject)notation;
			notation = (Notation)eResolveProxy(oldNotation);
			if (notation != oldNotation) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ResultatsPackage.NOTE__NOTATION, oldNotation, notation));
			}
		}
		return notation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Notation basicGetNotation() {
		return notation;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNotation(Notation newNotation) {
		Notation oldNotation = notation;
		notation = newNotation;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.NOTE__NOTATION, oldNotation, notation));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Traitement getTraitement() {
		if (traitement != null && traitement.eIsProxy()) {
			InternalEObject oldTraitement = (InternalEObject)traitement;
			traitement = (Traitement)eResolveProxy(oldTraitement);
			if (traitement != oldTraitement) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ResultatsPackage.NOTE__TRAITEMENT, oldTraitement, traitement));
			}
		}
		return traitement;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Traitement basicGetTraitement() {
		return traitement;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTraitement(Traitement newTraitement) {
		Traitement oldTraitement = traitement;
		traitement = newTraitement;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.NOTE__TRAITEMENT, oldTraitement, traitement));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case ResultatsPackage.NOTE__VALEUR:
				return getValeur();
			case ResultatsPackage.NOTE__ORIGINE:
				return getOrigine();
			case ResultatsPackage.NOTE__PRECEDENTE:
				if (resolve) return getPrecedente();
				return basicGetPrecedente();
			case ResultatsPackage.NOTE__NOTATION:
				if (resolve) return getNotation();
				return basicGetNotation();
			case ResultatsPackage.NOTE__TRAITEMENT:
				if (resolve) return getTraitement();
				return basicGetTraitement();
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
			case ResultatsPackage.NOTE__VALEUR:
				setValeur((Double)newValue);
				return;
			case ResultatsPackage.NOTE__ORIGINE:
				setOrigine((OrigineNote)newValue);
				return;
			case ResultatsPackage.NOTE__PRECEDENTE:
				setPrecedente((Note)newValue);
				return;
			case ResultatsPackage.NOTE__NOTATION:
				setNotation((Notation)newValue);
				return;
			case ResultatsPackage.NOTE__TRAITEMENT:
				setTraitement((Traitement)newValue);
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
			case ResultatsPackage.NOTE__VALEUR:
				setValeur(VALEUR_EDEFAULT);
				return;
			case ResultatsPackage.NOTE__ORIGINE:
				setOrigine(ORIGINE_EDEFAULT);
				return;
			case ResultatsPackage.NOTE__PRECEDENTE:
				setPrecedente((Note)null);
				return;
			case ResultatsPackage.NOTE__NOTATION:
				setNotation((Notation)null);
				return;
			case ResultatsPackage.NOTE__TRAITEMENT:
				setTraitement((Traitement)null);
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
			case ResultatsPackage.NOTE__VALEUR:
				return valeur != VALEUR_EDEFAULT;
			case ResultatsPackage.NOTE__ORIGINE:
				return origine != ORIGINE_EDEFAULT;
			case ResultatsPackage.NOTE__PRECEDENTE:
				return precedente != null;
			case ResultatsPackage.NOTE__NOTATION:
				return notation != null;
			case ResultatsPackage.NOTE__TRAITEMENT:
				return traitement != null;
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
		result.append(" (valeur: ");
		result.append(valeur);
		result.append(", origine: ");
		result.append(origine);
		result.append(')');
		return result.toString();
	}

} //NoteImpl
