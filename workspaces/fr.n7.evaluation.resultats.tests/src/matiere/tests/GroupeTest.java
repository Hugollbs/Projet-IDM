/**
 */
package matiere.tests;

import junit.textui.TestRunner;

import matiere.Groupe;
import matiere.MatiereFactory;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Groupe</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class GroupeTest extends ElementsTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(GroupeTest.class);
	}

	/**
	 * Constructs a new Groupe test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public GroupeTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Groupe test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected Groupe getFixture() {
		return (Groupe)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(MatiereFactory.eINSTANCE.createGroupe());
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

} //GroupeTest
