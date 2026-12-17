/**
 */
package fr.n7.evaluation.resultats.tests;

import fr.n7.evaluation.resultats.ResultatsFactory;
import fr.n7.evaluation.resultats.Traitement;

import junit.framework.TestCase;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Traitement</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class TraitementTest extends TestCase {

	/**
	 * The fixture for this Traitement test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Traitement fixture = null;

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
	 * Sets the fixture for this Traitement test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(Traitement fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Traitement test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Traitement getFixture() {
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
