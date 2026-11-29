package com.killianreine.bonus_arbre_icones;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;

import javax.swing.JTree;
import javax.swing.border.EmptyBorder;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeCellRenderer;

/**
 * Choisit l'icône et la police de chaque nœud selon l'Element qu'il contient.
 */
public class ArbreRenderer extends DefaultTreeCellRenderer {
	private final IconeDossier iconeDossier = new IconeDossier();

	public ArbreRenderer() {
		setBackgroundSelectionColor(new Color(219, 228, 255));
		setBorderSelectionColor(null);
		setTextSelectionColor(new Color(30, 33, 41));
	}

	@Override
	public Component getTreeCellRendererComponent(JTree arbre, Object valeur, boolean selectionne,
			boolean deplie, boolean feuille, int ligne, boolean focus) {
		super.getTreeCellRendererComponent(arbre, valeur, selectionne, deplie, feuille, ligne, false);

		Element element = (Element) ((DefaultMutableTreeNode) valeur).getUserObject();
		if (element.isDossier()) {
			setIcon(iconeDossier);
			setFont(getFont().deriveFont(Font.BOLD));
		} else {
			setIcon(new IconeFichier(element.getNom()));
			setFont(getFont().deriveFont(Font.PLAIN));
		}
		setBorder(new EmptyBorder(2, 4, 2, 6));
		return this;
	}
}
