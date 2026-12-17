/**
 */
package fr.n7.evaluation.vue.tests;

import fr.n7.evaluation.vue.Histogramme;
import fr.n7.evaluation.vue.VueFactory;

import junit.textui.TestRunner;

/**
 * <!-- begin-user-doc -->
 * A test case for the model object '<em><b>Histogramme</b></em>'.
 * <!-- end-user-doc -->
 * @generated
 */
public class HistogrammeTest extends GraphiqueTest {

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static void main(String[] args) {
		TestRunner.run(HistogrammeTest.class);
	}

	/**
	 * Constructs a new Histogramme test case with the given name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public HistogrammeTest(String name) {
		super(name);
	}

	/**
	 * Returns the fixture for this Histogramme test case.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected Histogramme getFixture() {
		return (Histogramme)fixture;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see junit.framework.TestCase#setUp()
	 * @generated
	 */
	@Override
	protected void setUp() throws Exception {
		setFixture(VueFactory.eINSTANCE.createHistogramme());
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

} //HistogrammeTest
