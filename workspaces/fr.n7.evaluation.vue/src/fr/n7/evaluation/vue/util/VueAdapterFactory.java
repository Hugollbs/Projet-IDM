/**
 */
package fr.n7.evaluation.vue.util;

import fr.n7.evaluation.matiere.Elements;

import fr.n7.evaluation.vue.*;

import org.eclipse.emf.common.notify.Adapter;
import org.eclipse.emf.common.notify.Notifier;

import org.eclipse.emf.common.notify.impl.AdapterFactoryImpl;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * The <b>Adapter Factory</b> for the model.
 * It provides an adapter <code>createXXX</code> method for each class of the model.
 * <!-- end-user-doc -->
 * @see fr.n7.evaluation.vue.VuePackage
 * @generated
 */
public class VueAdapterFactory extends AdapterFactoryImpl {
	/**
	 * The cached model package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static VuePackage modelPackage;

	/**
	 * Creates an instance of the adapter factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VueAdapterFactory() {
		if (modelPackage == null) {
			modelPackage = VuePackage.eINSTANCE;
		}
	}

	/**
	 * Returns whether this factory is applicable for the type of the object.
	 * <!-- begin-user-doc -->
	 * This implementation returns <code>true</code> if the object is either the model's package or is an instance object of the model.
	 * <!-- end-user-doc -->
	 * @return whether this factory is applicable for the type of the object.
	 * @generated
	 */
	@Override
	public boolean isFactoryForType(Object object) {
		if (object == modelPackage) {
			return true;
		}
		if (object instanceof EObject) {
			return ((EObject)object).eClass().getEPackage() == modelPackage;
		}
		return false;
	}

	/**
	 * The switch that delegates to the <code>createXXX</code> methods.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected VueSwitch<Adapter> modelSwitch =
		new VueSwitch<Adapter>() {
			@Override
			public Adapter caseVue(Vue object) {
				return createVueAdapter();
			}
			@Override
			public Adapter caseRequete(Requete object) {
				return createRequeteAdapter();
			}
			@Override
			public Adapter caseRequeteSeuil(RequeteSeuil object) {
				return createRequeteSeuilAdapter();
			}
			@Override
			public Adapter caseRequeteEcartMoyenne(RequeteEcartMoyenne object) {
				return createRequeteEcartMoyenneAdapter();
			}
			@Override
			public Adapter caseRequeteGroupe(RequeteGroupe object) {
				return createRequeteGroupeAdapter();
			}
			@Override
			public Adapter caseRequeteAbsence(RequeteAbsence object) {
				return createRequeteAbsenceAdapter();
			}
			@Override
			public Adapter caseRequeteComposee(RequeteComposee object) {
				return createRequeteComposeeAdapter();
			}
			@Override
			public Adapter caseMiseEnEvidence(MiseEnEvidence object) {
				return createMiseEnEvidenceAdapter();
			}
			@Override
			public Adapter caseGraphique(Graphique object) {
				return createGraphiqueAdapter();
			}
			@Override
			public Adapter caseHistogramme(Histogramme object) {
				return createHistogrammeAdapter();
			}
			@Override
			public Adapter caseSecteurs(Secteurs object) {
				return createSecteursAdapter();
			}
			@Override
			public Adapter caseFormatExport(FormatExport object) {
				return createFormatExportAdapter();
			}
			@Override
			public Adapter caseColonneExport(ColonneExport object) {
				return createColonneExportAdapter();
			}
			@Override
			public Adapter caseElements(Elements object) {
				return createElementsAdapter();
			}
			@Override
			public Adapter defaultCase(EObject object) {
				return createEObjectAdapter();
			}
		};

	/**
	 * Creates an adapter for the <code>target</code>.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param target the object to adapt.
	 * @return the adapter for the <code>target</code>.
	 * @generated
	 */
	@Override
	public Adapter createAdapter(Notifier target) {
		return modelSwitch.doSwitch((EObject)target);
	}


	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.vue.Vue <em>Vue</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.vue.Vue
	 * @generated
	 */
	public Adapter createVueAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.vue.Requete <em>Requete</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.vue.Requete
	 * @generated
	 */
	public Adapter createRequeteAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.vue.RequeteSeuil <em>Requete Seuil</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.vue.RequeteSeuil
	 * @generated
	 */
	public Adapter createRequeteSeuilAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.vue.RequeteEcartMoyenne <em>Requete Ecart Moyenne</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.vue.RequeteEcartMoyenne
	 * @generated
	 */
	public Adapter createRequeteEcartMoyenneAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.vue.RequeteGroupe <em>Requete Groupe</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.vue.RequeteGroupe
	 * @generated
	 */
	public Adapter createRequeteGroupeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.vue.RequeteAbsence <em>Requete Absence</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.vue.RequeteAbsence
	 * @generated
	 */
	public Adapter createRequeteAbsenceAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.vue.RequeteComposee <em>Requete Composee</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.vue.RequeteComposee
	 * @generated
	 */
	public Adapter createRequeteComposeeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.vue.MiseEnEvidence <em>Mise En Evidence</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.vue.MiseEnEvidence
	 * @generated
	 */
	public Adapter createMiseEnEvidenceAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.vue.Graphique <em>Graphique</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.vue.Graphique
	 * @generated
	 */
	public Adapter createGraphiqueAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.vue.Histogramme <em>Histogramme</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.vue.Histogramme
	 * @generated
	 */
	public Adapter createHistogrammeAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.vue.Secteurs <em>Secteurs</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.vue.Secteurs
	 * @generated
	 */
	public Adapter createSecteursAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.vue.FormatExport <em>Format Export</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.vue.FormatExport
	 * @generated
	 */
	public Adapter createFormatExportAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.vue.ColonneExport <em>Colonne Export</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.vue.ColonneExport
	 * @generated
	 */
	public Adapter createColonneExportAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.matiere.Elements <em>Elements</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.matiere.Elements
	 * @generated
	 */
	public Adapter createElementsAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for the default case.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @generated
	 */
	public Adapter createEObjectAdapter() {
		return null;
	}

} //VueAdapterFactory
