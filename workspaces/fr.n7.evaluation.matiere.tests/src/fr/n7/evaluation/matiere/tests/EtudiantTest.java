/**
 */
package fr.n7.evaluation.matiere.tests;

import fr.n7.evaluation.matiere.Etudiant;
import fr.n7.evaluation.matiere.MatiereFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Etudiant</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class EtudiantTest extends PersonneTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(EtudiantTest.class);
	}

	/**
	 * Constructs a new Etudiant test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public EtudiantTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Etudiant test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected Etudiant getFixture() {
		return (Etudiant)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(MatiereFactory.eINSTANCE.createEtudiant());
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

} //EtudiantTest
