/**
 */
package fr.n7.evaluation.grille.tests;

import fr.n7.evaluation.grille.Critere;
import fr.n7.evaluation.grille.GrilleFactory;

import junit.framework.TestCase;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Critere</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class CritereTest extends TestCase {

	/**
	 * The fixture for this Critere test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Critere fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(CritereTest.class);
	}

	/**
	 * Constructs a new Critere test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public CritereTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Critere test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(Critere fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Critere test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Critere getFixture() {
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
		setFixture(GrilleFactory.eINSTANCE.createCritere());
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

} //CritereTest
