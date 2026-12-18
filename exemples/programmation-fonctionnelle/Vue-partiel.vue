<?xml version="1.0" encoding="UTF-8"?>
<vue:Vue xmi:version="2.0" xmlns:xmi="http://www.omg.org/XMI" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xmlns:vue="http://fr.n7.evaluation/vue" nom="Vue-partiel" releve="Releve-partiel.resultats#/">
  <requetes xsi:type="vue:RequeteSeuil" nom="Zero" source="finale" comparateur="egal" seuil="0"/>
  <requetes xsi:type="vue:RequeteSeuil" nom="SousLaMoyenne" source="finale" comparateur="inferieur" seuil="10"/>
  <requetes xsi:type="vue:RequeteGroupe" nom="GroupeTD2" groupe="ProgFonctionnelle.matiere#//@groupes.1"/>
  <requetes xsi:type="vue:RequeteAbsence" nom="Absents" absence="justifiee"/>
  <miseEnEvidence requete="//@requetes.1" couleur="orange"/>
  <miseEnEvidence requete="//@requetes.0" couleur="rouge"/>
  <graphiques xsi:type="vue:Histogramme" titre="Notes finales par intervalle de 4 points" source="finale" fichierSortie="histogramme-partiel.svg" largeurIntervalle="4.0"/>
  <graphiques xsi:type="vue:Histogramme" titre="Notes finales par groupe de TD" source="finale" fichierSortie="histogramme-partiel-par-groupe.svg" largeurIntervalle="4.0" categorieDecoupage="TD"/>
  <graphiques xsi:type="vue:Secteurs" titre="Réussite au partiel (seuil 10)" source="finale" fichierSortie="secteurs-partiel.svg" seuilReussite="10.0"/>
  <formatsExport nom="Scolarite" fichierSortie="notes-partiel-scolarite.csv" separateur="," enTete="true" source="finale">
    <colonnes enTete="CODE_MAQUETTE" type="constante" valeur="N7EN02F"/>
    <colonnes enTete="TYPE_CONTROLE" type="constante" valeur="PARTIEL"/>
    <colonnes enTete="NUMERO_SESSION" type="constante" valeur="1"/>
    <colonnes enTete="CODE_APPRENANT" type="metaDonnee" valeur="code"/>
    <colonnes enTete="NOM_FAMILLE" type="nom"/>
    <colonnes enTete="PRENOM" type="prenom"/>
    <colonnes enTete="NOTE" type="note" normaliser="true"/>
  </formatsExport>
</vue:Vue>
