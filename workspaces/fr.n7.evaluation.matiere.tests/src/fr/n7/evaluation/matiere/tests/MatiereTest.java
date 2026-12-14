/**
 */
package fr.n7.evaluation.matiere.tests;

import fr.n7.evaluation.matiere.Matiere;
import fr.n7.evaluation.matiere.MatiereFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Matiere</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class MatiereTest extends ElementsTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(MatiereTest.class);
	}

	/**
	 * Constructs a new Matiere test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MatiereTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Matiere test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected Matiere getFixture() {
		return (Matiere)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(MatiereFactory.eINSTANCE.createMatiere());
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

} //MatiereTest
