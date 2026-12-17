/**
 */
package fr.n7.evaluation.resultats;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Origine Note</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see fr.n7.evaluation.resultats.ResultatsPackage#getOrigineNote()
 * @model
 * @generated
 */
public enum OrigineNote implements Enumerator {
	/**
	 * The '<em><b>Initiale</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #INITIALE_VALUE
	 * @generated
	 * @ordered
	 */
	INITIALE(0, "initiale", "initiale"),

	/**
	 * The '<em><b>Ajustement Manuel</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #AJUSTEMENT_MANUEL_VALUE
	 * @generated
	 * @ordered
	 */
	AJUSTEMENT_MANUEL(1, "ajustementManuel", "ajustementManuel"),

	/**
	 * The '<em><b>Traitement</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TRAITEMENT_VALUE
	 * @generated
	 * @ordered
	 */
	TRAITEMENT(2, "traitement", "traitement");

	/**
	 * The '<em><b>Initiale</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #INITIALE
	 * @model name="initiale"
	 * @generated
	 * @ordered
	 */
	public static final int INITIALE_VALUE = 0;

	/**
	 * The '<em><b>Ajustement Manuel</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #AJUSTEMENT_MANUEL
	 * @model name="ajustementManuel"
	 * @generated
	 * @ordered
	 */
	public static final int AJUSTEMENT_MANUEL_VALUE = 1;

	/**
	 * The '<em><b>Traitement</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #TRAITEMENT
	 * @model name="traitement"
	 * @generated
	 * @ordered
	 */
	public static final int TRAITEMENT_VALUE = 2;

	/**
	 * An array of all the '<em><b>Origine Note</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final OrigineNote[] VALUES_ARRAY =
		new OrigineNote[] {
			INITIALE,
			AJUSTEMENT_MANUEL,
			TRAITEMENT,
		};

	/**
	 * A public read-only list of all the '<em><b>Origine Note</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<OrigineNote> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Origine Note</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static OrigineNote get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			OrigineNote result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Origine Note</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static OrigineNote getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			OrigineNote result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Origine Note</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static OrigineNote get(int value) {
		switch (value) {
			case INITIALE_VALUE: return INITIALE;
			case AJUSTEMENT_MANUEL_VALUE: return AJUSTEMENT_MANUEL;
			case TRAITEMENT_VALUE: return TRAITEMENT;
		}
		return null;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final int value;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String name;

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private final String literal;

	/**
	 * Only this class can construct instances.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private OrigineNote(int value, String name, String literal) {
		this.value = value;
		this.name = name;
		this.literal = literal;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public int getValue() {
	  return value;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getName() {
	  return name;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getLiteral() {
	  return literal;
	}

	/**
	 * Returns the literal value of the enumerator, which is its string representation.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String toString() {
		return literal;
	}
	
} //OrigineNote
