/**
 */
package fr.n7.evaluation.vue.impl;

import fr.n7.evaluation.matiere.impl.ElementsImpl;

import fr.n7.evaluation.resultats.Releve;

import fr.n7.evaluation.vue.FormatExport;
import fr.n7.evaluation.vue.Graphique;
import fr.n7.evaluation.vue.MiseEnEvidence;
import fr.n7.evaluation.vue.Requete;
import fr.n7.evaluation.vue.Vue;
import fr.n7.evaluation.vue.VuePackage;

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
 * An implementation of the model object '<em><b>Vue</b></em>'.
 * <!-- end-user-doc -->
 * <p>
 * The following features are implemented:
 * </p>
 * <ul>
 *   <li>{@link fr.n7.evaluation.vue.impl.VueImpl#getNom <em>Nom</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.VueImpl#getReleve <em>Releve</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.VueImpl#getRequetes <em>Requetes</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.VueImpl#getMiseEnEvidence <em>Mise En Evidence</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.VueImpl#getGraphiques <em>Graphiques</em>}</li>
 *   <li>{@link fr.n7.evaluation.vue.impl.VueImpl#getFormatsExport <em>Formats Export</em>}</li>
 * </ul>
 *
 * @generated
 */
public class VueImpl extends ElementsImpl implements Vue {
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
	 * The cached value of the '{@link #getReleve() <em>Releve</em>}' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getReleve()
	 * @generated
	 * @ordered
	 */
	protected Releve releve;

	/**
	 * The cached value of the '{@link #getRequetes() <em>Requetes</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getRequetes()
	 * @generated
	 * @ordered
	 */
	protected EList<Requete> requetes;

	/**
	 * The cached value of the '{@link #getMiseEnEvidence() <em>Mise En Evidence</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getMiseEnEvidence()
	 * @generated
	 * @ordered
	 */
	protected EList<MiseEnEvidence> miseEnEvidence;

	/**
	 * The cached value of the '{@link #getGraphiques() <em>Graphiques</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getGraphiques()
	 * @generated
	 * @ordered
	 */
	protected EList<Graphique> graphiques;

	/**
	 * The cached value of the '{@link #getFormatsExport() <em>Formats Export</em>}' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #getFormatsExport()
	 * @generated
	 * @ordered
	 */
	protected EList<FormatExport> formatsExport;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected VueImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EClass eStaticClass() {
		return VuePackage.Literals.VUE;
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
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.VUE__NOM, oldNom, nom));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Releve getReleve() {
		if (releve != null && releve.eIsProxy()) {
			InternalEObject oldReleve = (InternalEObject)releve;
			releve = (Releve)eResolveProxy(oldReleve);
			if (releve != oldReleve) {
				if (eNotificationRequired())
					eNotify(new ENotificationImpl(this, Notification.RESOLVE, VuePackage.VUE__RELEVE, oldReleve, releve));
			}
		}
		return releve;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Releve basicGetReleve() {
		return releve;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void setReleve(Releve newReleve) {
		Releve oldReleve = releve;
		releve = newReleve;
		if (eNotificationRequired())
			eNotify(new ENotificationImpl(this, Notification.SET, VuePackage.VUE__RELEVE, oldReleve, releve));
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Requete> getRequetes() {
		if (requetes == null) {
			requetes = new EObjectContainmentEList<Requete>(Requete.class, this, VuePackage.VUE__REQUETES);
		}
		return requetes;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<MiseEnEvidence> getMiseEnEvidence() {
		if (miseEnEvidence == null) {
			miseEnEvidence = new EObjectContainmentEList<MiseEnEvidence>(MiseEnEvidence.class, this, VuePackage.VUE__MISE_EN_EVIDENCE);
		}
		return miseEnEvidence;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<Graphique> getGraphiques() {
		if (graphiques == null) {
			graphiques = new EObjectContainmentEList<Graphique>(Graphique.class, this, VuePackage.VUE__GRAPHIQUES);
		}
		return graphiques;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EList<FormatExport> getFormatsExport() {
		if (formatsExport == null) {
			formatsExport = new EObjectContainmentEList<FormatExport>(FormatExport.class, this, VuePackage.VUE__FORMATS_EXPORT);
		}
		return formatsExport;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public NotificationChain eInverseRemove(InternalEObject otherEnd, int featureID, NotificationChain msgs) {
		switch (featureID) {
			case VuePackage.VUE__REQUETES:
				return ((InternalEList<?>)getRequetes()).basicRemove(otherEnd, msgs);
			case VuePackage.VUE__MISE_EN_EVIDENCE:
				return ((InternalEList<?>)getMiseEnEvidence()).basicRemove(otherEnd, msgs);
			case VuePackage.VUE__GRAPHIQUES:
				return ((InternalEList<?>)getGraphiques()).basicRemove(otherEnd, msgs);
			case VuePackage.VUE__FORMATS_EXPORT:
				return ((InternalEList<?>)getFormatsExport()).basicRemove(otherEnd, msgs);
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
			case VuePackage.VUE__NOM:
				return getNom();
			case VuePackage.VUE__RELEVE:
				if (resolve) return getReleve();
				return basicGetReleve();
			case VuePackage.VUE__REQUETES:
				return getRequetes();
			case VuePackage.VUE__MISE_EN_EVIDENCE:
				return getMiseEnEvidence();
			case VuePackage.VUE__GRAPHIQUES:
				return getGraphiques();
			case VuePackage.VUE__FORMATS_EXPORT:
				return getFormatsExport();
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
			case VuePackage.VUE__NOM:
				setNom((String)newValue);
				return;
			case VuePackage.VUE__RELEVE:
				setReleve((Releve)newValue);
				return;
			case VuePackage.VUE__REQUETES:
				getRequetes().clear();
				getRequetes().addAll((Collection<? extends Requete>)newValue);
				return;
			case VuePackage.VUE__MISE_EN_EVIDENCE:
				getMiseEnEvidence().clear();
				getMiseEnEvidence().addAll((Collection<? extends MiseEnEvidence>)newValue);
				return;
			case VuePackage.VUE__GRAPHIQUES:
				getGraphiques().clear();
				getGraphiques().addAll((Collection<? extends Graphique>)newValue);
				return;
			case VuePackage.VUE__FORMATS_EXPORT:
				getFormatsExport().clear();
				getFormatsExport().addAll((Collection<? extends FormatExport>)newValue);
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
			case VuePackage.VUE__NOM:
				setNom(NOM_EDEFAULT);
				return;
			case VuePackage.VUE__RELEVE:
				setReleve((Releve)null);
				return;
			case VuePackage.VUE__REQUETES:
				getRequetes().clear();
				return;
			case VuePackage.VUE__MISE_EN_EVIDENCE:
				getMiseEnEvidence().clear();
				return;
			case VuePackage.VUE__GRAPHIQUES:
				getGraphiques().clear();
				return;
			case VuePackage.VUE__FORMATS_EXPORT:
				getFormatsExport().clear();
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
			case VuePackage.VUE__NOM:
				return NOM_EDEFAULT == null ? nom != null : !NOM_EDEFAULT.equals(nom);
			case VuePackage.VUE__RELEVE:
				return releve != null;
			case VuePackage.VUE__REQUETES:
				return requetes != null && !requetes.isEmpty();
			case VuePackage.VUE__MISE_EN_EVIDENCE:
				return miseEnEvidence != null && !miseEnEvidence.isEmpty();
			case VuePackage.VUE__GRAPHIQUES:
				return graphiques != null && !graphiques.isEmpty();
			case VuePackage.VUE__FORMATS_EXPORT:
				return formatsExport != null && !formatsExport.isEmpty();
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

} //VueImpl
