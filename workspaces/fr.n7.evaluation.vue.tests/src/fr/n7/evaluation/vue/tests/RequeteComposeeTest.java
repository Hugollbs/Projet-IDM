/**
 */
package fr.n7.evaluation.vue.tests;

import fr.n7.evaluation.vue.RequeteComposee;
import fr.n7.evaluation.vue.VueFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Requete Composee</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class RequeteComposeeTest extends RequeteTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(RequeteComposeeTest.class);
	}

	/**
	 * Constructs a new Requete Composee test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RequeteComposeeTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Requete Composee test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected RequeteComposee getFixture() {
		return (RequeteComposee)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(VueFactory.eINSTANCE.createRequeteComposee());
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

} //RequeteComposeeTest
