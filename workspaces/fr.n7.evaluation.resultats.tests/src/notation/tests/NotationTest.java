/**
 */
package notation.tests;

import junit.textui.TestRunner;

import matiere.tests.ElementsTest;

import notation.Notation;
import notation.NotationFactory;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Notation</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class NotationTest extends ElementsTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(NotationTest.class);
	}

	/**
	 * Constructs a new Notation test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public NotationTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Notation test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected Notation getFixture() {
		return (Notation)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(NotationFactory.eINSTANCE.createNotation());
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

} //NotationTest
