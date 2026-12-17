/**
 */
package fr.n7.evaluation.resultats.tests;

import fr.n7.evaluation.resultats.ResultatEtudiant;
import fr.n7.evaluation.resultats.ResultatsFactory;

import junit.framework.TestCase;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Resultat Etudiant</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class ResultatEtudiantTest extends TestCase {

	/**
	 * The fixture for this Resultat Etudiant test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ResultatEtudiant fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(ResultatEtudiantTest.class);
	}

	/**
	 * Constructs a new Resultat Etudiant test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public ResultatEtudiantTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Resultat Etudiant test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(ResultatEtudiant fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Resultat Etudiant test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected ResultatEtudiant getFixture() {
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
		setFixture(ResultatsFactory.eINSTANCE.createResultatEtudiant());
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

} //ResultatEtudiantTest
