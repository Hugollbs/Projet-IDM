/**
 */
package fr.n7.evaluation.matiere.tests;

import fr.n7.evaluation.matiere.MatiereFactory;
import fr.n7.evaluation.matiere.MetaDonnee;

import junit.framework.TestCase;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Meta Donnee</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class MetaDonneeTest extends TestCase {

	/**
	 * The fixture for this Meta Donnee test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MetaDonnee fixture = null;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(MetaDonneeTest.class);
	}

	/**
	 * Constructs a new Meta Donnee test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public MetaDonneeTest(String name) {
		super(name);
	}

	/**
	 * Sets the fixture for this Meta Donnee test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void setFixture(MetaDonnee fixture) {
		this.fixture = fixture;
	}

	/**
	 * Returns the fixture for this Meta Donnee test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected MetaDonnee getFixture() {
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
		setFixture(MatiereFactory.eINSTANCE.createMetaDonnee());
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

} //MetaDonneeTest
