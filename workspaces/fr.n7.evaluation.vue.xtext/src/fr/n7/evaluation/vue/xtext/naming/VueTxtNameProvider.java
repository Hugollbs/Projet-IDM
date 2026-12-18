package fr.n7.evaluation.vue.xtext.naming;

import org.eclipse.xtext.naming.DefaultDeclarativeQualifiedNameProvider;
import org.eclipse.xtext.naming.QualifiedName;

import fr.n7.evaluation.vue.Requete;

public class VueTxtNameProvider extends DefaultDeclarativeQualifiedNameProvider {

	// une requête est identifiée par son nom
	public QualifiedName qualifiedName(Requete requete) {
		if (requete.getNom() == null) {
			return null;
		}
		return QualifiedName.create(requete.getNom());
	}
}
