/**
 */
package fr.n7.evaluation.matiere.tests;

import fr.n7.evaluation.matiere.Intervenant;
import fr.n7.evaluation.matiere.MatiereFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Intervenant</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class IntervenantTest extends PersonneTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(IntervenantTest.class);
	}

	/**
	 * Constructs a new Intervenant test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public IntervenantTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Intervenant test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected Intervenant getFixture() {
		return (Intervenant)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(MatiereFactory.eINSTANCE.createIntervenant());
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

} //IntervenantTest
