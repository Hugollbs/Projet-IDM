package fr.n7.evaluation.grille.xtext.scoping;

import java.util.Collections;

import org.eclipse.emf.common.util.URI;
import org.eclipse.emf.ecore.EObject;
import org.eclipse.emf.ecore.resource.Resource;
import org.eclipse.xtext.naming.QualifiedName;
import org.eclipse.xtext.resource.EObjectDescription;
import org.eclipse.xtext.resource.IEObjectDescription;
import org.eclipse.xtext.scoping.IScope;


public class UriScope implements IScope {

	private final Resource ressource;

	public UriScope(Resource ressource) {
		this.ressource = ressource;
	}

	@Override
	public IEObjectDescription getSingleElement(QualifiedName nom) {
		try {
			URI uri = URI.createURI(nom.toString()).resolve(ressource.getURI());
			EObject objet = ressource.getResourceSet().getEObject(uri, true);
			if (objet == null) {
				return null;
			}
			return EObjectDescription.create(nom, objet);
		} catch (RuntimeException e) {
			return null;
		}
	}

	@Override
	public Iterable<IEObjectDescription> getElements(QualifiedName nom) {
		IEObjectDescription element = getSingleElement(nom);
		if (element == null) {
			return Collections.emptyList();
		}
		return Collections.singletonList(element);
	}

	@Override
	public IEObjectDescription getSingleElement(EObject objet) {
		return null;
	}

	@Override
	public Iterable<IEObjectDescription> getElements(EObject objet) {
		return Collections.emptyList();
	}

	@Override
	public Iterable<IEObjectDescription> getAllElements() {
		return Collections.emptyList();
	}
}
