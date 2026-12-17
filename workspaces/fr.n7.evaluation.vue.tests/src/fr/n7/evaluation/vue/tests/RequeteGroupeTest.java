/**
 */
package fr.n7.evaluation.vue.tests;

import fr.n7.evaluation.vue.RequeteGroupe;
import fr.n7.evaluation.vue.VueFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Requete Groupe</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class RequeteGroupeTest extends RequeteTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(RequeteGroupeTest.class);
	}

	/**
	 * Constructs a new Requete Groupe test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RequeteGroupeTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Requete Groupe test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected RequeteGroupe getFixture() {
		return (RequeteGroupe)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(VueFactory.eINSTANCE.createRequeteGroupe());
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

} //RequeteGroupeTest
