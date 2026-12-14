/**
 */
package fr.n7.evaluation.matiere;

import org.eclipse.emf.ecore.EAttribute;
import org.eclipse.emf.ecore.EClass;
import org.eclipse.emf.ecore.EEnum;
import org.eclipse.emf.ecore.EPackage;
import org.eclipse.emf.ecore.EReference;

/**
 * <!-- begin-user-doc -->
 * The <b>Package</b> for the model.
 * It contains accessors for the meta objects to represent
 * <ul>
 *   <li>each class,</li>
 *   <li>each feature of each class,</li>
 *   <li>each operation of each class,</li>
 *   <li>each enum,</li>
 *   <li>and each data type</li>
 * </ul>
 * <!-- end-user-doc -->
 * @see fr.n7.evaluation.matiere.MatiereFactory
 * @model kind="package"
 * @generated
 */
public interface MatierePackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "matiere";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://fr.n7.evaluation/matiere";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "matiere";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	MatierePackage eINSTANCE = fr.n7.evaluation.matiere.impl.MatierePackageImpl.init();

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.matiere.impl.MetaDonneeImpl <em>Meta Donnee</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.matiere.impl.MetaDonneeImpl
	 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getMetaDonnee()
	 * @generated
	 */
	int META_DONNEE = 0;

	/**
	 * The feature id for the '<em><b>Cle</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_DONNEE__CLE = 0;

	/**
	 * The feature id for the '<em><b>Valeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_DONNEE__VALEUR = 1;

	/**
	 * The number of structural features of the '<em>Meta Donnee</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_DONNEE_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Meta Donnee</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int META_DONNEE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.matiere.impl.ElementsImpl <em>Elements</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.matiere.impl.ElementsImpl
	 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getElements()
	 * @generated
	 */
	int ELEMENTS = 1;

	/**
	 * The feature id for the '<em><b>Meta Donnees</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELEMENTS__META_DONNEES = 0;

	/**
	 * The number of structural features of the '<em>Elements</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELEMENTS_FEATURE_COUNT = 1;

	/**
	 * The number of operations of the '<em>Elements</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ELEMENTS_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.matiere.impl.MatiereImpl <em>Matiere</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.matiere.impl.MatiereImpl
	 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getMatiere()
	 * @generated
	 */
	int MATIERE = 2;

	/**
	 * The feature id for the '<em><b>Meta Donnees</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATIERE__META_DONNEES = ELEMENTS__META_DONNEES;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATIERE__NOM = ELEMENTS_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Etudiants</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATIERE__ETUDIANTS = ELEMENTS_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Intervenants</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATIERE__INTERVENANTS = ELEMENTS_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Groupes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATIERE__GROUPES = ELEMENTS_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Epreuves</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATIERE__EPREUVES = ELEMENTS_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Matiere</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATIERE_FEATURE_COUNT = ELEMENTS_FEATURE_COUNT + 5;

	/**
	 * The number of operations of the '<em>Matiere</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MATIERE_OPERATION_COUNT = ELEMENTS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.matiere.impl.PersonneImpl <em>Personne</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.matiere.impl.PersonneImpl
	 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getPersonne()
	 * @generated
	 */
	int PERSONNE = 3;

	/**
	 * The feature id for the '<em><b>Meta Donnees</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PERSONNE__META_DONNEES = ELEMENTS__META_DONNEES;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PERSONNE__NOM = ELEMENTS_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Personne</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PERSONNE_FEATURE_COUNT = ELEMENTS_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Personne</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int PERSONNE_OPERATION_COUNT = ELEMENTS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.matiere.impl.EtudiantImpl <em>Etudiant</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.matiere.impl.EtudiantImpl
	 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getEtudiant()
	 * @generated
	 */
	int ETUDIANT = 4;

	/**
	 * The feature id for the '<em><b>Meta Donnees</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ETUDIANT__META_DONNEES = PERSONNE__META_DONNEES;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ETUDIANT__NOM = PERSONNE__NOM;

	/**
	 * The feature id for the '<em><b>Prenom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ETUDIANT__PRENOM = PERSONNE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Etudiant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ETUDIANT_FEATURE_COUNT = PERSONNE_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Etudiant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int ETUDIANT_OPERATION_COUNT = PERSONNE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.matiere.impl.IntervenantImpl <em>Intervenant</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.matiere.impl.IntervenantImpl
	 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getIntervenant()
	 * @generated
	 */
	int INTERVENANT = 5;

	/**
	 * The feature id for the '<em><b>Meta Donnees</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERVENANT__META_DONNEES = PERSONNE__META_DONNEES;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERVENANT__NOM = PERSONNE__NOM;

	/**
	 * The number of structural features of the '<em>Intervenant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERVENANT_FEATURE_COUNT = PERSONNE_FEATURE_COUNT + 0;

	/**
	 * The number of operations of the '<em>Intervenant</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int INTERVENANT_OPERATION_COUNT = PERSONNE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.matiere.impl.GroupeImpl <em>Groupe</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.matiere.impl.GroupeImpl
	 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getGroupe()
	 * @generated
	 */
	int GROUPE = 6;

	/**
	 * The feature id for the '<em><b>Meta Donnees</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROUPE__META_DONNEES = ELEMENTS__META_DONNEES;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROUPE__NOM = ELEMENTS_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Categorie</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROUPE__CATEGORIE = ELEMENTS_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Sous Groupes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROUPE__SOUS_GROUPES = ELEMENTS_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Etudiants</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROUPE__ETUDIANTS = ELEMENTS_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Intervenants</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROUPE__INTERVENANTS = ELEMENTS_FEATURE_COUNT + 4;

	/**
	 * The number of structural features of the '<em>Groupe</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROUPE_FEATURE_COUNT = ELEMENTS_FEATURE_COUNT + 5;

	/**
	 * The number of operations of the '<em>Groupe</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GROUPE_OPERATION_COUNT = ELEMENTS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.matiere.impl.EpreuveImpl <em>Epreuve</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.matiere.impl.EpreuveImpl
	 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getEpreuve()
	 * @generated
	 */
	int EPREUVE = 7;

	/**
	 * The feature id for the '<em><b>Meta Donnees</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EPREUVE__META_DONNEES = ELEMENTS__META_DONNEES;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EPREUVE__NOM = ELEMENTS_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EPREUVE__TYPE = ELEMENTS_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Coefficient</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EPREUVE__COEFFICIENT = ELEMENTS_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Epreuve</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EPREUVE_FEATURE_COUNT = ELEMENTS_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Epreuve</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int EPREUVE_OPERATION_COUNT = ELEMENTS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.matiere.TypeEpreuve <em>Type Epreuve</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.matiere.TypeEpreuve
	 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getTypeEpreuve()
	 * @generated
	 */
	int TYPE_EPREUVE = 8;


	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.matiere.MetaDonnee <em>Meta Donnee</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Meta Donnee</em>'.
	 * @see fr.n7.evaluation.matiere.MetaDonnee
	 * @generated
	 */
	EClass getMetaDonnee();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.matiere.MetaDonnee#getCle <em>Cle</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Cle</em>'.
	 * @see fr.n7.evaluation.matiere.MetaDonnee#getCle()
	 * @see #getMetaDonnee()
	 * @generated
	 */
	EAttribute getMetaDonnee_Cle();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.matiere.MetaDonnee#getValeur <em>Valeur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Valeur</em>'.
	 * @see fr.n7.evaluation.matiere.MetaDonnee#getValeur()
	 * @see #getMetaDonnee()
	 * @generated
	 */
	EAttribute getMetaDonnee_Valeur();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.matiere.Elements <em>Elements</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Elements</em>'.
	 * @see fr.n7.evaluation.matiere.Elements
	 * @generated
	 */
	EClass getElements();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.matiere.Elements#getMetaDonnees <em>Meta Donnees</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Meta Donnees</em>'.
	 * @see fr.n7.evaluation.matiere.Elements#getMetaDonnees()
	 * @see #getElements()
	 * @generated
	 */
	EReference getElements_MetaDonnees();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.matiere.Matiere <em>Matiere</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Matiere</em>'.
	 * @see fr.n7.evaluation.matiere.Matiere
	 * @generated
	 */
	EClass getMatiere();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.matiere.Matiere#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see fr.n7.evaluation.matiere.Matiere#getNom()
	 * @see #getMatiere()
	 * @generated
	 */
	EAttribute getMatiere_Nom();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.matiere.Matiere#getEtudiants <em>Etudiants</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Etudiants</em>'.
	 * @see fr.n7.evaluation.matiere.Matiere#getEtudiants()
	 * @see #getMatiere()
	 * @generated
	 */
	EReference getMatiere_Etudiants();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.matiere.Matiere#getIntervenants <em>Intervenants</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Intervenants</em>'.
	 * @see fr.n7.evaluation.matiere.Matiere#getIntervenants()
	 * @see #getMatiere()
	 * @generated
	 */
	EReference getMatiere_Intervenants();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.matiere.Matiere#getGroupes <em>Groupes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Groupes</em>'.
	 * @see fr.n7.evaluation.matiere.Matiere#getGroupes()
	 * @see #getMatiere()
	 * @generated
	 */
	EReference getMatiere_Groupes();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.matiere.Matiere#getEpreuves <em>Epreuves</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Epreuves</em>'.
	 * @see fr.n7.evaluation.matiere.Matiere#getEpreuves()
	 * @see #getMatiere()
	 * @generated
	 */
	EReference getMatiere_Epreuves();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.matiere.Personne <em>Personne</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Personne</em>'.
	 * @see fr.n7.evaluation.matiere.Personne
	 * @generated
	 */
	EClass getPersonne();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.matiere.Personne#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see fr.n7.evaluation.matiere.Personne#getNom()
	 * @see #getPersonne()
	 * @generated
	 */
	EAttribute getPersonne_Nom();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.matiere.Etudiant <em>Etudiant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Etudiant</em>'.
	 * @see fr.n7.evaluation.matiere.Etudiant
	 * @generated
	 */
	EClass getEtudiant();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.matiere.Etudiant#getPrenom <em>Prenom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Prenom</em>'.
	 * @see fr.n7.evaluation.matiere.Etudiant#getPrenom()
	 * @see #getEtudiant()
	 * @generated
	 */
	EAttribute getEtudiant_Prenom();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.matiere.Intervenant <em>Intervenant</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Intervenant</em>'.
	 * @see fr.n7.evaluation.matiere.Intervenant
	 * @generated
	 */
	EClass getIntervenant();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.matiere.Groupe <em>Groupe</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Groupe</em>'.
	 * @see fr.n7.evaluation.matiere.Groupe
	 * @generated
	 */
	EClass getGroupe();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.matiere.Groupe#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see fr.n7.evaluation.matiere.Groupe#getNom()
	 * @see #getGroupe()
	 * @generated
	 */
	EAttribute getGroupe_Nom();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.matiere.Groupe#getCategorie <em>Categorie</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Categorie</em>'.
	 * @see fr.n7.evaluation.matiere.Groupe#getCategorie()
	 * @see #getGroupe()
	 * @generated
	 */
	EAttribute getGroupe_Categorie();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.matiere.Groupe#getSousGroupes <em>Sous Groupes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Sous Groupes</em>'.
	 * @see fr.n7.evaluation.matiere.Groupe#getSousGroupes()
	 * @see #getGroupe()
	 * @generated
	 */
	EReference getGroupe_SousGroupes();

	/**
	 * Returns the meta object for the reference list '{@link fr.n7.evaluation.matiere.Groupe#getEtudiants <em>Etudiants</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Etudiants</em>'.
	 * @see fr.n7.evaluation.matiere.Groupe#getEtudiants()
	 * @see #getGroupe()
	 * @generated
	 */
	EReference getGroupe_Etudiants();

	/**
	 * Returns the meta object for the reference list '{@link fr.n7.evaluation.matiere.Groupe#getIntervenants <em>Intervenants</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Intervenants</em>'.
	 * @see fr.n7.evaluation.matiere.Groupe#getIntervenants()
	 * @see #getGroupe()
	 * @generated
	 */
	EReference getGroupe_Intervenants();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.matiere.Epreuve <em>Epreuve</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Epreuve</em>'.
	 * @see fr.n7.evaluation.matiere.Epreuve
	 * @generated
	 */
	EClass getEpreuve();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.matiere.Epreuve#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see fr.n7.evaluation.matiere.Epreuve#getNom()
	 * @see #getEpreuve()
	 * @generated
	 */
	EAttribute getEpreuve_Nom();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.matiere.Epreuve#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type</em>'.
	 * @see fr.n7.evaluation.matiere.Epreuve#getType()
	 * @see #getEpreuve()
	 * @generated
	 */
	EAttribute getEpreuve_Type();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.matiere.Epreuve#getCoefficient <em>Coefficient</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Coefficient</em>'.
	 * @see fr.n7.evaluation.matiere.Epreuve#getCoefficient()
	 * @see #getEpreuve()
	 * @generated
	 */
	EAttribute getEpreuve_Coefficient();

	/**
	 * Returns the meta object for enum '{@link fr.n7.evaluation.matiere.TypeEpreuve <em>Type Epreuve</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Type Epreuve</em>'.
	 * @see fr.n7.evaluation.matiere.TypeEpreuve
	 * @generated
	 */
	EEnum getTypeEpreuve();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	MatiereFactory getMatiereFactory();

	/**
	 * <!-- begin-user-doc -->
	 * Defines literals for the meta objects that represent
	 * <ul>
	 *   <li>each class,</li>
	 *   <li>each feature of each class,</li>
	 *   <li>each operation of each class,</li>
	 *   <li>each enum,</li>
	 *   <li>and each data type</li>
	 * </ul>
	 * <!-- end-user-doc -->
	 * @generated
	 */
	interface Literals {
		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.matiere.impl.MetaDonneeImpl <em>Meta Donnee</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.matiere.impl.MetaDonneeImpl
		 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getMetaDonnee()
		 * @generated
		 */
		EClass META_DONNEE = eINSTANCE.getMetaDonnee();

		/**
		 * The meta object literal for the '<em><b>Cle</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute META_DONNEE__CLE = eINSTANCE.getMetaDonnee_Cle();

		/**
		 * The meta object literal for the '<em><b>Valeur</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute META_DONNEE__VALEUR = eINSTANCE.getMetaDonnee_Valeur();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.matiere.impl.ElementsImpl <em>Elements</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.matiere.impl.ElementsImpl
		 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getElements()
		 * @generated
		 */
		EClass ELEMENTS = eINSTANCE.getElements();

		/**
		 * The meta object literal for the '<em><b>Meta Donnees</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference ELEMENTS__META_DONNEES = eINSTANCE.getElements_MetaDonnees();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.matiere.impl.MatiereImpl <em>Matiere</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.matiere.impl.MatiereImpl
		 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getMatiere()
		 * @generated
		 */
		EClass MATIERE = eINSTANCE.getMatiere();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MATIERE__NOM = eINSTANCE.getMatiere_Nom();

		/**
		 * The meta object literal for the '<em><b>Etudiants</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MATIERE__ETUDIANTS = eINSTANCE.getMatiere_Etudiants();

		/**
		 * The meta object literal for the '<em><b>Intervenants</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MATIERE__INTERVENANTS = eINSTANCE.getMatiere_Intervenants();

		/**
		 * The meta object literal for the '<em><b>Groupes</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MATIERE__GROUPES = eINSTANCE.getMatiere_Groupes();

		/**
		 * The meta object literal for the '<em><b>Epreuves</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MATIERE__EPREUVES = eINSTANCE.getMatiere_Epreuves();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.matiere.impl.PersonneImpl <em>Personne</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.matiere.impl.PersonneImpl
		 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getPersonne()
		 * @generated
		 */
		EClass PERSONNE = eINSTANCE.getPersonne();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute PERSONNE__NOM = eINSTANCE.getPersonne_Nom();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.matiere.impl.EtudiantImpl <em>Etudiant</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.matiere.impl.EtudiantImpl
		 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getEtudiant()
		 * @generated
		 */
		EClass ETUDIANT = eINSTANCE.getEtudiant();

		/**
		 * The meta object literal for the '<em><b>Prenom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute ETUDIANT__PRENOM = eINSTANCE.getEtudiant_Prenom();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.matiere.impl.IntervenantImpl <em>Intervenant</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.matiere.impl.IntervenantImpl
		 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getIntervenant()
		 * @generated
		 */
		EClass INTERVENANT = eINSTANCE.getIntervenant();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.matiere.impl.GroupeImpl <em>Groupe</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.matiere.impl.GroupeImpl
		 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getGroupe()
		 * @generated
		 */
		EClass GROUPE = eINSTANCE.getGroupe();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute GROUPE__NOM = eINSTANCE.getGroupe_Nom();

		/**
		 * The meta object literal for the '<em><b>Categorie</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute GROUPE__CATEGORIE = eINSTANCE.getGroupe_Categorie();

		/**
		 * The meta object literal for the '<em><b>Sous Groupes</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference GROUPE__SOUS_GROUPES = eINSTANCE.getGroupe_SousGroupes();

		/**
		 * The meta object literal for the '<em><b>Etudiants</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference GROUPE__ETUDIANTS = eINSTANCE.getGroupe_Etudiants();

		/**
		 * The meta object literal for the '<em><b>Intervenants</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference GROUPE__INTERVENANTS = eINSTANCE.getGroupe_Intervenants();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.matiere.impl.EpreuveImpl <em>Epreuve</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.matiere.impl.EpreuveImpl
		 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getEpreuve()
		 * @generated
		 */
		EClass EPREUVE = eINSTANCE.getEpreuve();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EPREUVE__NOM = eINSTANCE.getEpreuve_Nom();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EPREUVE__TYPE = eINSTANCE.getEpreuve_Type();

		/**
		 * The meta object literal for the '<em><b>Coefficient</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute EPREUVE__COEFFICIENT = eINSTANCE.getEpreuve_Coefficient();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.matiere.TypeEpreuve <em>Type Epreuve</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.matiere.TypeEpreuve
		 * @see fr.n7.evaluation.matiere.impl.MatierePackageImpl#getTypeEpreuve()
		 * @generated
		 */
		EEnum TYPE_EPREUVE = eINSTANCE.getTypeEpreuve();

	}

} //MatierePackage
