package fr.n7.evaluation.grille.xtext.naming;

import org.eclipse.xtext.naming.DefaultDeclarativeQualifiedNameProvider;
import org.eclipse.xtext.naming.QualifiedName;

import fr.n7.evaluation.grille.Echelle;

public class GrilleTxtNameProvider extends DefaultDeclarativeQualifiedNameProvider {

	// une échelle est identifiée par son nom
	public QualifiedName qualifiedName(Echelle echelle) {
		if (echelle.getNom() == null) {
			return null;
		}
		return QualifiedName.create(echelle.getNom());
	}
}
