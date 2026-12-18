<?xml version="1.0" encoding="UTF-8"?>
<vue:Vue xmi:version="2.0" xmlns:xmi="http://www.omg.org/XMI" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xmlns:vue="http://fr.n7.evaluation/vue" nom="Vue-projet-LangageC" releve="Releve-projet.resultats#/">
  <requetes xsi:type="vue:RequeteSeuil" nom="Zero" source="finale" comparateur="egal" seuil="0"/>
  <requetes xsi:type="vue:RequeteSeuil" nom="SousLaMoyenne" source="finale" comparateur="inferieur" seuil="10"/>
  <requetes xsi:type="vue:RequeteEcartMoyenne" nom="HorsEcartType" source="finale" multipleEcartType="1.0"/>
  <requetes xsi:type="vue:RequeteGroupe" nom="GroupeCD" groupe="LangageC.matiere#//@groupes.1"/>
  <requetes xsi:type="vue:RequeteAbsence" nom="AbsentsInjustifies" absence="injustifiee"/>
  <requetes xsi:type="vue:RequeteComposee" nom="CDSousLaMoyenne" operateur="et" operandes="//@requetes.3 //@requetes.1"/>
  <miseEnEvidence requete="//@requetes.1" couleur="orange"/>
  <miseEnEvidence requete="//@requetes.0" couleur="rouge"/>
  <graphiques xsi:type="vue:Histogramme" titre="Notes finales par intervalle de 2 points" source="finale" fichierSortie="histogramme-notes.svg" largeurIntervalle="2.0"/>
  <graphiques xsi:type="vue:Histogramme" titre="Notes finales par groupe de TD" source="finale" fichierSortie="histogramme-par-groupe.svg" largeurIntervalle="4.0" categorieDecoupage="TD"/>
  <graphiques xsi:type="vue:Secteurs" titre="Réussite au projet (seuil 10)" source="finale" fichierSortie="secteurs-reussite.svg" seuilReussite="10.0"/>
  <formatsExport nom="Scolarite" fichierSortie="notes-scolarite.csv" separateur="," enTete="true" source="finale">
    <colonnes enTete="CODE_MAQUETTE" type="constante" valeur="N5EN03C"/>
    <colonnes enTete="TYPE_CONTROLE" type="constante" valeur="PROJET"/>
    <colonnes enTete="NUMERO_SESSION" type="constante" valeur="1"/>
    <colonnes enTete="CODE_APPRENANT" type="metaDonnee" valeur="code"/>
    <colonnes enTete="NOM_FAMILLE" type="nom"/>
    <colonnes enTete="PRENOM" type="prenom"/>
    <colonnes enTete="NOTE" type="note" normaliser="true"/>
  </formatsExport>
  <formatsExport nom="Pre-jury" fichierSortie="notes-pre-jury.csv" separateur=";" enTete="true" source="finale" filtre="//@requetes.2">
    <colonnes enTete="Etudiant" type="nom"/>
    <colonnes enTete="Groupe" type="groupe"/>
    <colonnes enTete="Absence" type="absence"/>
    <colonnes enTete="Note" type="note" normaliser="false"/>
    <colonnes enTete="Commentaire" type="commentaire"/>
  </formatsExport>
</vue:Vue>
