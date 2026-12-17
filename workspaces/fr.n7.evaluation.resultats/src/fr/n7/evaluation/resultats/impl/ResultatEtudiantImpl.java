/**
 */
package fr.n7.evaluation.resultats.impl;

import fr.n7.evaluation.matiere.Etudiant;

import fr.n7.evaluation.resultats.Absence;
import fr.n7.evaluation.resultats.Note;
import fr.n7.evaluation.resultats.ResultatEtudiant;
import fr.n7.evaluation.resultats.ResultatsPackage;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Resultat Etudiant</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.resultats.impl.ResultatEtudiantImpl#getEtudiant <em>Etudiant</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.ResultatEtudiantImpl#getAbsence <em>Absence</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.ResultatEtudiantImpl#getCommentaire <em>Commentaire</em>}</li>
 *   <li>{@link fr.n7.evaluation.resultats.impl.ResultatEtudiantImpl#getNotes <em>Notes</em>}</li>
 * </ul>
 *
 * @generated
 */
public class ResultatEtudiantImpl extends MinimalEObjectImpl.Container implements ResultatEtudiant {
	/**
	 * The cached value of the '{@link #getEtudiant() <em>Etudiant</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEtudiant()
	 * @generated
	 * @ordered
	 */
	protected Etudiant etudiant;

	/**
	 * The default value of the '{@link #getAbsence() <em>Absence</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAbsence()
	 * @generated
	 * @ordered
	 */
	protected static final Absence ABSENCE_EDEFAULT = Absence.AUCUNE;

	/**
	 * The cached value of the '{@link #getAbsence() <em>Absence</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getAbsence()
	 * @generated
	 * @ordered
	 */
	protected Absence absence = ABSENCE_EDEFAULT;

	/**
	 * The default value of the '{@link #getCommentaire() <em>Commentaire</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCommentaire()
	 * @generated
	 * @ordered
	 */
	protected static final String COMMENTAIRE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getCommentaire() <em>Commentaire</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCommentaire()
	 * @generated
	 * @ordered
	 */
	protected String commentaire = COMMENTAIRE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getNotes() <em>Notes</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getNotes()
	 * @generated
	 * @ordered
	 */
	protected EList<Note> notes;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ResultatEtudiantImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return ResultatsPackage.Literals.RESULTAT_ETUDIANT;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Etudiant getEtudiant() {
		if (etudiant != null && etudiant.eIsProxy()) {
			InternalEObject oldEtudiant = (InternalEObject)etudiant;
			etudiant = (Etudiant)eResolveProxy(oldEtudiant);
			if (etudiant != oldEtudiant) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, ResultatsPackage.RESULTAT_ETUDIANT__ETUDIANT, oldEtudiant, etudiant));
			}
		}
		return etudiant;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Etudiant basicGetEtudiant() {
		return etudiant;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEtudiant(Etudiant newEtudiant) {
		Etudiant oldEtudiant = etudiant;
		etudiant = newEtudiant;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.RESULTAT_ETUDIANT__ETUDIANT, oldEtudiant, etudiant));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Absence getAbsence() {
		return absence;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAbsence(Absence newAbsence) {
		Absence oldAbsence = absence;
		absence = newAbsence == null ? ABSENCE_EDEFAULT : newAbsence;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.RESULTAT_ETUDIANT__ABSENCE, oldAbsence, absence));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getCommentaire() {
		return commentaire;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCommentaire(String newCommentaire) {
		String oldCommentaire = commentaire;
		commentaire = newCommentaire;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, ResultatsPackage.RESULTAT_ETUDIANT__COMMENTAIRE, oldCommentaire, commentaire));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Note> getNotes() {
		if (notes == null) {
			notes = new EObjectContainmentEList<Note>(Note.class, this, ResultatsPackage.RESULTAT_ETUDIANT__NOTES);
		}
		return notes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case ResultatsPackage.RESULTAT_ETUDIANT__NOTES:
				return ((InternalEList<?>)getNotes()).basicRemove(otherEnd, msgs);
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
			case ResultatsPackage.RESULTAT_ETUDIANT__ETUDIANT:
				if (resolve) return getEtudiant();
				return basicGetEtudiant();
			case ResultatsPackage.RESULTAT_ETUDIANT__ABSENCE:
				return getAbsence();
			case ResultatsPackage.RESULTAT_ETUDIANT__COMMENTAIRE:
				return getCommentaire();
			case ResultatsPackage.RESULTAT_ETUDIANT__NOTES:
				return getNotes();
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
			case ResultatsPackage.RESULTAT_ETUDIANT__ETUDIANT:
				setEtudiant((Etudiant)newValue);
				return;
			case ResultatsPackage.RESULTAT_ETUDIANT__ABSENCE:
				setAbsence((Absence)newValue);
				return;
			case ResultatsPackage.RESULTAT_ETUDIANT__COMMENTAIRE:
				setCommentaire((String)newValue);
				return;
			case ResultatsPackage.RESULTAT_ETUDIANT__NOTES:
				getNotes().clear();
				getNotes().addAll((Collection<? extends Note>)newValue);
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
			case ResultatsPackage.RESULTAT_ETUDIANT__ETUDIANT:
				setEtudiant((Etudiant)null);
				return;
			case ResultatsPackage.RESULTAT_ETUDIANT__ABSENCE:
				setAbsence(ABSENCE_EDEFAULT);
				return;
			case ResultatsPackage.RESULTAT_ETUDIANT__COMMENTAIRE:
				setCommentaire(COMMENTAIRE_EDEFAULT);
				return;
			case ResultatsPackage.RESULTAT_ETUDIANT__NOTES:
				getNotes().clear();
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
			case ResultatsPackage.RESULTAT_ETUDIANT__ETUDIANT:
				return etudiant != null;
			case ResultatsPackage.RESULTAT_ETUDIANT__ABSENCE:
				return absence != ABSENCE_EDEFAULT;
			case ResultatsPackage.RESULTAT_ETUDIANT__COMMENTAIRE:
				return COMMENTAIRE_EDEFAULT == null ? commentaire != null : !COMMENTAIRE_EDEFAULT.equals(commentaire);
			case ResultatsPackage.RESULTAT_ETUDIANT__NOTES:
				return notes != null && !notes.isEmpty();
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
		result.append(" (absence: ");
		result.append(absence);
		result.append(", commentaire: ");
		result.append(commentaire);
		result.append(')');
		return result.toString();
	}

} //ResultatEtudiantImpl
