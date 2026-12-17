/**
 */
package fr.n7.evaluation.grille.tests;

import fr.n7.evaluation.grille.Grille;
import fr.n7.evaluation.grille.GrilleFactory;

import junit.framework.TestCase;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Grille</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class GrilleTest extends TestCase {

	/**
	 * The fixture for this Grille test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Grille fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(GrilleTest.class);
	}

	/**
	 * Constructs a new Grille test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public GrilleTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Grille test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(Grille fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Grille test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Grille getFixture() {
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
		setFixture(GrilleFactory.eINSTANCE.createGrille());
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

} //GrilleTest
