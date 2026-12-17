/**
 */
package fr.n7.evaluation.vue.impl;

import fr.n7.evaluation.vue.ColonneExport;
import fr.n7.evaluation.vue.FormatExport;
import fr.n7.evaluation.vue.Requete;
import fr.n7.evaluation.vue.SourceNote;
import fr.n7.evaluation.vue.VuePackage;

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
 * An implementation of the model object '<em><b>Format Export</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.impl.FormatExportImpl#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.FormatExportImpl#getFichierSortie <em>Fichier Sortie</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.FormatExportImpl#getSeparateur <em>Separateur</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.FormatExportImpl#isEnTete <em>En Tete</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.FormatExportImpl#getSource <em>Source</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.FormatExportImpl#getFiltre <em>Filtre</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.FormatExportImpl#getColonnes <em>Colonnes</em>}</li>
 * </ul>
 *
 * @generated
 */
public class FormatExportImpl extends MinimalEObjectImpl.Container implements FormatExport {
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
	 * The default value of the '{@link #getFichierSortie() <em>Fichier Sortie</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFichierSortie()
	 * @generated
	 * @ordered
	 */
	protected static final String FICHIER_SORTIE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getFichierSortie() <em>Fichier Sortie</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFichierSortie()
	 * @generated
	 * @ordered
	 */
	protected String fichierSortie = FICHIER_SORTIE_EDEFAULT;

	/**
	 * The default value of the '{@link #getSeparateur() <em>Separateur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSeparateur()
	 * @generated
	 * @ordered
	 */
	protected static final String SEPARATEUR_EDEFAULT = ",";

	/**
	 * The cached value of the '{@link #getSeparateur() <em>Separateur</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSeparateur()
	 * @generated
	 * @ordered
	 */
	protected String separateur = SEPARATEUR_EDEFAULT;

	/**
	 * The default value of the '{@link #isEnTete() <em>En Tete</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isEnTete()
	 * @generated
	 * @ordered
	 */
	protected static final boolean EN_TETE_EDEFAULT = true;

	/**
	 * The cached value of the '{@link #isEnTete() <em>En Tete</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #isEnTete()
	 * @generated
	 * @ordered
	 */
	protected boolean enTete = EN_TETE_EDEFAULT;

	/**
	 * The default value of the '{@link #getSource() <em>Source</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSource()
	 * @generated
	 * @ordered
	 */
	protected static final SourceNote SOURCE_EDEFAULT = SourceNote.INITIALE;

	/**
	 * The cached value of the '{@link #getSource() <em>Source</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getSource()
	 * @generated
	 * @ordered
	 */
	protected SourceNote source = SOURCE_EDEFAULT;

	/**
	 * The cached value of the '{@link #getFiltre() <em>Filtre</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFiltre()
	 * @generated
	 * @ordered
	 */
	protected Requete filtre;

	/**
	 * The cached value of the '{@link #getColonnes() <em>Colonnes</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getColonnes()
	 * @generated
	 * @ordered
	 */
	protected EList<ColonneExport> colonnes;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected FormatExportImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return VuePackage.Literals.FORMAT_EXPORT;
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
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.FORMAT_EXPORT__NOM, oldNom, nom));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getFichierSortie() {
		return fichierSortie;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFichierSortie(String newFichierSortie) {
		String oldFichierSortie = fichierSortie;
		fichierSortie = newFichierSortie;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.FORMAT_EXPORT__FICHIER_SORTIE, oldFichierSortie, fichierSortie));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getSeparateur() {
		return separateur;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSeparateur(String newSeparateur) {
		String oldSeparateur = separateur;
		separateur = newSeparateur;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.FORMAT_EXPORT__SEPARATEUR, oldSeparateur, separateur));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public boolean isEnTete() {
		return enTete;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setEnTete(boolean newEnTete) {
		boolean oldEnTete = enTete;
		enTete = newEnTete;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.FORMAT_EXPORT__EN_TETE, oldEnTete, enTete));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public SourceNote getSource() {
		return source;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setSource(SourceNote newSource) {
		SourceNote oldSource = source;
		source = newSource == null ? SOURCE_EDEFAULT : newSource;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.FORMAT_EXPORT__SOURCE, oldSource, source));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Requete getFiltre() {
		if (filtre != null && filtre.eIsProxy()) {
			InternalEObject oldFiltre = (InternalEObject)filtre;
			filtre = (Requete)eResolveProxy(oldFiltre);
			if (filtre != oldFiltre) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, VuePackage.FORMAT_EXPORT__FILTRE, oldFiltre, filtre));
			}
		}
		return filtre;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Requete basicGetFiltre() {
		return filtre;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setFiltre(Requete newFiltre) {
		Requete oldFiltre = filtre;
		filtre = newFiltre;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.FORMAT_EXPORT__FILTRE, oldFiltre, filtre));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<ColonneExport> getColonnes() {
		if (colonnes == null) {
			colonnes = new EObjectContainmentEList<ColonneExport>(ColonneExport.class, this, VuePackage.FORMAT_EXPORT__COLONNES);
		}
		return colonnes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case VuePackage.FORMAT_EXPORT__COLONNES:
				return ((InternalEList<?>)getColonnes()).basicRemove(otherEnd, msgs);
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
			case VuePackage.FORMAT_EXPORT__NOM:
				return getNom();
			case VuePackage.FORMAT_EXPORT__FICHIER_SORTIE:
				return getFichierSortie();
			case VuePackage.FORMAT_EXPORT__SEPARATEUR:
				return getSeparateur();
			case VuePackage.FORMAT_EXPORT__EN_TETE:
				return isEnTete();
			case VuePackage.FORMAT_EXPORT__SOURCE:
				return getSource();
			case VuePackage.FORMAT_EXPORT__FILTRE:
				if (resolve) return getFiltre();
				return basicGetFiltre();
			case VuePackage.FORMAT_EXPORT__COLONNES:
				return getColonnes();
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
			case VuePackage.FORMAT_EXPORT__NOM:
				setNom((String)newValue);
				return;
			case VuePackage.FORMAT_EXPORT__FICHIER_SORTIE:
				setFichierSortie((String)newValue);
				return;
			case VuePackage.FORMAT_EXPORT__SEPARATEUR:
				setSeparateur((String)newValue);
				return;
			case VuePackage.FORMAT_EXPORT__EN_TETE:
				setEnTete((Boolean)newValue);
				return;
			case VuePackage.FORMAT_EXPORT__SOURCE:
				setSource((SourceNote)newValue);
				return;
			case VuePackage.FORMAT_EXPORT__FILTRE:
				setFiltre((Requete)newValue);
				return;
			case VuePackage.FORMAT_EXPORT__COLONNES:
				getColonnes().clear();
				getColonnes().addAll((Collection<? extends ColonneExport>)newValue);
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
			case VuePackage.FORMAT_EXPORT__NOM:
				setNom(NOM_EDEFAULT);
				return;
			case VuePackage.FORMAT_EXPORT__FICHIER_SORTIE:
				setFichierSortie(FICHIER_SORTIE_EDEFAULT);
				return;
			case VuePackage.FORMAT_EXPORT__SEPARATEUR:
				setSeparateur(SEPARATEUR_EDEFAULT);
				return;
			case VuePackage.FORMAT_EXPORT__EN_TETE:
				setEnTete(EN_TETE_EDEFAULT);
				return;
			case VuePackage.FORMAT_EXPORT__SOURCE:
				setSource(SOURCE_EDEFAULT);
				return;
			case VuePackage.FORMAT_EXPORT__FILTRE:
				setFiltre((Requete)null);
				return;
			case VuePackage.FORMAT_EXPORT__COLONNES:
				getColonnes().clear();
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
			case VuePackage.FORMAT_EXPORT__NOM:
				return NOM_EDEFAULT == null ? nom != null : !NOM_EDEFAULT.equals(nom);
			case VuePackage.FORMAT_EXPORT__FICHIER_SORTIE:
				return FICHIER_SORTIE_EDEFAULT == null ? fichierSortie != null : !FICHIER_SORTIE_EDEFAULT.equals(fichierSortie);
			case VuePackage.FORMAT_EXPORT__SEPARATEUR:
				return SEPARATEUR_EDEFAULT == null ? separateur != null : !SEPARATEUR_EDEFAULT.equals(separateur);
			case VuePackage.FORMAT_EXPORT__EN_TETE:
				return enTete != EN_TETE_EDEFAULT;
			case VuePackage.FORMAT_EXPORT__SOURCE:
				return source != SOURCE_EDEFAULT;
			case VuePackage.FORMAT_EXPORT__FILTRE:
				return filtre != null;
			case VuePackage.FORMAT_EXPORT__COLONNES:
				return colonnes != null && !colonnes.isEmpty();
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
		result.append(", fichierSortie: ");
		result.append(fichierSortie);
		result.append(", separateur: ");
		result.append(separateur);
		result.append(", enTete: ");
		result.append(enTete);
		result.append(", source: ");
		result.append(source);
		result.append(')');
		return result.toString();
	}

} //FormatExportImpl
