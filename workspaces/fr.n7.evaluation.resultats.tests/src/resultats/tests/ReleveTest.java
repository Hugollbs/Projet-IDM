/**
 */
package resultats.tests;

import junit.textui.TestRunner;

import matiere.tests.ElementsTest;

import resultats.Releve;
import resultats.ResultatsFactory;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Releve</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class ReleveTest extends ElementsTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(ReleveTest.class);
	}

	/**
	 * Constructs a new Releve test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ReleveTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Releve test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected Releve getFixture() {
		return (Releve)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(ResultatsFactory.eINSTANCE.createReleve());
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

} //ReleveTest
