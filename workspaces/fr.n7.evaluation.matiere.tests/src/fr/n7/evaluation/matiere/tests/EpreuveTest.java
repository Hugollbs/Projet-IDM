/**
 */
package fr.n7.evaluation.matiere.tests;

import fr.n7.evaluation.matiere.Epreuve;
import fr.n7.evaluation.matiere.MatiereFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Epreuve</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class EpreuveTest extends ElementsTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(EpreuveTest.class);
	}

	/**
	 * Constructs a new Epreuve test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EpreuveTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Epreuve test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected Epreuve getFixture() {
		return (Epreuve)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(MatiereFactory.eINSTANCE.createEpreuve());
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

} //EpreuveTest
