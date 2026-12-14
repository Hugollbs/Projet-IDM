/**
 */
package fr.n7.evaluation.matiere.impl;

import fr.n7.evaluation.matiere.Etudiant;
import fr.n7.evaluation.matiere.Groupe;
import fr.n7.evaluation.matiere.Intervenant;
import fr.n7.evaluation.matiere.MatierePackage;

import java.util.Collection;

import org.eclipse.emf.common.notify.Notification;
import org.eclipse.emf.common.notify.NotificationChain;

import org.eclipse.emf.common.util.EList;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;

import org.eclipse.emf.ecore.util.EObjectContainmentEList;
import org.eclipse.emf.ecore.util.EObjectResolvingEList;
import org.eclipse.emf.ecore.util.InternalEList;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Groupe</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.matiere.impl.GroupeImpl#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.impl.GroupeImpl#getCategorie <em>Categorie</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.impl.GroupeImpl#getSousGroupes <em>Sous Groupes</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.impl.GroupeImpl#getEtudiants <em>Etudiants</em>}</li>
 *   <li>{@link fr.n7.evaluation.matiere.impl.GroupeImpl#getIntervenants <em>Intervenants</em>}</li>
 * </ul>
 *
 * @generated
 */
public class GroupeImpl extends ElementsImpl implements Groupe {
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
	 * The default value of the '{@link #getCategorie() <em>Categorie</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCategorie()
	 * @generated
	 * @ordered
	 */
	protected static final String CATEGORIE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getCategorie() <em>Categorie</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getCategorie()
	 * @generated
	 * @ordered
	 */
	protected String categorie = CATEGORIE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getSousGroupes() <em>Sous Groupes</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSousGroupes()
	 * @generated
	 * @ordered
	 */
	protected EList<Groupe> sousGroupes;

	/**
	 * The cached value of the '{@link #getEtudiants() <em>Etudiants</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getEtudiants()
	 * @generated
	 * @ordered
	 */
	protected EList<Etudiant> etudiants;

	/**
	 * The cached value of the '{@link #getIntervenants() <em>Intervenants</em>}' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getIntervenants()
	 * @generated
	 * @ordered
	 */
	protected EList<Intervenant> intervenants;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected GroupeImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return MatierePackage.Literals.GROUPE;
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
			eNotify(new ENotificationImpl(this, Notification.SET, MatierePackage.GROUPE__NOM, oldNom, nom));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getCategorie() {
		return categorie;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setCategorie(String newCategorie) {
		String oldCategorie = categorie;
		categorie = newCategorie;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, MatierePackage.GROUPE__CATEGORIE, oldCategorie, categorie));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Groupe> getSousGroupes() {
		if (sousGroupes == null) {
			sousGroupes = new EObjectContainmentEList<Groupe>(Groupe.class, this, MatierePackage.GROUPE__SOUS_GROUPES);
		}
		return sousGroupes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Etudiant> getEtudiants() {
		if (etudiants == null) {
			etudiants = new EObjectResolvingEList<Etudiant>(Etudiant.class, this, MatierePackage.GROUPE__ETUDIANTS);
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
			intervenants = new EObjectResolvingEList<Intervenant>(Intervenant.class, this, MatierePackage.GROUPE__INTERVENANTS);
		}
		return intervenants;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case MatierePackage.GROUPE__SOUS_GROUPES:
				return ((InternalEList<?>)getSousGroupes()).basicRemove(otherEnd, msgs);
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
			case MatierePackage.GROUPE__NOM:
				return getNom();
			case MatierePackage.GROUPE__CATEGORIE:
				return getCategorie();
			case MatierePackage.GROUPE__SOUS_GROUPES:
				return getSousGroupes();
			case MatierePackage.GROUPE__ETUDIANTS:
				return getEtudiants();
			case MatierePackage.GROUPE__INTERVENANTS:
				return getIntervenants();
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
			case MatierePackage.GROUPE__NOM:
				setNom((String)newValue);
				return;
			case MatierePackage.GROUPE__CATEGORIE:
				setCategorie((String)newValue);
				return;
			case MatierePackage.GROUPE__SOUS_GROUPES:
				getSousGroupes().clear();
				getSousGroupes().addAll((Collection<? extends Groupe>)newValue);
				return;
			case MatierePackage.GROUPE__ETUDIANTS:
				getEtudiants().clear();
				getEtudiants().addAll((Collection<? extends Etudiant>)newValue);
				return;
			case MatierePackage.GROUPE__INTERVENANTS:
				getIntervenants().clear();
				getIntervenants().addAll((Collection<? extends Intervenant>)newValue);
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
			case MatierePackage.GROUPE__NOM:
				setNom(NOM_EDEFAULT);
				return;
			case MatierePackage.GROUPE__CATEGORIE:
				setCategorie(CATEGORIE_EDEFAULT);
				return;
			case MatierePackage.GROUPE__SOUS_GROUPES:
				getSousGroupes().clear();
				return;
			case MatierePackage.GROUPE__ETUDIANTS:
				getEtudiants().clear();
				return;
			case MatierePackage.GROUPE__INTERVENANTS:
				getIntervenants().clear();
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
			case MatierePackage.GROUPE__NOM:
				return NOM_EDEFAULT == null ? nom != null : !NOM_EDEFAULT.equals(nom);
			case MatierePackage.GROUPE__CATEGORIE:
				return CATEGORIE_EDEFAULT == null ? categorie != null : !CATEGORIE_EDEFAULT.equals(categorie);
			case MatierePackage.GROUPE__SOUS_GROUPES:
				return sousGroupes != null && !sousGroupes.isEmpty();
			case MatierePackage.GROUPE__ETUDIANTS:
				return etudiants != null && !etudiants.isEmpty();
			case MatierePackage.GROUPE__INTERVENANTS:
				return intervenants != null && !intervenants.isEmpty();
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
		result.append(", categorie: ");
		result.append(categorie);
		result.append(')');
		return result.toString();
	}

} //GroupeImpl
