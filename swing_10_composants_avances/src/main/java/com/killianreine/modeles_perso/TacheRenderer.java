package com.killianreine.modeles_perso;

import java.awt.Component;

import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

/**
 * Décide du TEXTE affiché pour chaque tâche : la JList appelle cette méthode
 * pour chaque ligne qu'elle doit dessiner.
 */
public class TacheRenderer extends DefaultListCellRenderer {
	@Override
	public Component getListCellRendererComponent(JList<?> liste, Object valeur, int index,
			boolean selectionne, boolean focus) {
		// Le parent gère les couleurs de sélection et renvoie... lui-même (un JLabel)
		super.getListCellRendererComponent(liste, valeur, index, selectionne, focus);

		Tache tache = (Tache) valeur;
		setText((tache.isTerminee() ? "[x] " : "[ ] ") + tache.getTitre());
		return this;
	}
}
