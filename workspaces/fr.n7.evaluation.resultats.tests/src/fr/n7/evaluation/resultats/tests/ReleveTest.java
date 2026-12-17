/**
 */
package fr.n7.evaluation.resultats.tests;

import fr.n7.evaluation.resultats.Releve;
import fr.n7.evaluation.resultats.ResultatsFactory;

import junit.framework.TestCase;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Releve</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class ReleveTest extends TestCase {

	/**
	 * The fixture for this Releve test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Releve fixture = null;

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
	 * Sets the fixture for this Releve test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(Releve fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Releve test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Releve getFixture() {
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
