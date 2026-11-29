package com.killianreine.modeles_perso;

import java.util.ArrayList;
import java.util.List;

import javax.swing.AbstractListModel;

/**
 * Notre propre modèle de liste : il range les tâches dans une ArrayList
 * et PRÉVIENT les vues à chaque modification grâce aux méthodes fire...().
 */
public class ModeleTaches extends AbstractListModel<Tache> {
	private final List<Tache> taches = new ArrayList<>();

	// --- Les deux méthodes imposées par ListModel ---

	@Override
	public int getSize() {
		return taches.size();
	}

	@Override
	public Tache getElementAt(int index) {
		return taches.get(index);
	}

	// --- Nos méthodes de modification ---

	public void ajouter(Tache tache) {
		taches.add(tache);
		int index = taches.size() - 1;
		fireIntervalAdded(this, index, index);
	}

	public void supprimer(int index) {
		taches.remove(index);
		fireIntervalRemoved(this, index, index);
	}

	public void basculer(int index) {
		taches.get(index).basculer();
		fireContentsChanged(this, index, index);
	}

	public int nombreTerminees() {
		int total = 0;
		for (Tache tache : taches) {
			if (tache.isTerminee()) {
				total++;
			}
		}
		return total;
	}
}
