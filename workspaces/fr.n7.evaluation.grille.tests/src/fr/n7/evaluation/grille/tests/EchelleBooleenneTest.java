/**
 */
package fr.n7.evaluation.grille.tests;

import fr.n7.evaluation.grille.EchelleBooleenne;
import fr.n7.evaluation.grille.GrilleFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Echelle Booleenne</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class EchelleBooleenneTest extends EchelleTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(EchelleBooleenneTest.class);
	}

	/**
	 * Constructs a new Echelle Booleenne test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EchelleBooleenneTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Echelle Booleenne test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EchelleBooleenne getFixture() {
		return (EchelleBooleenne)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(GrilleFactory.eINSTANCE.createEchelleBooleenne());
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

} //EchelleBooleenneTest
