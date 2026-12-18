/**
 */
package fr.n7.evaluation.vue;

import fr.n7.evaluation.matiere.MatierePackage;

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
 * @see fr.n7.evaluation.vue.VueFactory
 * @model kind="package"
 * @generated
 */
public interface VuePackage extends EPackage {
	/**
	 * The package name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNAME = "vue";

	/**
	 * The package namespace URI.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_URI = "http://fr.n7.evaluation/vue";

	/**
	 * The package namespace name.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	String eNS_PREFIX = "vue";

	/**
	 * The singleton instance of the package.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	VuePackage eINSTANCE = fr.n7.evaluation.vue.impl.VuePackageImpl.init();

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.impl.VueImpl <em>Vue</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.impl.VueImpl
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getVue()
	 * @generated
	 */
	int VUE = 0;

	/**
	 * The feature id for the '<em><b>Meta Donnees</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VUE__META_DONNEES = MatierePackage.ELEMENTS__META_DONNEES;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VUE__NOM = MatierePackage.ELEMENTS_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Releve</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VUE__RELEVE = MatierePackage.ELEMENTS_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Requetes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VUE__REQUETES = MatierePackage.ELEMENTS_FEATURE_COUNT + 2;

	/**
	 * The feature id for the '<em><b>Mise En Evidence</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VUE__MISE_EN_EVIDENCE = MatierePackage.ELEMENTS_FEATURE_COUNT + 3;

	/**
	 * The feature id for the '<em><b>Graphiques</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VUE__GRAPHIQUES = MatierePackage.ELEMENTS_FEATURE_COUNT + 4;

	/**
	 * The feature id for the '<em><b>Formats Export</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VUE__FORMATS_EXPORT = MatierePackage.ELEMENTS_FEATURE_COUNT + 5;

	/**
	 * The number of structural features of the '<em>Vue</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VUE_FEATURE_COUNT = MatierePackage.ELEMENTS_FEATURE_COUNT + 6;

	/**
	 * The number of operations of the '<em>Vue</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int VUE_OPERATION_COUNT = MatierePackage.ELEMENTS_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.impl.RequeteImpl <em>Requete</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.impl.RequeteImpl
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getRequete()
	 * @generated
	 */
	int REQUETE = 1;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE__NOM = 0;

	/**
	 * The number of structural features of the '<em>Requete</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_FEATURE_COUNT = 1;

	/**
	 * The number of operations of the '<em>Requete</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.impl.RequeteSeuilImpl <em>Requete Seuil</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.impl.RequeteSeuilImpl
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getRequeteSeuil()
	 * @generated
	 */
	int REQUETE_SEUIL = 2;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_SEUIL__NOM = REQUETE__NOM;

	/**
	 * The feature id for the '<em><b>Source</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_SEUIL__SOURCE = REQUETE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Comparateur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_SEUIL__COMPARATEUR = REQUETE_FEATURE_COUNT + 1;

	/**
	 * The feature id for the '<em><b>Seuil</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_SEUIL__SEUIL = REQUETE_FEATURE_COUNT + 2;

	/**
	 * The number of structural features of the '<em>Requete Seuil</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_SEUIL_FEATURE_COUNT = REQUETE_FEATURE_COUNT + 3;

	/**
	 * The number of operations of the '<em>Requete Seuil</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_SEUIL_OPERATION_COUNT = REQUETE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.impl.RequeteEcartMoyenneImpl <em>Requete Ecart Moyenne</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.impl.RequeteEcartMoyenneImpl
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getRequeteEcartMoyenne()
	 * @generated
	 */
	int REQUETE_ECART_MOYENNE = 3;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_ECART_MOYENNE__NOM = REQUETE__NOM;

	/**
	 * The feature id for the '<em><b>Source</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_ECART_MOYENNE__SOURCE = REQUETE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Multiple Ecart Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_ECART_MOYENNE__MULTIPLE_ECART_TYPE = REQUETE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Requete Ecart Moyenne</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_ECART_MOYENNE_FEATURE_COUNT = REQUETE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Requete Ecart Moyenne</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_ECART_MOYENNE_OPERATION_COUNT = REQUETE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.impl.RequeteGroupeImpl <em>Requete Groupe</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.impl.RequeteGroupeImpl
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getRequeteGroupe()
	 * @generated
	 */
	int REQUETE_GROUPE = 4;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_GROUPE__NOM = REQUETE__NOM;

	/**
	 * The feature id for the '<em><b>Groupe</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_GROUPE__GROUPE = REQUETE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Requete Groupe</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_GROUPE_FEATURE_COUNT = REQUETE_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Requete Groupe</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_GROUPE_OPERATION_COUNT = REQUETE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.impl.RequeteAbsenceImpl <em>Requete Absence</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.impl.RequeteAbsenceImpl
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getRequeteAbsence()
	 * @generated
	 */
	int REQUETE_ABSENCE = 5;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_ABSENCE__NOM = REQUETE__NOM;

	/**
	 * The feature id for the '<em><b>Absence</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_ABSENCE__ABSENCE = REQUETE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Requete Absence</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_ABSENCE_FEATURE_COUNT = REQUETE_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Requete Absence</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_ABSENCE_OPERATION_COUNT = REQUETE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.impl.RequeteComposeeImpl <em>Requete Composee</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.impl.RequeteComposeeImpl
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getRequeteComposee()
	 * @generated
	 */
	int REQUETE_COMPOSEE = 6;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_COMPOSEE__NOM = REQUETE__NOM;

	/**
	 * The feature id for the '<em><b>Operateur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_COMPOSEE__OPERATEUR = REQUETE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Operandes</b></em>' reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_COMPOSEE__OPERANDES = REQUETE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Requete Composee</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_COMPOSEE_FEATURE_COUNT = REQUETE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Requete Composee</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int REQUETE_COMPOSEE_OPERATION_COUNT = REQUETE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.impl.MiseEnEvidenceImpl <em>Mise En Evidence</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.impl.MiseEnEvidenceImpl
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getMiseEnEvidence()
	 * @generated
	 */
	int MISE_EN_EVIDENCE = 7;

	/**
	 * The feature id for the '<em><b>Requete</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MISE_EN_EVIDENCE__REQUETE = 0;

	/**
	 * The feature id for the '<em><b>Couleur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MISE_EN_EVIDENCE__COULEUR = 1;

	/**
	 * The number of structural features of the '<em>Mise En Evidence</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MISE_EN_EVIDENCE_FEATURE_COUNT = 2;

	/**
	 * The number of operations of the '<em>Mise En Evidence</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int MISE_EN_EVIDENCE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.impl.GraphiqueImpl <em>Graphique</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.impl.GraphiqueImpl
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getGraphique()
	 * @generated
	 */
	int GRAPHIQUE = 8;

	/**
	 * The feature id for the '<em><b>Titre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GRAPHIQUE__TITRE = 0;

	/**
	 * The feature id for the '<em><b>Source</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GRAPHIQUE__SOURCE = 1;

	/**
	 * The feature id for the '<em><b>Fichier Sortie</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GRAPHIQUE__FICHIER_SORTIE = 2;

	/**
	 * The feature id for the '<em><b>Filtre</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GRAPHIQUE__FILTRE = 3;

	/**
	 * The number of structural features of the '<em>Graphique</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GRAPHIQUE_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Graphique</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int GRAPHIQUE_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.impl.HistogrammeImpl <em>Histogramme</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.impl.HistogrammeImpl
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getHistogramme()
	 * @generated
	 */
	int HISTOGRAMME = 9;

	/**
	 * The feature id for the '<em><b>Titre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTOGRAMME__TITRE = GRAPHIQUE__TITRE;

	/**
	 * The feature id for the '<em><b>Source</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTOGRAMME__SOURCE = GRAPHIQUE__SOURCE;

	/**
	 * The feature id for the '<em><b>Fichier Sortie</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTOGRAMME__FICHIER_SORTIE = GRAPHIQUE__FICHIER_SORTIE;

	/**
	 * The feature id for the '<em><b>Filtre</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTOGRAMME__FILTRE = GRAPHIQUE__FILTRE;

	/**
	 * The feature id for the '<em><b>Largeur Intervalle</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTOGRAMME__LARGEUR_INTERVALLE = GRAPHIQUE_FEATURE_COUNT + 0;

	/**
	 * The feature id for the '<em><b>Categorie Decoupage</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTOGRAMME__CATEGORIE_DECOUPAGE = GRAPHIQUE_FEATURE_COUNT + 1;

	/**
	 * The number of structural features of the '<em>Histogramme</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTOGRAMME_FEATURE_COUNT = GRAPHIQUE_FEATURE_COUNT + 2;

	/**
	 * The number of operations of the '<em>Histogramme</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int HISTOGRAMME_OPERATION_COUNT = GRAPHIQUE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.impl.SecteursImpl <em>Secteurs</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.impl.SecteursImpl
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getSecteurs()
	 * @generated
	 */
	int SECTEURS = 10;

	/**
	 * The feature id for the '<em><b>Titre</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SECTEURS__TITRE = GRAPHIQUE__TITRE;

	/**
	 * The feature id for the '<em><b>Source</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SECTEURS__SOURCE = GRAPHIQUE__SOURCE;

	/**
	 * The feature id for the '<em><b>Fichier Sortie</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SECTEURS__FICHIER_SORTIE = GRAPHIQUE__FICHIER_SORTIE;

	/**
	 * The feature id for the '<em><b>Filtre</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SECTEURS__FILTRE = GRAPHIQUE__FILTRE;

	/**
	 * The feature id for the '<em><b>Seuil Reussite</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SECTEURS__SEUIL_REUSSITE = GRAPHIQUE_FEATURE_COUNT + 0;

	/**
	 * The number of structural features of the '<em>Secteurs</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SECTEURS_FEATURE_COUNT = GRAPHIQUE_FEATURE_COUNT + 1;

	/**
	 * The number of operations of the '<em>Secteurs</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int SECTEURS_OPERATION_COUNT = GRAPHIQUE_OPERATION_COUNT + 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.impl.FormatExportImpl <em>Format Export</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.impl.FormatExportImpl
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getFormatExport()
	 * @generated
	 */
	int FORMAT_EXPORT = 11;

	/**
	 * The feature id for the '<em><b>Nom</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMAT_EXPORT__NOM = 0;

	/**
	 * The feature id for the '<em><b>Fichier Sortie</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMAT_EXPORT__FICHIER_SORTIE = 1;

	/**
	 * The feature id for the '<em><b>Separateur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMAT_EXPORT__SEPARATEUR = 2;

	/**
	 * The feature id for the '<em><b>En Tete</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMAT_EXPORT__EN_TETE = 3;

	/**
	 * The feature id for the '<em><b>Source</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMAT_EXPORT__SOURCE = 4;

	/**
	 * The feature id for the '<em><b>Filtre</b></em>' reference.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMAT_EXPORT__FILTRE = 5;

	/**
	 * The feature id for the '<em><b>Colonnes</b></em>' containment reference list.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMAT_EXPORT__COLONNES = 6;

	/**
	 * The number of structural features of the '<em>Format Export</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMAT_EXPORT_FEATURE_COUNT = 7;

	/**
	 * The number of operations of the '<em>Format Export</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int FORMAT_EXPORT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.impl.ColonneExportImpl <em>Colonne Export</em>}' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.impl.ColonneExportImpl
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getColonneExport()
	 * @generated
	 */
	int COLONNE_EXPORT = 12;

	/**
	 * The feature id for the '<em><b>En Tete</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COLONNE_EXPORT__EN_TETE = 0;

	/**
	 * The feature id for the '<em><b>Type</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COLONNE_EXPORT__TYPE = 1;

	/**
	 * The feature id for the '<em><b>Valeur</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COLONNE_EXPORT__VALEUR = 2;

	/**
	 * The feature id for the '<em><b>Normaliser</b></em>' attribute.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COLONNE_EXPORT__NORMALISER = 3;

	/**
	 * The number of structural features of the '<em>Colonne Export</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COLONNE_EXPORT_FEATURE_COUNT = 4;

	/**
	 * The number of operations of the '<em>Colonne Export</em>' class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 * @ordered
	 */
	int COLONNE_EXPORT_OPERATION_COUNT = 0;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.SourceNote <em>Source Note</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.SourceNote
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getSourceNote()
	 * @generated
	 */
	int SOURCE_NOTE = 13;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.Comparateur <em>Comparateur</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.Comparateur
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getComparateur()
	 * @generated
	 */
	int COMPARATEUR = 14;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.OperateurLogique <em>Operateur Logique</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.OperateurLogique
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getOperateurLogique()
	 * @generated
	 */
	int OPERATEUR_LOGIQUE = 15;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.Couleur <em>Couleur</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.Couleur
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getCouleur()
	 * @generated
	 */
	int COULEUR = 16;

	/**
	 * The meta object id for the '{@link fr.n7.evaluation.vue.TypeColonne <em>Type Colonne</em>}' enum.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @see fr.n7.evaluation.vue.TypeColonne
	 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getTypeColonne()
	 * @generated
	 */
	int TYPE_COLONNE = 17;


	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.vue.Vue <em>Vue</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Vue</em>'.
	 * @see fr.n7.evaluation.vue.Vue
	 * @generated
	 */
	EClass getVue();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.Vue#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see fr.n7.evaluation.vue.Vue#getNom()
	 * @see #getVue()
	 * @generated
	 */
	EAttribute getVue_Nom();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.evaluation.vue.Vue#getReleve <em>Releve</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Releve</em>'.
	 * @see fr.n7.evaluation.vue.Vue#getReleve()
	 * @see #getVue()
	 * @generated
	 */
	EReference getVue_Releve();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.vue.Vue#getRequetes <em>Requetes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Requetes</em>'.
	 * @see fr.n7.evaluation.vue.Vue#getRequetes()
	 * @see #getVue()
	 * @generated
	 */
	EReference getVue_Requetes();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.vue.Vue#getMiseEnEvidence <em>Mise En Evidence</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Mise En Evidence</em>'.
	 * @see fr.n7.evaluation.vue.Vue#getMiseEnEvidence()
	 * @see #getVue()
	 * @generated
	 */
	EReference getVue_MiseEnEvidence();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.vue.Vue#getGraphiques <em>Graphiques</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Graphiques</em>'.
	 * @see fr.n7.evaluation.vue.Vue#getGraphiques()
	 * @see #getVue()
	 * @generated
	 */
	EReference getVue_Graphiques();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.vue.Vue#getFormatsExport <em>Formats Export</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Formats Export</em>'.
	 * @see fr.n7.evaluation.vue.Vue#getFormatsExport()
	 * @see #getVue()
	 * @generated
	 */
	EReference getVue_FormatsExport();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.vue.Requete <em>Requete</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Requete</em>'.
	 * @see fr.n7.evaluation.vue.Requete
	 * @generated
	 */
	EClass getRequete();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.Requete#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see fr.n7.evaluation.vue.Requete#getNom()
	 * @see #getRequete()
	 * @generated
	 */
	EAttribute getRequete_Nom();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.vue.RequeteSeuil <em>Requete Seuil</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Requete Seuil</em>'.
	 * @see fr.n7.evaluation.vue.RequeteSeuil
	 * @generated
	 */
	EClass getRequeteSeuil();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.RequeteSeuil#getSource <em>Source</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Source</em>'.
	 * @see fr.n7.evaluation.vue.RequeteSeuil#getSource()
	 * @see #getRequeteSeuil()
	 * @generated
	 */
	EAttribute getRequeteSeuil_Source();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.RequeteSeuil#getComparateur <em>Comparateur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Comparateur</em>'.
	 * @see fr.n7.evaluation.vue.RequeteSeuil#getComparateur()
	 * @see #getRequeteSeuil()
	 * @generated
	 */
	EAttribute getRequeteSeuil_Comparateur();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.RequeteSeuil#getSeuil <em>Seuil</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Seuil</em>'.
	 * @see fr.n7.evaluation.vue.RequeteSeuil#getSeuil()
	 * @see #getRequeteSeuil()
	 * @generated
	 */
	EAttribute getRequeteSeuil_Seuil();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.vue.RequeteEcartMoyenne <em>Requete Ecart Moyenne</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Requete Ecart Moyenne</em>'.
	 * @see fr.n7.evaluation.vue.RequeteEcartMoyenne
	 * @generated
	 */
	EClass getRequeteEcartMoyenne();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.RequeteEcartMoyenne#getSource <em>Source</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Source</em>'.
	 * @see fr.n7.evaluation.vue.RequeteEcartMoyenne#getSource()
	 * @see #getRequeteEcartMoyenne()
	 * @generated
	 */
	EAttribute getRequeteEcartMoyenne_Source();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.RequeteEcartMoyenne#getMultipleEcartType <em>Multiple Ecart Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Multiple Ecart Type</em>'.
	 * @see fr.n7.evaluation.vue.RequeteEcartMoyenne#getMultipleEcartType()
	 * @see #getRequeteEcartMoyenne()
	 * @generated
	 */
	EAttribute getRequeteEcartMoyenne_MultipleEcartType();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.vue.RequeteGroupe <em>Requete Groupe</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Requete Groupe</em>'.
	 * @see fr.n7.evaluation.vue.RequeteGroupe
	 * @generated
	 */
	EClass getRequeteGroupe();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.evaluation.vue.RequeteGroupe#getGroupe <em>Groupe</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Groupe</em>'.
	 * @see fr.n7.evaluation.vue.RequeteGroupe#getGroupe()
	 * @see #getRequeteGroupe()
	 * @generated
	 */
	EReference getRequeteGroupe_Groupe();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.vue.RequeteAbsence <em>Requete Absence</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Requete Absence</em>'.
	 * @see fr.n7.evaluation.vue.RequeteAbsence
	 * @generated
	 */
	EClass getRequeteAbsence();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.RequeteAbsence#getAbsence <em>Absence</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Absence</em>'.
	 * @see fr.n7.evaluation.vue.RequeteAbsence#getAbsence()
	 * @see #getRequeteAbsence()
	 * @generated
	 */
	EAttribute getRequeteAbsence_Absence();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.vue.RequeteComposee <em>Requete Composee</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Requete Composee</em>'.
	 * @see fr.n7.evaluation.vue.RequeteComposee
	 * @generated
	 */
	EClass getRequeteComposee();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.RequeteComposee#getOperateur <em>Operateur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Operateur</em>'.
	 * @see fr.n7.evaluation.vue.RequeteComposee#getOperateur()
	 * @see #getRequeteComposee()
	 * @generated
	 */
	EAttribute getRequeteComposee_Operateur();

	/**
	 * Returns the meta object for the reference list '{@link fr.n7.evaluation.vue.RequeteComposee#getOperandes <em>Operandes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference list '<em>Operandes</em>'.
	 * @see fr.n7.evaluation.vue.RequeteComposee#getOperandes()
	 * @see #getRequeteComposee()
	 * @generated
	 */
	EReference getRequeteComposee_Operandes();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.vue.MiseEnEvidence <em>Mise En Evidence</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Mise En Evidence</em>'.
	 * @see fr.n7.evaluation.vue.MiseEnEvidence
	 * @generated
	 */
	EClass getMiseEnEvidence();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.evaluation.vue.MiseEnEvidence#getRequete <em>Requete</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Requete</em>'.
	 * @see fr.n7.evaluation.vue.MiseEnEvidence#getRequete()
	 * @see #getMiseEnEvidence()
	 * @generated
	 */
	EReference getMiseEnEvidence_Requete();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.MiseEnEvidence#getCouleur <em>Couleur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Couleur</em>'.
	 * @see fr.n7.evaluation.vue.MiseEnEvidence#getCouleur()
	 * @see #getMiseEnEvidence()
	 * @generated
	 */
	EAttribute getMiseEnEvidence_Couleur();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.vue.Graphique <em>Graphique</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Graphique</em>'.
	 * @see fr.n7.evaluation.vue.Graphique
	 * @generated
	 */
	EClass getGraphique();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.Graphique#getTitre <em>Titre</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Titre</em>'.
	 * @see fr.n7.evaluation.vue.Graphique#getTitre()
	 * @see #getGraphique()
	 * @generated
	 */
	EAttribute getGraphique_Titre();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.Graphique#getSource <em>Source</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Source</em>'.
	 * @see fr.n7.evaluation.vue.Graphique#getSource()
	 * @see #getGraphique()
	 * @generated
	 */
	EAttribute getGraphique_Source();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.Graphique#getFichierSortie <em>Fichier Sortie</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Fichier Sortie</em>'.
	 * @see fr.n7.evaluation.vue.Graphique#getFichierSortie()
	 * @see #getGraphique()
	 * @generated
	 */
	EAttribute getGraphique_FichierSortie();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.evaluation.vue.Graphique#getFiltre <em>Filtre</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Filtre</em>'.
	 * @see fr.n7.evaluation.vue.Graphique#getFiltre()
	 * @see #getGraphique()
	 * @generated
	 */
	EReference getGraphique_Filtre();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.vue.Histogramme <em>Histogramme</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Histogramme</em>'.
	 * @see fr.n7.evaluation.vue.Histogramme
	 * @generated
	 */
	EClass getHistogramme();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.Histogramme#getLargeurIntervalle <em>Largeur Intervalle</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Largeur Intervalle</em>'.
	 * @see fr.n7.evaluation.vue.Histogramme#getLargeurIntervalle()
	 * @see #getHistogramme()
	 * @generated
	 */
	EAttribute getHistogramme_LargeurIntervalle();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.Histogramme#getCategorieDecoupage <em>Categorie Decoupage</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Categorie Decoupage</em>'.
	 * @see fr.n7.evaluation.vue.Histogramme#getCategorieDecoupage()
	 * @see #getHistogramme()
	 * @generated
	 */
	EAttribute getHistogramme_CategorieDecoupage();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.vue.Secteurs <em>Secteurs</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Secteurs</em>'.
	 * @see fr.n7.evaluation.vue.Secteurs
	 * @generated
	 */
	EClass getSecteurs();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.Secteurs#getSeuilReussite <em>Seuil Reussite</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Seuil Reussite</em>'.
	 * @see fr.n7.evaluation.vue.Secteurs#getSeuilReussite()
	 * @see #getSecteurs()
	 * @generated
	 */
	EAttribute getSecteurs_SeuilReussite();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.vue.FormatExport <em>Format Export</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Format Export</em>'.
	 * @see fr.n7.evaluation.vue.FormatExport
	 * @generated
	 */
	EClass getFormatExport();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.FormatExport#getNom <em>Nom</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Nom</em>'.
	 * @see fr.n7.evaluation.vue.FormatExport#getNom()
	 * @see #getFormatExport()
	 * @generated
	 */
	EAttribute getFormatExport_Nom();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.FormatExport#getFichierSortie <em>Fichier Sortie</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Fichier Sortie</em>'.
	 * @see fr.n7.evaluation.vue.FormatExport#getFichierSortie()
	 * @see #getFormatExport()
	 * @generated
	 */
	EAttribute getFormatExport_FichierSortie();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.FormatExport#getSeparateur <em>Separateur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Separateur</em>'.
	 * @see fr.n7.evaluation.vue.FormatExport#getSeparateur()
	 * @see #getFormatExport()
	 * @generated
	 */
	EAttribute getFormatExport_Separateur();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.FormatExport#isEnTete <em>En Tete</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>En Tete</em>'.
	 * @see fr.n7.evaluation.vue.FormatExport#isEnTete()
	 * @see #getFormatExport()
	 * @generated
	 */
	EAttribute getFormatExport_EnTete();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.FormatExport#getSource <em>Source</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Source</em>'.
	 * @see fr.n7.evaluation.vue.FormatExport#getSource()
	 * @see #getFormatExport()
	 * @generated
	 */
	EAttribute getFormatExport_Source();

	/**
	 * Returns the meta object for the reference '{@link fr.n7.evaluation.vue.FormatExport#getFiltre <em>Filtre</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the reference '<em>Filtre</em>'.
	 * @see fr.n7.evaluation.vue.FormatExport#getFiltre()
	 * @see #getFormatExport()
	 * @generated
	 */
	EReference getFormatExport_Filtre();

	/**
	 * Returns the meta object for the containment reference list '{@link fr.n7.evaluation.vue.FormatExport#getColonnes <em>Colonnes</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the containment reference list '<em>Colonnes</em>'.
	 * @see fr.n7.evaluation.vue.FormatExport#getColonnes()
	 * @see #getFormatExport()
	 * @generated
	 */
	EReference getFormatExport_Colonnes();

	/**
	 * Returns the meta object for class '{@link fr.n7.evaluation.vue.ColonneExport <em>Colonne Export</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for class '<em>Colonne Export</em>'.
	 * @see fr.n7.evaluation.vue.ColonneExport
	 * @generated
	 */
	EClass getColonneExport();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.ColonneExport#getEnTete <em>En Tete</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>En Tete</em>'.
	 * @see fr.n7.evaluation.vue.ColonneExport#getEnTete()
	 * @see #getColonneExport()
	 * @generated
	 */
	EAttribute getColonneExport_EnTete();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.ColonneExport#getType <em>Type</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Type</em>'.
	 * @see fr.n7.evaluation.vue.ColonneExport#getType()
	 * @see #getColonneExport()
	 * @generated
	 */
	EAttribute getColonneExport_Type();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.ColonneExport#getValeur <em>Valeur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Valeur</em>'.
	 * @see fr.n7.evaluation.vue.ColonneExport#getValeur()
	 * @see #getColonneExport()
	 * @generated
	 */
	EAttribute getColonneExport_Valeur();

	/**
	 * Returns the meta object for the attribute '{@link fr.n7.evaluation.vue.ColonneExport#isNormaliser <em>Normaliser</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for the attribute '<em>Normaliser</em>'.
	 * @see fr.n7.evaluation.vue.ColonneExport#isNormaliser()
	 * @see #getColonneExport()
	 * @generated
	 */
	EAttribute getColonneExport_Normaliser();

	/**
	 * Returns the meta object for enum '{@link fr.n7.evaluation.vue.SourceNote <em>Source Note</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Source Note</em>'.
	 * @see fr.n7.evaluation.vue.SourceNote
	 * @generated
	 */
	EEnum getSourceNote();

	/**
	 * Returns the meta object for enum '{@link fr.n7.evaluation.vue.Comparateur <em>Comparateur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Comparateur</em>'.
	 * @see fr.n7.evaluation.vue.Comparateur
	 * @generated
	 */
	EEnum getComparateur();

	/**
	 * Returns the meta object for enum '{@link fr.n7.evaluation.vue.OperateurLogique <em>Operateur Logique</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Operateur Logique</em>'.
	 * @see fr.n7.evaluation.vue.OperateurLogique
	 * @generated
	 */
	EEnum getOperateurLogique();

	/**
	 * Returns the meta object for enum '{@link fr.n7.evaluation.vue.Couleur <em>Couleur</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Couleur</em>'.
	 * @see fr.n7.evaluation.vue.Couleur
	 * @generated
	 */
	EEnum getCouleur();

	/**
	 * Returns the meta object for enum '{@link fr.n7.evaluation.vue.TypeColonne <em>Type Colonne</em>}'.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the meta object for enum '<em>Type Colonne</em>'.
	 * @see fr.n7.evaluation.vue.TypeColonne
	 * @generated
	 */
	EEnum getTypeColonne();

	/**
	 * Returns the factory that creates the instances of the model.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @return the factory that creates the instances of the model.
	 * @generated
	 */
	VueFactory getVueFactory();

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
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.impl.VueImpl <em>Vue</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.impl.VueImpl
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getVue()
		 * @generated
		 */
		EClass VUE = eINSTANCE.getVue();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute VUE__NOM = eINSTANCE.getVue_Nom();

		/**
		 * The meta object literal for the '<em><b>Releve</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference VUE__RELEVE = eINSTANCE.getVue_Releve();

		/**
		 * The meta object literal for the '<em><b>Requetes</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference VUE__REQUETES = eINSTANCE.getVue_Requetes();

		/**
		 * The meta object literal for the '<em><b>Mise En Evidence</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference VUE__MISE_EN_EVIDENCE = eINSTANCE.getVue_MiseEnEvidence();

		/**
		 * The meta object literal for the '<em><b>Graphiques</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference VUE__GRAPHIQUES = eINSTANCE.getVue_Graphiques();

		/**
		 * The meta object literal for the '<em><b>Formats Export</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference VUE__FORMATS_EXPORT = eINSTANCE.getVue_FormatsExport();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.impl.RequeteImpl <em>Requete</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.impl.RequeteImpl
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getRequete()
		 * @generated
		 */
		EClass REQUETE = eINSTANCE.getRequete();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REQUETE__NOM = eINSTANCE.getRequete_Nom();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.impl.RequeteSeuilImpl <em>Requete Seuil</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.impl.RequeteSeuilImpl
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getRequeteSeuil()
		 * @generated
		 */
		EClass REQUETE_SEUIL = eINSTANCE.getRequeteSeuil();

		/**
		 * The meta object literal for the '<em><b>Source</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REQUETE_SEUIL__SOURCE = eINSTANCE.getRequeteSeuil_Source();

		/**
		 * The meta object literal for the '<em><b>Comparateur</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REQUETE_SEUIL__COMPARATEUR = eINSTANCE.getRequeteSeuil_Comparateur();

		/**
		 * The meta object literal for the '<em><b>Seuil</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REQUETE_SEUIL__SEUIL = eINSTANCE.getRequeteSeuil_Seuil();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.impl.RequeteEcartMoyenneImpl <em>Requete Ecart Moyenne</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.impl.RequeteEcartMoyenneImpl
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getRequeteEcartMoyenne()
		 * @generated
		 */
		EClass REQUETE_ECART_MOYENNE = eINSTANCE.getRequeteEcartMoyenne();

		/**
		 * The meta object literal for the '<em><b>Source</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REQUETE_ECART_MOYENNE__SOURCE = eINSTANCE.getRequeteEcartMoyenne_Source();

		/**
		 * The meta object literal for the '<em><b>Multiple Ecart Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REQUETE_ECART_MOYENNE__MULTIPLE_ECART_TYPE = eINSTANCE.getRequeteEcartMoyenne_MultipleEcartType();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.impl.RequeteGroupeImpl <em>Requete Groupe</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.impl.RequeteGroupeImpl
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getRequeteGroupe()
		 * @generated
		 */
		EClass REQUETE_GROUPE = eINSTANCE.getRequeteGroupe();

		/**
		 * The meta object literal for the '<em><b>Groupe</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference REQUETE_GROUPE__GROUPE = eINSTANCE.getRequeteGroupe_Groupe();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.impl.RequeteAbsenceImpl <em>Requete Absence</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.impl.RequeteAbsenceImpl
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getRequeteAbsence()
		 * @generated
		 */
		EClass REQUETE_ABSENCE = eINSTANCE.getRequeteAbsence();

		/**
		 * The meta object literal for the '<em><b>Absence</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REQUETE_ABSENCE__ABSENCE = eINSTANCE.getRequeteAbsence_Absence();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.impl.RequeteComposeeImpl <em>Requete Composee</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.impl.RequeteComposeeImpl
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getRequeteComposee()
		 * @generated
		 */
		EClass REQUETE_COMPOSEE = eINSTANCE.getRequeteComposee();

		/**
		 * The meta object literal for the '<em><b>Operateur</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute REQUETE_COMPOSEE__OPERATEUR = eINSTANCE.getRequeteComposee_Operateur();

		/**
		 * The meta object literal for the '<em><b>Operandes</b></em>' reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference REQUETE_COMPOSEE__OPERANDES = eINSTANCE.getRequeteComposee_Operandes();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.impl.MiseEnEvidenceImpl <em>Mise En Evidence</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.impl.MiseEnEvidenceImpl
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getMiseEnEvidence()
		 * @generated
		 */
		EClass MISE_EN_EVIDENCE = eINSTANCE.getMiseEnEvidence();

		/**
		 * The meta object literal for the '<em><b>Requete</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference MISE_EN_EVIDENCE__REQUETE = eINSTANCE.getMiseEnEvidence_Requete();

		/**
		 * The meta object literal for the '<em><b>Couleur</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute MISE_EN_EVIDENCE__COULEUR = eINSTANCE.getMiseEnEvidence_Couleur();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.impl.GraphiqueImpl <em>Graphique</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.impl.GraphiqueImpl
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getGraphique()
		 * @generated
		 */
		EClass GRAPHIQUE = eINSTANCE.getGraphique();

		/**
		 * The meta object literal for the '<em><b>Titre</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute GRAPHIQUE__TITRE = eINSTANCE.getGraphique_Titre();

		/**
		 * The meta object literal for the '<em><b>Source</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute GRAPHIQUE__SOURCE = eINSTANCE.getGraphique_Source();

		/**
		 * The meta object literal for the '<em><b>Fichier Sortie</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute GRAPHIQUE__FICHIER_SORTIE = eINSTANCE.getGraphique_FichierSortie();

		/**
		 * The meta object literal for the '<em><b>Filtre</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference GRAPHIQUE__FILTRE = eINSTANCE.getGraphique_Filtre();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.impl.HistogrammeImpl <em>Histogramme</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.impl.HistogrammeImpl
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getHistogramme()
		 * @generated
		 */
		EClass HISTOGRAMME = eINSTANCE.getHistogramme();

		/**
		 * The meta object literal for the '<em><b>Largeur Intervalle</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HISTOGRAMME__LARGEUR_INTERVALLE = eINSTANCE.getHistogramme_LargeurIntervalle();

		/**
		 * The meta object literal for the '<em><b>Categorie Decoupage</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute HISTOGRAMME__CATEGORIE_DECOUPAGE = eINSTANCE.getHistogramme_CategorieDecoupage();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.impl.SecteursImpl <em>Secteurs</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.impl.SecteursImpl
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getSecteurs()
		 * @generated
		 */
		EClass SECTEURS = eINSTANCE.getSecteurs();

		/**
		 * The meta object literal for the '<em><b>Seuil Reussite</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute SECTEURS__SEUIL_REUSSITE = eINSTANCE.getSecteurs_SeuilReussite();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.impl.FormatExportImpl <em>Format Export</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.impl.FormatExportImpl
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getFormatExport()
		 * @generated
		 */
		EClass FORMAT_EXPORT = eINSTANCE.getFormatExport();

		/**
		 * The meta object literal for the '<em><b>Nom</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute FORMAT_EXPORT__NOM = eINSTANCE.getFormatExport_Nom();

		/**
		 * The meta object literal for the '<em><b>Fichier Sortie</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute FORMAT_EXPORT__FICHIER_SORTIE = eINSTANCE.getFormatExport_FichierSortie();

		/**
		 * The meta object literal for the '<em><b>Separateur</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute FORMAT_EXPORT__SEPARATEUR = eINSTANCE.getFormatExport_Separateur();

		/**
		 * The meta object literal for the '<em><b>En Tete</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute FORMAT_EXPORT__EN_TETE = eINSTANCE.getFormatExport_EnTete();

		/**
		 * The meta object literal for the '<em><b>Source</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute FORMAT_EXPORT__SOURCE = eINSTANCE.getFormatExport_Source();

		/**
		 * The meta object literal for the '<em><b>Filtre</b></em>' reference feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference FORMAT_EXPORT__FILTRE = eINSTANCE.getFormatExport_Filtre();

		/**
		 * The meta object literal for the '<em><b>Colonnes</b></em>' containment reference list feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EReference FORMAT_EXPORT__COLONNES = eINSTANCE.getFormatExport_Colonnes();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.impl.ColonneExportImpl <em>Colonne Export</em>}' class.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.impl.ColonneExportImpl
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getColonneExport()
		 * @generated
		 */
		EClass COLONNE_EXPORT = eINSTANCE.getColonneExport();

		/**
		 * The meta object literal for the '<em><b>En Tete</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COLONNE_EXPORT__EN_TETE = eINSTANCE.getColonneExport_EnTete();

		/**
		 * The meta object literal for the '<em><b>Type</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COLONNE_EXPORT__TYPE = eINSTANCE.getColonneExport_Type();

		/**
		 * The meta object literal for the '<em><b>Valeur</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COLONNE_EXPORT__VALEUR = eINSTANCE.getColonneExport_Valeur();

		/**
		 * The meta object literal for the '<em><b>Normaliser</b></em>' attribute feature.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @generated
		 */
		EAttribute COLONNE_EXPORT__NORMALISER = eINSTANCE.getColonneExport_Normaliser();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.SourceNote <em>Source Note</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.SourceNote
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getSourceNote()
		 * @generated
		 */
		EEnum SOURCE_NOTE = eINSTANCE.getSourceNote();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.Comparateur <em>Comparateur</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.Comparateur
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getComparateur()
		 * @generated
		 */
		EEnum COMPARATEUR = eINSTANCE.getComparateur();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.OperateurLogique <em>Operateur Logique</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.OperateurLogique
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getOperateurLogique()
		 * @generated
		 */
		EEnum OPERATEUR_LOGIQUE = eINSTANCE.getOperateurLogique();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.Couleur <em>Couleur</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.Couleur
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getCouleur()
		 * @generated
		 */
		EEnum COULEUR = eINSTANCE.getCouleur();

		/**
		 * The meta object literal for the '{@link fr.n7.evaluation.vue.TypeColonne <em>Type Colonne</em>}' enum.
		 * <!-- begin-user-doc -->
		 * <!-- end-user-doc -->
		 * @see fr.n7.evaluation.vue.TypeColonne
		 * @see fr.n7.evaluation.vue.impl.VuePackageImpl#getTypeColonne()
		 * @generated
		 */
		EEnum TYPE_COLONNE = eINSTANCE.getTypeColonne();

	}

} //VuePackage
