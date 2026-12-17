/**
 */
package fr.n7.evaluation.resultats.tests;

import fr.n7.evaluation.resultats.ResultatsFactory;
import fr.n7.evaluation.resultats.Statistiques;

import junit.framework.TestCase;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Statistiques</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class StatistiquesTest extends TestCase {

	/**
	 * The fixture for this Statistiques test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Statistiques fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(StatistiquesTest.class);
	}

	/**
	 * Constructs a new Statistiques test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public StatistiquesTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Statistiques test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(Statistiques fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Statistiques test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected Statistiques getFixture() {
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
		setFixture(ResultatsFactory.eINSTANCE.createStatistiques());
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

} //StatistiquesTest
