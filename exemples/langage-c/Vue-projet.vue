<?xml version="1.0" encoding="ASCII"?>
<vue:Vue xmi:version="2.0" xmlns:xmi="http://www.omg.org/XMI" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xmlns:vue="http://fr.n7.evaluation/vue" nom="Vue-projet-LangageC">
  <releve href="Releve-projet.resultats#/"/>
  <requetes xsi:type="vue:RequeteSeuil" nom="Zero" source="finale" comparateur="egal"/>
  <requetes xsi:type="vue:RequeteSeuil" nom="SousLaMoyenne" source="finale" seuil="10.0"/>
  <requetes xsi:type="vue:RequeteEcartMoyenne" nom="HorsEcartType" source="finale"/>
  <requetes xsi:type="vue:RequeteGroupe" nom="GroupeCD">
    <groupe href="LangageC.matiere#//@groupes.1"/>
  </requetes>
  <requetes xsi:type="vue:RequeteAbsence" nom="AbsentsInjustifies" absence="injustifiee"/>
  <requetes xsi:type="vue:RequeteComposee" nom="CDSousLaMoyenne" operandes="//@requetes.3 //@requetes.1"/>
  <miseEnEvidence requete="//@requetes.1" couleur="orange"/>
  <miseEnEvidence requete="//@requetes.0"/>
  <graphiques xsi:type="vue:Histogramme" titre="Notes finales par intervalle de 2 points" source="finale" fichierSortie="histogramme-notes.svg"/>
  <graphiques xsi:type="vue:Histogramme" titre="Notes finales par groupe de TD" source="finale" fichierSortie="histogramme-par-groupe.svg" largeurIntervalle="4.0" categorieDecoupage="TD"/>
  <graphiques xsi:type="vue:Secteurs" titre="R&#xe9;ussite au projet (seuil 10)" source="finale" fichierSortie="secteurs-reussite.svg"/>
  <formatsExport nom="Scolarite" fichierSortie="notes-scolarite.csv" source="finale">
    <colonnes enTete="CODE_MAQUETTE" valeur="N5EN03C"/>
    <colonnes enTete="TYPE_CONTROLE" valeur="PROJET"/>
    <colonnes enTete="NUMERO_SESSION" valeur="1"/>
    <colonnes enTete="CODE_APPRENANT" type="metaDonnee" valeur="code"/>
    <colonnes enTete="NOM_FAMILLE" type="nom"/>
    <colonnes enTete="PRENOM" type="prenom"/>
    <colonnes enTete="NOTE" type="note" normaliser="true"/>
  </formatsExport>
  <formatsExport nom="Pre-jury" fichierSortie="notes-pre-jury.csv" separateur=";" source="finale" filtre="//@requetes.2">
    <colonnes enTete="Etudiant" type="nom"/>
    <colonnes enTete="Groupe" type="groupe"/>
    <colonnes enTete="Absence" type="absence"/>
    <colonnes enTete="Note" type="note"/>
    <colonnes enTete="Commentaire" type="commentaire"/>
  </formatsExport>
</vue:Vue>
