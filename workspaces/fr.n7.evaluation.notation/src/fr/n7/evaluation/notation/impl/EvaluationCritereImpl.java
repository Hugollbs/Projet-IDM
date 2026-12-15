/**
 */
package fr.n7.evaluation.notation.impl;

import fr.n7.evaluation.notation.EvaluationCritere;
import fr.n7.evaluation.notation.NotationPackage;
import fr.n7.evaluation.notation.Origine;

import fr.n7.evalutaion.grille.Critere;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;

import org.eclipse.emf.ecore.InternalEObject;
import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Evaluation Critere</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.notation.impl.EvaluationCritereImpl#getCritere <em>Critere</em>}</li>
 *   <li>{@link fr.n7.evaluation.notation.impl.EvaluationCritereImpl#getValeur <em>Valeur</em>}</li>
 *   <li>{@link fr.n7.evaluation.notation.impl.EvaluationCritereImpl#isNotApplicable <em>Not Applicable</em>}</li>
 *   <li>{@link fr.n7.evaluation.notation.impl.EvaluationCritereImpl#getCommentaire <em>Commentaire</em>}</li>
 *   <li>{@link fr.n7.evaluation.notation.impl.EvaluationCritereImpl#getOrigine <em>Origine</em>}</li>
 * </ul>
 *
 * @generated
 */
public class EvaluationCritereImpl extends MinimalEObjectImpl.Container implements EvaluationCritere {
	/**
	 * The cached value of the '{@link #getCritere() <em>Critere</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCritere()
	 * @generated
	 * @ordered
	 */
	protected Critere critere;

	/**
	 * The default value of the '{@link #getValeur() <em>Valeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getValeur()
	 * @generated
	 * @ordered
	 */
	protected static final String VALEUR_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getValeur() <em>Valeur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getValeur()
	 * @generated
	 * @ordered
	 */
	protected String valeur = VALEUR_EDEFAULT;

	/**
	 * The default value of the '{@link #isNotApplicable() <em>Not Applicable</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNotApplicable()
	 * @generated
	 * @ordered
	 */
	protected static final boolean NOT_APPLICABLE_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isNotApplicable() <em>Not Applicable</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isNotApplicable()
	 * @generated
	 * @ordered
	 */
	protected boolean notApplicable = NOT_APPLICABLE_EDEFAULT;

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
	 * The default value of the '{@link #getOrigine() <em>Origine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOrigine()
	 * @generated
	 * @ordered
	 */
	protected static final Origine ORIGINE_EDEFAULT = Origine.MANUELLE;

	/**
	 * The cached value of the '{@link #getOrigine() <em>Origine</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getOrigine()
	 * @generated
	 * @ordered
	 */
	protected Origine origine = ORIGINE_EDEFAULT;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EvaluationCritereImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return NotationPackage.Literals.EVALUATION_CRITERE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Critere getCritere() {
		if (critere != null && critere.eIsProxy()) {
			InternalEObject oldCritere = (InternalEObject)critere;
			critere = (Critere)eResolveProxy(oldCritere);
			if (critere != oldCritere) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, NotationPackage.EVALUATION_CRITERE__CRITERE, oldCritere, critere));
			}
		}
		return critere;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Critere basicGetCritere() {
		return critere;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCritere(Critere newCritere) {
		Critere oldCritere = critere;
		critere = newCritere;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, NotationPackage.EVALUATION_CRITERE__CRITERE, oldCritere, critere));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getValeur() {
		return valeur;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setValeur(String newValeur) {
		String oldValeur = valeur;
		valeur = newValeur;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, NotationPackage.EVALUATION_CRITERE__VALEUR, oldValeur, valeur));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isNotApplicable() {
		return notApplicable;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setNotApplicable(boolean newNotApplicable) {
		boolean oldNotApplicable = notApplicable;
		notApplicable = newNotApplicable;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, NotationPackage.EVALUATION_CRITERE__NOT_APPLICABLE, oldNotApplicable, notApplicable));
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
			eNotify(new ENotificationImpl(this, Notification.SET, NotationPackage.EVALUATION_CRITERE__COMMENTAIRE, oldCommentaire, commentaire));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Origine getOrigine() {
		return origine;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setOrigine(Origine newOrigine) {
		Origine oldOrigine = origine;
		origine = newOrigine == null ? ORIGINE_EDEFAULT : newOrigine;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, NotationPackage.EVALUATION_CRITERE__ORIGINE, oldOrigine, origine));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case NotationPackage.EVALUATION_CRITERE__CRITERE:
				if (resolve) return getCritere();
				return basicGetCritere();
			case NotationPackage.EVALUATION_CRITERE__VALEUR:
				return getValeur();
			case NotationPackage.EVALUATION_CRITERE__NOT_APPLICABLE:
				return isNotApplicable();
			case NotationPackage.EVALUATION_CRITERE__COMMENTAIRE:
				return getCommentaire();
			case NotationPackage.EVALUATION_CRITERE__ORIGINE:
				return getOrigine();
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
			case NotationPackage.EVALUATION_CRITERE__CRITERE:
				setCritere((Critere)newValue);
				return;
			case NotationPackage.EVALUATION_CRITERE__VALEUR:
				setValeur((String)newValue);
				return;
			case NotationPackage.EVALUATION_CRITERE__NOT_APPLICABLE:
				setNotApplicable((Boolean)newValue);
				return;
			case NotationPackage.EVALUATION_CRITERE__COMMENTAIRE:
				setCommentaire((String)newValue);
				return;
			case NotationPackage.EVALUATION_CRITERE__ORIGINE:
				setOrigine((Origine)newValue);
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
			case NotationPackage.EVALUATION_CRITERE__CRITERE:
				setCritere((Critere)null);
				return;
			case NotationPackage.EVALUATION_CRITERE__VALEUR:
				setValeur(VALEUR_EDEFAULT);
				return;
			case NotationPackage.EVALUATION_CRITERE__NOT_APPLICABLE:
				setNotApplicable(NOT_APPLICABLE_EDEFAULT);
				return;
			case NotationPackage.EVALUATION_CRITERE__COMMENTAIRE:
				setCommentaire(COMMENTAIRE_EDEFAULT);
				return;
			case NotationPackage.EVALUATION_CRITERE__ORIGINE:
				setOrigine(ORIGINE_EDEFAULT);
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
			case NotationPackage.EVALUATION_CRITERE__CRITERE:
				return critere != null;
			case NotationPackage.EVALUATION_CRITERE__VALEUR:
				return VALEUR_EDEFAULT == null ? valeur != null : !VALEUR_EDEFAULT.equals(valeur);
			case NotationPackage.EVALUATION_CRITERE__NOT_APPLICABLE:
				return notApplicable != NOT_APPLICABLE_EDEFAULT;
			case NotationPackage.EVALUATION_CRITERE__COMMENTAIRE:
				return COMMENTAIRE_EDEFAULT == null ? commentaire != null : !COMMENTAIRE_EDEFAULT.equals(commentaire);
			case NotationPackage.EVALUATION_CRITERE__ORIGINE:
				return origine != ORIGINE_EDEFAULT;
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
		result.append(", notApplicable: ");
		result.append(notApplicable);
		result.append(", commentaire: ");
		result.append(commentaire);
		result.append(", origine: ");
		result.append(origine);
		result.append(')');
		return result.toString();
	}

} //EvaluationCritereImpl
