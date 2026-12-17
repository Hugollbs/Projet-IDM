/**
 */
package fr.n7.evaluation.grille.impl;

import fr.n7.evaluation.matiere.impl.ElementsImpl;

import fr.n7.evaluation.grille.Critere;
import fr.n7.evaluation.grille.GrillePackage;
import fr.n7.evaluation.grille.Rubrique;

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
 * An implementation of the model object '<em><b>Rubrique</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.grille.impl.RubriqueImpl#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evaluation.grille.impl.RubriqueImpl#getCoefficient <em>Coefficient</em>}</li>
 *   <li>{@link fr.n7.evaluation.grille.impl.RubriqueImpl#getSousRubriques <em>Sous Rubriques</em>}</li>
 *   <li>{@link fr.n7.evaluation.grille.impl.RubriqueImpl#getCriteres <em>Criteres</em>}</li>
 * </ul>
 *
 * @generated
 */
public class RubriqueImpl extends ElementsImpl implements Rubrique {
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
	protected static final double COEFFICIENT_EDEFAULT = 1.0;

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
	 * The cached value of the '{@link #getSousRubriques() <em>Sous Rubriques</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSousRubriques()
	 * @generated
	 * @ordered
	 */
	protected EList<Rubrique> sousRubriques;

	/**
	 * The cached value of the '{@link #getCriteres() <em>Criteres</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCriteres()
	 * @generated
	 * @ordered
	 */
	protected EList<Critere> criteres;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected RubriqueImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return GrillePackage.Literals.RUBRIQUE;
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
			eNotify(new ENotificationImpl(this, Notification.SET, GrillePackage.RUBRIQUE__NOM, oldNom, nom));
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
			eNotify(new ENotificationImpl(this, Notification.SET, GrillePackage.RUBRIQUE__COEFFICIENT, oldCoefficient, coefficient));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Rubrique> getSousRubriques() {
		if (sousRubriques == null) {
			sousRubriques = new EObjectContainmentEList<Rubrique>(Rubrique.class, this, GrillePackage.RUBRIQUE__SOUS_RUBRIQUES);
		}
		return sousRubriques;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Critere> getCriteres() {
		if (criteres == null) {
			criteres = new EObjectContainmentEList<Critere>(Critere.class, this, GrillePackage.RUBRIQUE__CRITERES);
		}
		return criteres;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case GrillePackage.RUBRIQUE__SOUS_RUBRIQUES:
				return ((InternalEList<?>)getSousRubriques()).basicRemove(otherEnd, msgs);
			case GrillePackage.RUBRIQUE__CRITERES:
				return ((InternalEList<?>)getCriteres()).basicRemove(otherEnd, msgs);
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
			case GrillePackage.RUBRIQUE__NOM:
				return getNom();
			case GrillePackage.RUBRIQUE__COEFFICIENT:
				return getCoefficient();
			case GrillePackage.RUBRIQUE__SOUS_RUBRIQUES:
				return getSousRubriques();
			case GrillePackage.RUBRIQUE__CRITERES:
				return getCriteres();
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
			case GrillePackage.RUBRIQUE__NOM:
				setNom((String)newValue);
				return;
			case GrillePackage.RUBRIQUE__COEFFICIENT:
				setCoefficient((Double)newValue);
				return;
			case GrillePackage.RUBRIQUE__SOUS_RUBRIQUES:
				getSousRubriques().clear();
				getSousRubriques().addAll((Collection<? extends Rubrique>)newValue);
				return;
			case GrillePackage.RUBRIQUE__CRITERES:
				getCriteres().clear();
				getCriteres().addAll((Collection<? extends Critere>)newValue);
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
			case GrillePackage.RUBRIQUE__NOM:
				setNom(NOM_EDEFAULT);
				return;
			case GrillePackage.RUBRIQUE__COEFFICIENT:
				setCoefficient(COEFFICIENT_EDEFAULT);
				return;
			case GrillePackage.RUBRIQUE__SOUS_RUBRIQUES:
				getSousRubriques().clear();
				return;
			case GrillePackage.RUBRIQUE__CRITERES:
				getCriteres().clear();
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
			case GrillePackage.RUBRIQUE__NOM:
				return NOM_EDEFAULT == null ? nom != null : !NOM_EDEFAULT.equals(nom);
			case GrillePackage.RUBRIQUE__COEFFICIENT:
				return coefficient != COEFFICIENT_EDEFAULT;
			case GrillePackage.RUBRIQUE__SOUS_RUBRIQUES:
				return sousRubriques != null && !sousRubriques.isEmpty();
			case GrillePackage.RUBRIQUE__CRITERES:
				return criteres != null && !criteres.isEmpty();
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
		result.append(')');
		return result.toString();
	}

} //RubriqueImpl
