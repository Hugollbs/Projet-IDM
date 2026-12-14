/**
 */
package fr.n7.evaluation.matiere.impl;

import fr.n7.evaluation.matiere.Epreuve;
import fr.n7.evaluation.matiere.Etudiant;
import fr.n7.evaluation.matiere.Groupe;
import fr.n7.evaluation.matiere.Intervenant;
import fr.n7.evaluation.matiere.Matiere;
import fr.n7.evaluation.matiere.MatierePackage;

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
 * An implementation of the model object '<em><b>Matiere</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.matiere.impl.MatiereImpl#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.impl.MatiereImpl#getEtudiants <em>Etudiants</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.impl.MatiereImpl#getIntervenants <em>Intervenants</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.impl.MatiereImpl#getGroupes <em>Groupes</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.impl.MatiereImpl#getEpreuves <em>Epreuves</em>}</li>
 * </ul>
 *
 * @generated
 */
public class MatiereImpl extends ElementsImpl implements Matiere {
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
	 * The cached value of the '{@link #getEtudiants() <em>Etudiants</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEtudiants()
	 * @generated
	 * @ordered
	 */
	protected EList<Etudiant> etudiants;

	/**
	 * The cached value of the '{@link #getIntervenants() <em>Intervenants</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIntervenants()
	 * @generated
	 * @ordered
	 */
	protected EList<Intervenant> intervenants;

	/**
	 * The cached value of the '{@link #getGroupes() <em>Groupes</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGroupes()
	 * @generated
	 * @ordered
	 */
	protected EList<Groupe> groupes;

	/**
	 * The cached value of the '{@link #getEpreuves() <em>Epreuves</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEpreuves()
	 * @generated
	 * @ordered
	 */
	protected EList<Epreuve> epreuves;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MatiereImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MatierePackage.Literals.MATIERE;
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
			eNotify(new ENotificationImpl(this, Notification.SET, MatierePackage.MATIERE__NOM, oldNom, nom));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Etudiant> getEtudiants() {
		if (etudiants == null) {
			etudiants = new EObjectContainmentEList<Etudiant>(Etudiant.class, this, MatierePackage.MATIERE__ETUDIANTS);
		}
		return etudiants;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Intervenant> getIntervenants() {
		if (intervenants == null) {
			intervenants = new EObjectContainmentEList<Intervenant>(Intervenant.class, this, MatierePackage.MATIERE__INTERVENANTS);
		}
		return intervenants;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Groupe> getGroupes() {
		if (groupes == null) {
			groupes = new EObjectContainmentEList<Groupe>(Groupe.class, this, MatierePackage.MATIERE__GROUPES);
		}
		return groupes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Epreuve> getEpreuves() {
		if (epreuves == null) {
			epreuves = new EObjectContainmentEList<Epreuve>(Epreuve.class, this, MatierePackage.MATIERE__EPREUVES);
		}
		return epreuves;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MatierePackage.MATIERE__ETUDIANTS:
				return ((InternalEList<?>)getEtudiants()).basicRemove(otherEnd, msgs);
			case MatierePackage.MATIERE__INTERVENANTS:
				return ((InternalEList<?>)getIntervenants()).basicRemove(otherEnd, msgs);
			case MatierePackage.MATIERE__GROUPES:
				return ((InternalEList<?>)getGroupes()).basicRemove(otherEnd, msgs);
			case MatierePackage.MATIERE__EPREUVES:
				return ((InternalEList<?>)getEpreuves()).basicRemove(otherEnd, msgs);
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
			case MatierePackage.MATIERE__NOM:
				return getNom();
			case MatierePackage.MATIERE__ETUDIANTS:
				return getEtudiants();
			case MatierePackage.MATIERE__INTERVENANTS:
				return getIntervenants();
			case MatierePackage.MATIERE__GROUPES:
				return getGroupes();
			case MatierePackage.MATIERE__EPREUVES:
				return getEpreuves();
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
			case MatierePackage.MATIERE__NOM:
				setNom((String)newValue);
				return;
			case MatierePackage.MATIERE__ETUDIANTS:
				getEtudiants().clear();
				getEtudiants().addAll((Collection<? extends Etudiant>)newValue);
				return;
			case MatierePackage.MATIERE__INTERVENANTS:
				getIntervenants().clear();
				getIntervenants().addAll((Collection<? extends Intervenant>)newValue);
				return;
			case MatierePackage.MATIERE__GROUPES:
				getGroupes().clear();
				getGroupes().addAll((Collection<? extends Groupe>)newValue);
				return;
			case MatierePackage.MATIERE__EPREUVES:
				getEpreuves().clear();
				getEpreuves().addAll((Collection<? extends Epreuve>)newValue);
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
			case MatierePackage.MATIERE__NOM:
				setNom(NOM_EDEFAULT);
				return;
			case MatierePackage.MATIERE__ETUDIANTS:
				getEtudiants().clear();
				return;
			case MatierePackage.MATIERE__INTERVENANTS:
				getIntervenants().clear();
				return;
			case MatierePackage.MATIERE__GROUPES:
				getGroupes().clear();
				return;
			case MatierePackage.MATIERE__EPREUVES:
				getEpreuves().clear();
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
			case MatierePackage.MATIERE__NOM:
				return NOM_EDEFAULT == null ? nom != null : !NOM_EDEFAULT.equals(nom);
			case MatierePackage.MATIERE__ETUDIANTS:
				return etudiants != null && !etudiants.isEmpty();
			case MatierePackage.MATIERE__INTERVENANTS:
				return intervenants != null && !intervenants.isEmpty();
			case MatierePackage.MATIERE__GROUPES:
				return groupes != null && !groupes.isEmpty();
			case MatierePackage.MATIERE__EPREUVES:
				return epreuves != null && !epreuves.isEmpty();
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
		result.append(')');
		return result.toString();
	}

} //MatiereImpl
