<?xml version="1.0" encoding="UTF-8"?>
<vue:Vue xmi:version="2.0" xmlns:xmi="http://www.omg.org/XMI" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" xmlns:vue="http://fr.n7.evaluation/vue" nom="Vue-projet-ko" releve="Releve-projet.resultats#/">
  <requetes xsi:type="vue:RequeteSeuil" nom="Excellents" source="finale" comparateur="superieur" seuil="25"/>
  <requetes xsi:type="vue:RequeteSeuil" nom="Excellents" source="finale" comparateur="inferieur" seuil="10"/>
  <requetes xsi:type="vue:RequeteEcartMoyenne" nom="HorsEcartType" source="finale" multipleEcartType="0"/>
  <requetes xsi:type="vue:RequeteComposee" nom="Boucle" operateur="et" operandes="//@requetes.3"/>
  <miseEnEvidence requete="//@requetes.1" couleur="orange"/>
  <miseEnEvidence requete="//@requetes.1" couleur="rouge"/>
  <graphiques xsi:type="vue:Histogramme" titre="Histogramme" source="finale" fichierSortie="notes.svg" largeurIntervalle="0"/>
  <graphiques xsi:type="vue:Secteurs" titre="Secteurs" source="finale" fichierSortie="secteurs.png" seuilReussite="10"/>
  <formatsExport nom="Scolarite" fichierSortie="notes.svg" separateur="," enTete="true" source="finale">
    <colonnes enTete="CODE_MAQUETTE" type="constante" valeur="N5EN03C,PROJET"/>
    <colonnes enTete="CODE_APPRENANT" type="metaDonnee"/>
    <colonnes enTete="NOTE" type="note"/>
    <colonnes enTete="NOTE" type="note" normaliser="true"/>
  </formatsExport>
</vue:Vue>
