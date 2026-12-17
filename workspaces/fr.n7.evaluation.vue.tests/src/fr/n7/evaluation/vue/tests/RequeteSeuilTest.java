/**
 */
package fr.n7.evaluation.vue.tests;

import fr.n7.evaluation.vue.RequeteSeuil;
import fr.n7.evaluation.vue.VueFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Requete Seuil</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class RequeteSeuilTest extends RequeteTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(RequeteSeuilTest.class);
	}

	/**
	 * Constructs a new Requete Seuil test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RequeteSeuilTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Requete Seuil test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected RequeteSeuil getFixture() {
		return (RequeteSeuil)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(VueFactory.eINSTANCE.createRequeteSeuil());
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

} //RequeteSeuilTest
