/**
 */
package resultats.tests;

import junit.textui.TestRunner;

import matiere.tests.ElementsTest;

import resultats.ResultatsFactory;
import resultats.Traitement;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Traitement</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class TraitementTest extends ElementsTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(TraitementTest.class);
	}

	/**
	 * Constructs a new Traitement test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public TraitementTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Traitement test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected Traitement getFixture() {
		return (Traitement)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(ResultatsFactory.eINSTANCE.createTraitement());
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

} //TraitementTest
