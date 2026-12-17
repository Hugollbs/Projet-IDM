/**
 */
package fr.n7.evaluation.resultats.util;

import fr.n7.evaluation.matiere.Elements;

import fr.n7.evaluation.resultats.*;

import org.eclipse.emf.common.notify.Adapter;
import org.eclipse.emf.common.notify.Notifier;

import org.eclipse.emf.common.notify.impl.AdapterFactoryImpl;

import org.eclipse.emf.ecore.EObject;

/**
 * <!-- begin-user-doc -->
 * The <b>Adapter Factory</b> for the model.
 * It provides an adapter <code>createXXX</code> method for each class of the model.
 * <!-- end-user-doc -->
 * @see fr.n7.evaluation.resultats.ResultatsPackage
 * @generated
 */
public class ResultatsAdapterFactory extends AdapterFactoryImpl {
	/**
	 * The cached model package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected static ResultatsPackage modelPackage;

	/**
	 * Creates an instance of the adapter factory.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ResultatsAdapterFactory() {
		if (modelPackage == null) {
			modelPackage = ResultatsPackage.eINSTANCE;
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
	protected ResultatsSwitch<Adapter> modelSwitch =
		new ResultatsSwitch<Adapter>() {
			@Override
			public Adapter caseReleve(Releve object) {
				return createReleveAdapter();
			}
			@Override
			public Adapter caseResultatEtudiant(ResultatEtudiant object) {
				return createResultatEtudiantAdapter();
			}
			@Override
			public Adapter caseNote(Note object) {
				return createNoteAdapter();
			}
			@Override
			public Adapter caseTraitement(Traitement object) {
				return createTraitementAdapter();
			}
			@Override
			public Adapter caseStatistiques(Statistiques object) {
				return createStatistiquesAdapter();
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
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.resultats.Releve <em>Releve</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.resultats.Releve
	 * @generated
	 */
	public Adapter createReleveAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.resultats.ResultatEtudiant <em>Resultat Etudiant</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.resultats.ResultatEtudiant
	 * @generated
	 */
	public Adapter createResultatEtudiantAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.resultats.Note <em>Note</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.resultats.Note
	 * @generated
	 */
	public Adapter createNoteAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.resultats.Traitement <em>Traitement</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.resultats.Traitement
	 * @generated
	 */
	public Adapter createTraitementAdapter() {
		return null;
	}

	/**
	 * Creates a new adapter for an object of class '{@link fr.n7.evaluation.resultats.Statistiques <em>Statistiques</em>}'.
	 * <!-- begin-user-doc -->
	 * This default implementation returns null so that we can easily ignore cases;
	 * it's useful to ignore a case when inheritance will catch all the cases anyway.
	 * <!-- end-user-doc -->
	 * @return the new adapter.
	 * @see fr.n7.evaluation.resultats.Statistiques
	 * @generated
	 */
	public Adapter createStatistiquesAdapter() {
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

} //ResultatsAdapterFactory
