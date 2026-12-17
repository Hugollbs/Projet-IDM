/**
 */
package fr.n7.evaluation.vue.tests;

import fr.n7.evaluation.vue.Secteurs;
import fr.n7.evaluation.vue.VueFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Secteurs</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class SecteursTest extends GraphiqueTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(SecteursTest.class);
	}

	/**
	 * Constructs a new Secteurs test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public SecteursTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Secteurs test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected Secteurs getFixture() {
		return (Secteurs)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(VueFactory.eINSTANCE.createSecteurs());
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

} //SecteursTest
