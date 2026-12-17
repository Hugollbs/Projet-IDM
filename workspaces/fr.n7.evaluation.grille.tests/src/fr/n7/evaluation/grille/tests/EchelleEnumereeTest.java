/**
 */
package fr.n7.evaluation.grille.tests;

import fr.n7.evaluation.grille.EchelleEnumeree;
import fr.n7.evaluation.grille.GrilleFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Echelle Enumeree</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class EchelleEnumereeTest extends EchelleTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(EchelleEnumereeTest.class);
	}

	/**
	 * Constructs a new Echelle Enumeree test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EchelleEnumereeTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Echelle Enumeree test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EchelleEnumeree getFixture() {
		return (EchelleEnumeree)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(GrilleFactory.eINSTANCE.createEchelleEnumeree());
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

} //EchelleEnumereeTest
