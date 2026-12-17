/**
 */
package fr.n7.evaluation.vue.provider;


import fr.n7.evaluation.matiere.provider.ElementsItemProvider;

import fr.n7.evaluation.vue.Vue;
import fr.n7.evaluation.vue.VueFactory;
import fr.n7.evaluation.vue.VuePackage;

import java.util.Collection;
import java.util.List;

import org.eclipse.emf.common.notify.AdapterFactory;
import org.eclipse.emf.common.notify.Notification;

import org.eclipse.emf.common.util.ResourceLocator;

import org.eclipse.emf.ecore.EStructuralFeature;

import org.eclipse.emf.edit.provider.ComposeableAdapterFactory;
import org.eclipse.emf.edit.provider.IItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ItemPropertyDescriptor;
import org.eclipse.emf.edit.provider.ViewerNotification;

/**
 * This is the item provider adapter for a {@link fr.n7.evaluation.vue.Vue} object.
 * <!-- begin-user-doc -->
 * <!-- end-user-doc -->
 * @generated
 */
public class VueItemProvider extends ElementsItemProvider {
	/**
	 * This constructs an instance from a factory and a notifier.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	public VueItemProvider(AdapterFactory adapterFactory) {
		super(adapterFactory);
	}

	/**
	 * This returns the property descriptors for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public List<IItemPropertyDescriptor> getPropertyDescriptors(Object object) {
		if (itemPropertyDescriptors == null) {
			super.getPropertyDescriptors(object);

			addNomPropertyDescriptor(object);
			addRelevePropertyDescriptor(object);
		}
		return itemPropertyDescriptors;
	}

	/**
	 * This adds a property descriptor for the Nom feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addNomPropertyDescriptor(Object object) {
		itemPropertyDescriptors.add
			(createItemPropertyDescriptor
				(((ComposeableAdapterFactory)adapterFactory).getRootAdapterFactory(),
				 getResourceLocator(),
				 getString("_UI_Vue_nom_feature"),
				 getString("_UI_PropertyDescriptor_description", "_UI_Vue_nom_feature", "_UI_Vue_type"),
				 VuePackage.Literals.VUE__NOM,
				 true,
				 false,
				 false,
				 ItemPropertyDescriptor.GENERIC_VALUE_IMAGE,
				 null,
				 null));
	}

	/**
	 * This adds a property descriptor for the Releve feature.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	protected void addRelevePropertyDescriptor(Object object) {
		itemPropertyDescriptors.add
			(createItemPropertyDescriptor
				(((ComposeableAdapterFactory)adapterFactory).getRootAdapterFactory(),
				 getResourceLocator(),
				 getString("_UI_Vue_releve_feature"),
				 getString("_UI_PropertyDescriptor_description", "_UI_Vue_releve_feature", "_UI_Vue_type"),
				 VuePackage.Literals.VUE__RELEVE,
				 true,
				 false,
				 true,
				 null,
				 null,
				 null));
	}

	/**
	 * This specifies how to implement {@link #getChildren} and is used to deduce an appropriate feature for an
	 * {@link org.eclipse.emf.edit.command.AddCommand}, {@link org.eclipse.emf.edit.command.RemoveCommand} or
	 * {@link org.eclipse.emf.edit.command.MoveCommand} in {@link #createCommand}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Collection<? extends EStructuralFeature> getChildrenFeatures(Object object) {
		if (childrenFeatures == null) {
			super.getChildrenFeatures(object);
			childrenFeatures.add(VuePackage.Literals.VUE__REQUETES);
			childrenFeatures.add(VuePackage.Literals.VUE__MISE_EN_EVIDENCE);
			childrenFeatures.add(VuePackage.Literals.VUE__GRAPHIQUES);
			childrenFeatures.add(VuePackage.Literals.VUE__FORMATS_EXPORT);
		}
		return childrenFeatures;
	}

	/**
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected EStructuralFeature getChildFeature(Object object, Object child) {
		// Check the type of the specified child object and return the proper feature to use for
		// adding (see {@link AddCommand}) it as a child.

		return super.getChildFeature(object, child);
	}

	/**
	 * This returns Vue.gif.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public Object getImage(Object object) {
		return overlayImage(object, getResourceLocator().getImage("full/obj16/Vue"));
	}

	/**
	 * This returns the label text for the adapted class.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public String getText(Object object) {
		String label = ((Vue)object).getNom();
		return label == null || label.length() == 0 ?
			getString("_UI_Vue_type") :
			getString("_UI_Vue_type") + " " + label;
	}


	/**
	 * This handles model notifications by calling {@link #updateChildren} to update any cached
	 * children and by creating a viewer notification, which it passes to {@link #fireNotifyChanged}.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public void notifyChanged(Notification notification) {
		updateChildren(notification);

		switch (notification.getFeatureID(Vue.class)) {
			case VuePackage.VUE__NOM:
				fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), false, true));
				return;
			case VuePackage.VUE__REQUETES:
			case VuePackage.VUE__MISE_EN_EVIDENCE:
			case VuePackage.VUE__GRAPHIQUES:
			case VuePackage.VUE__FORMATS_EXPORT:
				fireNotifyChanged(new ViewerNotification(notification, notification.getNotifier(), true, false));
				return;
		}
		super.notifyChanged(notification);
	}

	/**
	 * This adds {@link org.eclipse.emf.edit.command.CommandParameter}s describing the children
	 * that can be created under this object.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	protected void collectNewChildDescriptors(Collection<Object> newChildDescriptors, Object object) {
		super.collectNewChildDescriptors(newChildDescriptors, object);

		newChildDescriptors.add
			(createChildParameter
				(VuePackage.Literals.VUE__REQUETES,
				 VueFactory.eINSTANCE.createRequeteSeuil()));

		newChildDescriptors.add
			(createChildParameter
				(VuePackage.Literals.VUE__REQUETES,
				 VueFactory.eINSTANCE.createRequeteEcartMoyenne()));

		newChildDescriptors.add
			(createChildParameter
				(VuePackage.Literals.VUE__REQUETES,
				 VueFactory.eINSTANCE.createRequeteGroupe()));

		newChildDescriptors.add
			(createChildParameter
				(VuePackage.Literals.VUE__REQUETES,
				 VueFactory.eINSTANCE.createRequeteAbsence()));

		newChildDescriptors.add
			(createChildParameter
				(VuePackage.Literals.VUE__REQUETES,
				 VueFactory.eINSTANCE.createRequeteComposee()));

		newChildDescriptors.add
			(createChildParameter
				(VuePackage.Literals.VUE__MISE_EN_EVIDENCE,
				 VueFactory.eINSTANCE.createMiseEnEvidence()));

		newChildDescriptors.add
			(createChildParameter
				(VuePackage.Literals.VUE__GRAPHIQUES,
				 VueFactory.eINSTANCE.createHistogramme()));

		newChildDescriptors.add
			(createChildParameter
				(VuePackage.Literals.VUE__GRAPHIQUES,
				 VueFactory.eINSTANCE.createSecteurs()));

		newChildDescriptors.add
			(createChildParameter
				(VuePackage.Literals.VUE__FORMATS_EXPORT,
				 VueFactory.eINSTANCE.createFormatExport()));
	}

	/**
	 * Return the resource locator for this item provider's resources.
	 * <!-- begin-user-doc -->
	 * <!-- end-user-doc -->
	 * @generated
	 */
	@Override
	public ResourceLocator getResourceLocator() {
		return VueEditPlugin.INSTANCE;
	}

}
