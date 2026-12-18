/**
 */
package fr.n7.evaluation.vue.tests;

import fr.n7.evaluation.vue.RequeteEcartMoyenne;
import fr.n7.evaluation.vue.VueFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Requete Ecart Moyenne</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class RequeteEcartMoyenneTest extends RequeteTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(RequeteEcartMoyenneTest.class);
	}

	/**
	 * Constructs a new Requete Ecart Moyenne test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RequeteEcartMoyenneTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Requete Ecart Moyenne test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected RequeteEcartMoyenne getFixture() {
		return (RequeteEcartMoyenne)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(VueFactory.eINSTANCE.createRequeteEcartMoyenne());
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

} //RequeteEcartMoyenneTest
