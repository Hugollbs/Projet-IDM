/**
 */
package fr.n7.evaluation.grille.tests;

import fr.n7.evaluation.grille.EchelleIntervalle;
import fr.n7.evaluation.grille.GrilleFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Echelle Intervalle</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class EchelleIntervalleTest extends EchelleTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(EchelleIntervalleTest.class);
	}

	/**
	 * Constructs a new Echelle Intervalle test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EchelleIntervalleTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Echelle Intervalle test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EchelleIntervalle getFixture() {
		return (EchelleIntervalle)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(GrilleFactory.eINSTANCE.createEchelleIntervalle());
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#tearDown()
	 * @generated
	 */
	@Override
	protected void tearDown() throws Exception {
		setFixture(null);
	}

} //EchelleIntervalleTest
