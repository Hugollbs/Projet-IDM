/**
 */
package fr.n7.evaluation.vue;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.eclipse.emf.common.util.Enumerator;

/**
 * <!-- begin-user-doc -->
 * A representation of the literals of the enumeration '<em><b>Type Colonne</b></em>',
 * and utility methods for working with them.
 * <!-- end-user-doc -->
 * @see fr.n7.evaluation.vue.VuePackage#getTypeColonne()
 * @model
 * @generated
 */
public enum TypeColonne implements Enumerator {
	/**
	 * The '<em><b>Constante</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CONSTANTE_VALUE
	 * @generated
	 * @ordered
	 */
	CONSTANTE(0, "constante", "constante"),

	/**
	 * The '<em><b>Nom</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NOM_VALUE
	 * @generated
	 * @ordered
	 */
	NOM(1, "nom", "nom"),

	/**
	 * The '<em><b>Prenom</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PRENOM_VALUE
	 * @generated
	 * @ordered
	 */
	PRENOM(2, "prenom", "prenom"),

	/**
	 * The '<em><b>Meta Donnee</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #META_DONNEE_VALUE
	 * @generated
	 * @ordered
	 */
	META_DONNEE(3, "metaDonnee", "metaDonnee"),

	/**
	 * The '<em><b>Groupe</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #GROUPE_VALUE
	 * @generated
	 * @ordered
	 */
	GROUPE(4, "groupe", "groupe"),

	/**
	 * The '<em><b>Note</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NOTE_VALUE
	 * @generated
	 * @ordered
	 */
	NOTE(5, "note", "note"),

	/**
	 * The '<em><b>Absence</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ABSENCE_VALUE
	 * @generated
	 * @ordered
	 */
	ABSENCE(6, "absence", "absence"),

	/**
	 * The '<em><b>Commentaire</b></em>' literal object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #COMMENTAIRE_VALUE
	 * @generated
	 * @ordered
	 */
	COMMENTAIRE(7, "commentaire", "commentaire");

	/**
	 * The '<em><b>Constante</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #CONSTANTE
	 * @model name="constante"
	 * @generated
	 * @ordered
	 */
	public static final int CONSTANTE_VALUE = 0;

	/**
	 * The '<em><b>Nom</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NOM
	 * @model name="nom"
	 * @generated
	 * @ordered
	 */
	public static final int NOM_VALUE = 1;

	/**
	 * The '<em><b>Prenom</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #PRENOM
	 * @model name="prenom"
	 * @generated
	 * @ordered
	 */
	public static final int PRENOM_VALUE = 2;

	/**
	 * The '<em><b>Meta Donnee</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #META_DONNEE
	 * @model name="metaDonnee"
	 * @generated
	 * @ordered
	 */
	public static final int META_DONNEE_VALUE = 3;

	/**
	 * The '<em><b>Groupe</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #GROUPE
	 * @model name="groupe"
	 * @generated
	 * @ordered
	 */
	public static final int GROUPE_VALUE = 4;

	/**
	 * The '<em><b>Note</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #NOTE
	 * @model name="note"
	 * @generated
	 * @ordered
	 */
	public static final int NOTE_VALUE = 5;

	/**
	 * The '<em><b>Absence</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #ABSENCE
	 * @model name="absence"
	 * @generated
	 * @ordered
	 */
	public static final int ABSENCE_VALUE = 6;

	/**
	 * The '<em><b>Commentaire</b></em>' literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see #COMMENTAIRE
	 * @model name="commentaire"
	 * @generated
	 * @ordered
	 */
	public static final int COMMENTAIRE_VALUE = 7;

	/**
	 * An array of all the '<em><b>Type Colonne</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	private static final TypeColonne[] VALUES_ARRAY =
		new TypeColonne[] {
			CONSTANTE,
			NOM,
			PRENOM,
			META_DONNEE,
			GROUPE,
			NOTE,
			ABSENCE,
			COMMENTAIRE,
		};

	/**
	 * A public read-only list of all the '<em><b>Type Colonne</b></em>' enumerators.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public static final List<TypeColonne> VALUES = Collections.unmodifiableList(Arrays.asList(VALUES_ARRAY));

	/**
	 * Returns the '<em><b>Type Colonne</b></em>' literal with the specified literal value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param literal the literal.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static TypeColonne get(String literal) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			TypeColonne result = VALUES_ARRAY[i];
			if (result.toString().equals(literal)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Type Colonne</b></em>' literal with the specified name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param name the name.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static TypeColonne getByName(String name) {
		for (int i = 0; i < VALUES_ARRAY.length; ++i) {
			TypeColonne result = VALUES_ARRAY[i];
			if (result.getName().equals(name)) {
				return result;
			}
		}
		return null;
	}

	/**
	 * Returns the '<em><b>Type Colonne</b></em>' literal with the specified integer value.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @param value the integer value.
	 * @return the matching enumerator or <code>null</code>.
	 * @generated
	 */
	public static TypeColonne get(int value) {
		switch (value) {
			case CONSTANTE_VALUE: return CONSTANTE;
			case NOM_VALUE: return NOM;
			case PRENOM_VALUE: return PRENOM;
			case META_DONNEE_VALUE: return META_DONNEE;
			case GROUPE_VALUE: return GROUPE;
			case NOTE_VALUE: return NOTE;
			case ABSENCE_VALUE: return ABSENCE;
			case COMMENTAIRE_VALUE: return COMMENTAIRE;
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
	private TypeColonne(int value, String name, String literal) {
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
	
} //TypeColonne
