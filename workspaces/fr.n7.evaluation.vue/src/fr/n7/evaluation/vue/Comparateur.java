/**
 */
package fr.n7.evaluation.vue;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Comparateur</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see fr.n7.evaluation.vue.VuePackage#getComparateur()
 * @model
 * @generated
 */
public enum Comparateur implements Enumerator {
	/**
	 * The '<em><b>Inferieur</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #INFERIEUR_VALUE
	 * @generated
	 * @ordered
	 */
	INFERIEUR(0, "inferieur", "inferieur"),

	/**
	 * The '<em><b>Inferieur Ou Egal</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #INFERIEUR_OU_EGAL_VALUE
	 * @generated
	 * @ordered
	 */
	INFERIEUR_OU_EGAL(1, "inferieurOuEgal", "inferieurOuEgal"),

	/**
	 * The '<em><b>Egal</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #EGAL_VALUE
	 * @generated
	 * @ordered
	 */
	EGAL(2, "egal", "egal"),

	/**
	 * The '<em><b>Superieur Ou Egal</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SUPERIEUR_OU_EGAL_VALUE
	 * @generated
	 * @ordered
	 */
	SUPERIEUR_OU_EGAL(3, "superieurOuEgal", "superieurOuEgal"),

	/**
	 * The '<em><b>Superieur</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SUPERIEUR_VALUE
	 * @generated
	 * @ordered
	 */
	SUPERIEUR(4, "superieur", "superieur");

	/**
	 * The '<em><b>Inferieur</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #INFERIEUR
	 * @model name="inferieur"
	 * @generated
	 * @ordered
	 */
	public static final int INFERIEUR_VALUE = 0;

	/**
	 * The '<em><b>Inferieur Ou Egal</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #INFERIEUR_OU_EGAL
	 * @model name="inferieurOuEgal"
	 * @generated
	 * @ordered
	 */
	public static final int INFERIEUR_OU_EGAL_VALUE = 1;

	/**
	 * The '<em><b>Egal</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #EGAL
	 * @model name="egal"
	 * @generated
	 * @ordered
	 */
	public static final int EGAL_VALUE = 2;

	/**
	 * The '<em><b>Superieur Ou Egal</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SUPERIEUR_OU_EGAL
	 * @model name="superieurOuEgal"
	 * @generated
	 * @ordered
	 */
	public static final int SUPERIEUR_OU_EGAL_VALUE = 3;

	/**
	 * The '<em><b>Superieur</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #SUPERIEUR
	 * @model name="superieur"
	 * @generated
	 * @ordered
	 */
	public static final int SUPERIEUR_VALUE = 4;

	/**
	 * An array of all the '<em><b>Comparateur</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final Comparateur[] VALUES_ARRAY =
		new Comparateur[] {
			INFERIEUR,
			INFERIEUR_OU_EGAL,
			EGAL,
			SUPERIEUR_OU_EGAL,
			SUPERIEUR,
		};

	/**
	 * A public read-only list of all the '<em><b>Comparateur</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<Comparateur> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Comparateur</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static Comparateur get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			Comparateur result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Comparateur</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static Comparateur getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			Comparateur result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Comparateur</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static Comparateur get(int value) {
		switch (value) {
			case INFERIEUR_VALUE: return INFERIEUR;
			case INFERIEUR_OU_EGAL_VALUE: return INFERIEUR_OU_EGAL;
			case EGAL_VALUE: return EGAL;
			case SUPERIEUR_OU_EGAL_VALUE: return SUPERIEUR_OU_EGAL;
			case SUPERIEUR_VALUE: return SUPERIEUR;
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
	private Comparateur(int value, String name, String literal) {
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
	
} //Comparateur
