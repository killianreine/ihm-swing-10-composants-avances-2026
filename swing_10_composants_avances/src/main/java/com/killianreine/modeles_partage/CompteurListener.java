package com.killianreine.modeles_partage;

import javax.swing.JLabel;
import javax.swing.ListModel;
import javax.swing.event.ListDataEvent;
import javax.swing.event.ListDataListener;

/**
 * Écoute le modèle : à chaque ajout ou suppression, le compteur est mis à jour.
 */
public class CompteurListener implements ListDataListener {
	private final ListModel<String> modele;
	private final JLabel compteur;

	public CompteurListener(ListModel<String> modele, JLabel compteur) {
		this.modele = modele;
		this.compteur = compteur;
	}

	@Override
	public void intervalAdded(ListDataEvent e) {
		mettreAJour();
	}

	@Override
	public void intervalRemoved(ListDataEvent e) {
		mettreAJour();
	}

	@Override
	public void contentsChanged(ListDataEvent e) {
		mettreAJour();
	}

	private void mettreAJour() {
		compteur.setText("Éléments : " + modele.getSize());
	}
}
