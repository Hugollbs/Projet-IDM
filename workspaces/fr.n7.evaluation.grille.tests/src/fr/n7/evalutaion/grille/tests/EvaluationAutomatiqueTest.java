/**
 */
package fr.n7.evalutaion.grille.tests;

import fr.n7.evalutaion.grille.EvaluationAutomatique;
import fr.n7.evalutaion.grille.GrilleFactory;

import junit.framework.TestCase;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Evaluation Automatique</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class EvaluationAutomatiqueTest extends TestCase {

	/**
	 * The fixture for this Evaluation Automatique test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EvaluationAutomatique fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(EvaluationAutomatiqueTest.class);
	}

	/**
	 * Constructs a new Evaluation Automatique test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EvaluationAutomatiqueTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Evaluation Automatique test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(EvaluationAutomatique fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Evaluation Automatique test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected EvaluationAutomatique getFixture() {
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
		setFixture(GrilleFactory.eINSTANCE.createEvaluationAutomatique());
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

} //EvaluationAutomatiqueTest
