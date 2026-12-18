/**
 */
package fr.n7.evaluation.vue.impl;

import fr.n7.evaluation.vue.*;

import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EDataType;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.EPackage;

import org.eclipse.emf.ecore.impl.EFactoryImpl;

import org.eclipse.emf.ecore.plugin.EcorePlugin;

/**
 * <!-- begin-user-doc -->
 * An implementation of the model <b>Factory</b>.
 * <!-- end-user-doc -->
 * @generated
 */
public class VueFactoryImpl extends EFactoryImpl implements VueFactory {
	/**
	 * Creates the default factory implementation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static VueFactory init() {
		try {
			VueFactory theVueFactory = (VueFactory)EPackage.Registry.INSTANCE.getEFactory(VuePackage.eNS_URI);
			if (theVueFactory != null) {
				return theVueFactory;
			}
		}
		catch (Exception exception) {
			EcorePlugin.INSTANCE.log(exception);
		}
		return new VueFactoryImpl();
	}

	/**
	 * Creates an instance of the factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VueFactoryImpl() {
		super();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public EObject create(EClass eClass) {
		switch (eClass.getClassifierID()) {
			case VuePackage.VUE: return createVue();
			case VuePackage.REQUETE_SEUIL: return createRequeteSeuil();
			case VuePackage.REQUETE_ECART_MOYENNE: return createRequeteEcartMoyenne();
			case VuePackage.REQUETE_GROUPE: return createRequeteGroupe();
			case VuePackage.REQUETE_ABSENCE: return createRequeteAbsence();
			case VuePackage.REQUETE_COMPOSEE: return createRequeteComposee();
			case VuePackage.MISE_EN_EVIDENCE: return createMiseEnEvidence();
			case VuePackage.HISTOGRAMME: return createHistogramme();
			case VuePackage.SECTEURS: return createSecteurs();
			case VuePackage.FORMAT_EXPORT: return createFormatExport();
			case VuePackage.COLONNE_EXPORT: return createColonneExport();
			default:
				throw new IllegalArgumentException("The class '" + eClass.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object createFromString(EDataType eDataType, String initialValue) {
		switch (eDataType.getClassifierID()) {
			case VuePackage.SOURCE_NOTE:
				return createSourceNoteFromString(eDataType, initialValue);
			case VuePackage.COMPARATEUR:
				return createComparateurFromString(eDataType, initialValue);
			case VuePackage.OPERATEUR_LOGIQUE:
				return createOperateurLogiqueFromString(eDataType, initialValue);
			case VuePackage.COULEUR:
				return createCouleurFromString(eDataType, initialValue);
			case VuePackage.TYPE_COLONNE:
				return createTypeColonneFromString(eDataType, initialValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String convertToString(EDataType eDataType, Object instanceValue) {
		switch (eDataType.getClassifierID()) {
			case VuePackage.SOURCE_NOTE:
				return convertSourceNoteToString(eDataType, instanceValue);
			case VuePackage.COMPARATEUR:
				return convertComparateurToString(eDataType, instanceValue);
			case VuePackage.OPERATEUR_LOGIQUE:
				return convertOperateurLogiqueToString(eDataType, instanceValue);
			case VuePackage.COULEUR:
				return convertCouleurToString(eDataType, instanceValue);
			case VuePackage.TYPE_COLONNE:
				return convertTypeColonneToString(eDataType, instanceValue);
			default:
				throw new IllegalArgumentException("The datatype '" + eDataType.getName() + "' is not a valid classifier");
		}
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Vue createVue() {
		VueImpl vue = new VueImpl();
		return vue;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RequeteSeuil createRequeteSeuil() {
		RequeteSeuilImpl requeteSeuil = new RequeteSeuilImpl();
		return requeteSeuil;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RequeteEcartMoyenne createRequeteEcartMoyenne() {
		RequeteEcartMoyenneImpl requeteEcartMoyenne = new RequeteEcartMoyenneImpl();
		return requeteEcartMoyenne;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RequeteGroupe createRequeteGroupe() {
		RequeteGroupeImpl requeteGroupe = new RequeteGroupeImpl();
		return requeteGroupe;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RequeteAbsence createRequeteAbsence() {
		RequeteAbsenceImpl requeteAbsence = new RequeteAbsenceImpl();
		return requeteAbsence;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public RequeteComposee createRequeteComposee() {
		RequeteComposeeImpl requeteComposee = new RequeteComposeeImpl();
		return requeteComposee;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public MiseEnEvidence createMiseEnEvidence() {
		MiseEnEvidenceImpl miseEnEvidence = new MiseEnEvidenceImpl();
		return miseEnEvidence;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Histogramme createHistogramme() {
		HistogrammeImpl histogramme = new HistogrammeImpl();
		return histogramme;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Secteurs createSecteurs() {
		SecteursImpl secteurs = new SecteursImpl();
		return secteurs;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public FormatExport createFormatExport() {
		FormatExportImpl formatExport = new FormatExportImpl();
		return formatExport;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ColonneExport createColonneExport() {
		ColonneExportImpl colonneExport = new ColonneExportImpl();
		return colonneExport;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public SourceNote createSourceNoteFromString(EDataType eDataType, String initialValue) {
		SourceNote result = SourceNote.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertSourceNoteToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Comparateur createComparateurFromString(EDataType eDataType, String initialValue) {
		Comparateur result = Comparateur.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertComparateurToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public OperateurLogique createOperateurLogiqueFromString(EDataType eDataType, String initialValue) {
		OperateurLogique result = OperateurLogique.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertOperateurLogiqueToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public Couleur createCouleurFromString(EDataType eDataType, String initialValue) {
		Couleur result = Couleur.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertCouleurToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TypeColonne createTypeColonneFromString(EDataType eDataType, String initialValue) {
		TypeColonne result = TypeColonne.get(initialValue);
		if (result == null) throw new IllegalArgumentException("The value '" + initialValue + "' is not a valid enumerator of '" + eDataType.getName() + "'");
		return result;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public String convertTypeColonneToString(EDataType eDataType, Object instanceValue) {
		return instanceValue == null ? null : instanceValue.toString();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public VuePackage getVuePackage() {
		return (VuePackage)getEPackage();
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @deprecated
	 * @generated
	 */
	@Deprecated
	public static VuePackage getPackage() {
		return VuePackage.eINSTANCE;
	}

} //VueFactoryImpl
