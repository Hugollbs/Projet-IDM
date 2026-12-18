/**
 */
package fr.n7.evaluation.vue;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Couleur</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see fr.n7.evaluation.vue.VuePackage#getCouleur()
 * @model
 * @generated
 */
public enum Couleur implements Enumerator {
	/**
	 * The '<em><b>Rouge</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ROUGE_VALUE
	 * @generated
	 * @ordered
	 */
	ROUGE(0, "rouge", "rouge"),

	/**
	 * The '<em><b>Orange</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ORANGE_VALUE
	 * @generated
	 * @ordered
	 */
	ORANGE(1, "orange", "orange"),

	/**
	 * The '<em><b>Jaune</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #JAUNE_VALUE
	 * @generated
	 * @ordered
	 */
	JAUNE(2, "jaune", "jaune"),

	/**
	 * The '<em><b>Vert</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #VERT_VALUE
	 * @generated
	 * @ordered
	 */
	VERT(3, "vert", "vert"),

	/**
	 * The '<em><b>Bleu</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BLEU_VALUE
	 * @generated
	 * @ordered
	 */
	BLEU(4, "bleu", "bleu"),

	/**
	 * The '<em><b>Gris</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #GRIS_VALUE
	 * @generated
	 * @ordered
	 */
	GRIS(5, "gris", "gris");

	/**
	 * The '<em><b>Rouge</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ROUGE
	 * @model name="rouge"
	 * @generated
	 * @ordered
	 */
	public static final int ROUGE_VALUE = 0;

	/**
	 * The '<em><b>Orange</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ORANGE
	 * @model name="orange"
	 * @generated
	 * @ordered
	 */
	public static final int ORANGE_VALUE = 1;

	/**
	 * The '<em><b>Jaune</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #JAUNE
	 * @model name="jaune"
	 * @generated
	 * @ordered
	 */
	public static final int JAUNE_VALUE = 2;

	/**
	 * The '<em><b>Vert</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #VERT
	 * @model name="vert"
	 * @generated
	 * @ordered
	 */
	public static final int VERT_VALUE = 3;

	/**
	 * The '<em><b>Bleu</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #BLEU
	 * @model name="bleu"
	 * @generated
	 * @ordered
	 */
	public static final int BLEU_VALUE = 4;

	/**
	 * The '<em><b>Gris</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #GRIS
	 * @model name="gris"
	 * @generated
	 * @ordered
	 */
	public static final int GRIS_VALUE = 5;

	/**
	 * An array of all the '<em><b>Couleur</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final Couleur[] VALUES_ARRAY =
		new Couleur[] {
			ROUGE,
			ORANGE,
			JAUNE,
			VERT,
			BLEU,
			GRIS,
		};

	/**
	 * A public read-only list of all the '<em><b>Couleur</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<Couleur> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Couleur</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static Couleur get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			Couleur result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Couleur</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static Couleur getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			Couleur result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Couleur</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static Couleur get(int value) {
		switch (value) {
			case ROUGE_VALUE: return ROUGE;
			case ORANGE_VALUE: return ORANGE;
			case JAUNE_VALUE: return JAUNE;
			case VERT_VALUE: return VERT;
			case BLEU_VALUE: return BLEU;
			case GRIS_VALUE: return GRIS;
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
	private Couleur(int value, String name, String literal) {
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
	
} //Couleur
