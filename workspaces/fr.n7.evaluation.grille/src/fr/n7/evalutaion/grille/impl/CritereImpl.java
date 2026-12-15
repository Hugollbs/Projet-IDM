/**
 */
package fr.n7.evalutaion.grille.impl;

import fr.n7.evaluation.matiere.impl.ElementsImpl;

import fr.n7.evalutaion.grille.Critere;
import fr.n7.evalutaion.grille.Echelle;
import fr.n7.evalutaion.grille.EvaluationAutomatique;
import fr.n7.evalutaion.grille.GrillePackage;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Critere</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evalutaion.grille.impl.CritereImpl#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evalutaion.grille.impl.CritereImpl#getCoefficient <em>Coefficient</em>}</li>
 *   <li>{@link fr.n7.evalutaion.grille.impl.CritereImpl#isAutomatique <em>Automatique</em>}</li>
 *   <li>{@link fr.n7.evalutaion.grille.impl.CritereImpl#getEchelle <em>Echelle</em>}</li>
 *   <li>{@link fr.n7.evalutaion.grille.impl.CritereImpl#getEvaluationAutomatique <em>Evaluation Automatique</em>}</li>
 * </ul>
 *
 * @generated
 */
public class CritereImpl extends ElementsImpl implements Critere {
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
	 * The default value of the '{@link #getCoefficient() <em>Coefficient</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCoefficient()
	 * @generated
	 * @ordered
	 */
	protected static final double COEFFICIENT_EDEFAULT = 0.0;

	/**
	 * The cached value of the '{@link #getCoefficient() <em>Coefficient</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCoefficient()
	 * @generated
	 * @ordered
	 */
	protected double coefficient = COEFFICIENT_EDEFAULT;

	/**
	 * The default value of the '{@link #isAutomatique() <em>Automatique</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isAutomatique()
	 * @generated
	 * @ordered
	 */
	protected static final boolean AUTOMATIQUE_EDEFAULT = false;

	/**
	 * The cached value of the '{@link #isAutomatique() <em>Automatique</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isAutomatique()
	 * @generated
	 * @ordered
	 */
	protected boolean automatique = AUTOMATIQUE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getEchelle() <em>Echelle</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEchelle()
	 * @generated
	 * @ordered
	 */
	protected Echelle echelle;

	/**
	 * The cached value of the '{@link #getEvaluationAutomatique() <em>Evaluation Automatique</em>}' containment reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEvaluationAutomatique()
	 * @generated
	 * @ordered
	 */
	protected EvaluationAutomatique evaluationAutomatique;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected CritereImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return GrillePackage.Literals.CRITERE;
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
			eNotify(new ENotificationImpl(this, Notification.SET, GrillePackage.CRITERE__NOM, oldNom, nom));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public double getCoefficient() {
		return coefficient;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCoefficient(double newCoefficient) {
		double oldCoefficient = coefficient;
		coefficient = newCoefficient;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, GrillePackage.CRITERE__COEFFICIENT, oldCoefficient, coefficient));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isAutomatique() {
		return automatique;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setAutomatique(boolean newAutomatique) {
		boolean oldAutomatique = automatique;
		automatique = newAutomatique;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, GrillePackage.CRITERE__AUTOMATIQUE, oldAutomatique, automatique));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Echelle getEchelle() {
		if (echelle != null && echelle.eIsProxy()) {
			InternalEObject oldEchelle = (InternalEObject)echelle;
			echelle = (Echelle)eResolveProxy(oldEchelle);
			if (echelle != oldEchelle) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, GrillePackage.CRITERE__ECHELLE, oldEchelle, echelle));
			}
		}
		return echelle;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Echelle basicGetEchelle() {
		return echelle;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEchelle(Echelle newEchelle) {
		Echelle oldEchelle = echelle;
		echelle = newEchelle;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, GrillePackage.CRITERE__ECHELLE, oldEchelle, echelle));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EvaluationAutomatique getEvaluationAutomatique() {
		return evaluationAutomatique;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotificationChain basicSetEvaluationAutomatique(EvaluationAutomatique newEvaluationAutomatique, NotificationChain msgs) {
		EvaluationAutomatique oldEvaluationAutomatique = evaluationAutomatique;
		evaluationAutomatique = newEvaluationAutomatique;
		if (eNotificationRequired()) {
			ENotificationImpl notification = new ENotificationImpl(this, Notification.SET, GrillePackage.CRITERE__EVALUATION_AUTOMATIQUE, oldEvaluationAutomatique, newEvaluationAutomatique);
			if (msgs == null) msgs = notification; else msgs.add(notification);
		}
		return msgs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEvaluationAutomatique(EvaluationAutomatique newEvaluationAutomatique) {
		if (newEvaluationAutomatique != evaluationAutomatique) {
			NotificationChain msgs = null;
			if (evaluationAutomatique != null)
				msgs = ((InternalEObject)evaluationAutomatique).eInverseRemove(this, EOPPOSITE_FEATURE_BASE - GrillePackage.CRITERE__EVALUATION_AUTOMATIQUE, null, msgs);
			if (newEvaluationAutomatique != null)
				msgs = ((InternalEObject)newEvaluationAutomatique).eInverseAdd(this, EOPPOSITE_FEATURE_BASE - GrillePackage.CRITERE__EVALUATION_AUTOMATIQUE, null, msgs);
			msgs = basicSetEvaluationAutomatique(newEvaluationAutomatique, msgs);
			if (msgs != null) msgs.dispatch();
		}
		else if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, GrillePackage.CRITERE__EVALUATION_AUTOMATIQUE, newEvaluationAutomatique, newEvaluationAutomatique));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case GrillePackage.CRITERE__EVALUATION_AUTOMATIQUE:
				return basicSetEvaluationAutomatique(null, msgs);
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
			case GrillePackage.CRITERE__NOM:
				return getNom();
			case GrillePackage.CRITERE__COEFFICIENT:
				return getCoefficient();
			case GrillePackage.CRITERE__AUTOMATIQUE:
				return isAutomatique();
			case GrillePackage.CRITERE__ECHELLE:
				if (resolve) return getEchelle();
				return basicGetEchelle();
			case GrillePackage.CRITERE__EVALUATION_AUTOMATIQUE:
				return getEvaluationAutomatique();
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
			case GrillePackage.CRITERE__NOM:
				setNom((String)newValue);
				return;
			case GrillePackage.CRITERE__COEFFICIENT:
				setCoefficient((Double)newValue);
				return;
			case GrillePackage.CRITERE__AUTOMATIQUE:
				setAutomatique((Boolean)newValue);
				return;
			case GrillePackage.CRITERE__ECHELLE:
				setEchelle((Echelle)newValue);
				return;
			case GrillePackage.CRITERE__EVALUATION_AUTOMATIQUE:
				setEvaluationAutomatique((EvaluationAutomatique)newValue);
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
			case GrillePackage.CRITERE__NOM:
				setNom(NOM_EDEFAULT);
				return;
			case GrillePackage.CRITERE__COEFFICIENT:
				setCoefficient(COEFFICIENT_EDEFAULT);
				return;
			case GrillePackage.CRITERE__AUTOMATIQUE:
				setAutomatique(AUTOMATIQUE_EDEFAULT);
				return;
			case GrillePackage.CRITERE__ECHELLE:
				setEchelle((Echelle)null);
				return;
			case GrillePackage.CRITERE__EVALUATION_AUTOMATIQUE:
				setEvaluationAutomatique((EvaluationAutomatique)null);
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
			case GrillePackage.CRITERE__NOM:
				return NOM_EDEFAULT == null ? nom != null : !NOM_EDEFAULT.equals(nom);
			case GrillePackage.CRITERE__COEFFICIENT:
				return coefficient != COEFFICIENT_EDEFAULT;
			case GrillePackage.CRITERE__AUTOMATIQUE:
				return automatique != AUTOMATIQUE_EDEFAULT;
			case GrillePackage.CRITERE__ECHELLE:
				return echelle != null;
			case GrillePackage.CRITERE__EVALUATION_AUTOMATIQUE:
				return evaluationAutomatique != null;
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
		result.append(", coefficient: ");
		result.append(coefficient);
		result.append(", automatique: ");
		result.append(automatique);
		result.append(')');
		return result.toString();
	}

} //CritereImpl
