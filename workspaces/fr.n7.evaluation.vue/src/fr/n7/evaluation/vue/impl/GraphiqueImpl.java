/**
 */
package fr.n7.evaluation.vue.impl;

import fr.n7.evaluation.vue.Graphique;
import fr.n7.evaluation.vue.Requete;
import fr.n7.evaluation.vue.SourceNote;
import fr.n7.evaluation.vue.VuePackage;

import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.InternalEObject;

import org.eclipse.emf.ecore.impl.ENotificationImpl;
import org.eclipse.emf.ecore.impl.MinimalEObjectImpl;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model object '<em><b>Graphique</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.impl.GraphiqueImpl#getTitre <em>Titre</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.GraphiqueImpl#getSource <em>Source</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.GraphiqueImpl#getFichierSortie <em>Fichier Sortie</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.GraphiqueImpl#getFiltre <em>Filtre</em>}</li>
 * </ul>
 *
 * @generated
 */
public abstract class GraphiqueImpl extends MinimalEObjectImpl.Container implements Graphique {
	/**
	 * The default value of the '{@link #getTitre() <em>Titre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTitre()
	 * @generated
	 * @ordered
	 */
	protected static final String TITRE_EDEFAULT = null;

	/**
	 * The cached value of the '{@link #getTitre() <em>Titre</em>}' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getTitre()
	 * @generated
	 * @ordered
	 */
	protected String titre = TITRE_EDEFAULT;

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
	 * The cached value of the '{@link #getFiltre() <em>Filtre</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFiltre()
	 * @generated
	 * @ordered
	 */
	protected Requete filtre;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected GraphiqueImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return VuePackage.Literals.GRAPHIQUE;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getTitre() {
		return titre;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setTitre(String newTitre) {
		String oldTitre = titre;
		titre = newTitre;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.GRAPHIQUE__TITRE, oldTitre, titre));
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
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.GRAPHIQUE__SOURCE, oldSource, source));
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
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.GRAPHIQUE__FICHIER_SORTIE, oldFichierSortie, fichierSortie));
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
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, VuePackage.GRAPHIQUE__FILTRE, oldFiltre, filtre));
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
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.GRAPHIQUE__FILTRE, oldFiltre, filtre));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object eGet(int featureID, boolean resolve, boolean coreType) {
		switch (featureID) {
			case VuePackage.GRAPHIQUE__TITRE:
				return getTitre();
			case VuePackage.GRAPHIQUE__SOURCE:
				return getSource();
			case VuePackage.GRAPHIQUE__FICHIER_SORTIE:
				return getFichierSortie();
			case VuePackage.GRAPHIQUE__FILTRE:
				if (resolve) return getFiltre();
				return basicGetFiltre();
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
			case VuePackage.GRAPHIQUE__TITRE:
				setTitre((String)newValue);
				return;
			case VuePackage.GRAPHIQUE__SOURCE:
				setSource((SourceNote)newValue);
				return;
			case VuePackage.GRAPHIQUE__FICHIER_SORTIE:
				setFichierSortie((String)newValue);
				return;
			case VuePackage.GRAPHIQUE__FILTRE:
				setFiltre((Requete)newValue);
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
			case VuePackage.GRAPHIQUE__TITRE:
				setTitre(TITRE_EDEFAULT);
				return;
			case VuePackage.GRAPHIQUE__SOURCE:
				setSource(SOURCE_EDEFAULT);
				return;
			case VuePackage.GRAPHIQUE__FICHIER_SORTIE:
				setFichierSortie(FICHIER_SORTIE_EDEFAULT);
				return;
			case VuePackage.GRAPHIQUE__FILTRE:
				setFiltre((Requete)null);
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
			case VuePackage.GRAPHIQUE__TITRE:
				return TITRE_EDEFAULT == null ? titre != null : !TITRE_EDEFAULT.equals(titre);
			case VuePackage.GRAPHIQUE__SOURCE:
				return source != SOURCE_EDEFAULT;
			case VuePackage.GRAPHIQUE__FICHIER_SORTIE:
				return FICHIER_SORTIE_EDEFAULT == null ? fichierSortie != null : !FICHIER_SORTIE_EDEFAULT.equals(fichierSortie);
			case VuePackage.GRAPHIQUE__FILTRE:
				return filtre != null;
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
		result.append(" (titre: ");
		result.append(titre);
		result.append(", source: ");
		result.append(source);
		result.append(", fichierSortie: ");
		result.append(fichierSortie);
		result.append(')');
		return result.toString();
	}

} //GraphiqueImpl
