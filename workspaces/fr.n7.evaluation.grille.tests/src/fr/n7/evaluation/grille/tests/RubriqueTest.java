/**
 */
package fr.n7.evaluation.grille.tests;

import fr.n7.evaluation.grille.GrilleFactory;
import fr.n7.evaluation.grille.Rubrique;

import junit.framework.TestCase;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Rubrique</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class RubriqueTest extends TestCase {

	/**
	 * The fixture for this Rubrique test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Rubrique fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(RubriqueTest.class);
	}

	/**
	 * Constructs a new Rubrique test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public RubriqueTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Rubrique test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(Rubrique fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Rubrique test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Rubrique getFixture() {
		return fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(GrilleFactory.eINSTANCE.createRubrique());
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

} //RubriqueTest
