package com.killianreine.arbre_simple;

import javax.swing.event.TreeSelectionEvent;
import javax.swing.event.TreeSelectionListener;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreePath;

public class SelectionListener implements TreeSelectionListener {
	private final MainFrame frame;

	public SelectionListener(MainFrame frame) {
		this.frame = frame;
	}

	@Override
	public void valueChanged(TreeSelectionEvent e) {
		TreePath chemin = e.getNewLeadSelectionPath();
		if (chemin == null) {
			return; // la sélection a été vidée
		}

		// Le dernier élément du chemin est le nœud sélectionné
		DefaultMutableTreeNode noeud = (DefaultMutableTreeNode) chemin.getLastPathComponent();

		String type = noeud.isRoot() ? "racine" : noeud.isLeaf() ? "feuille" : "nœud";
		frame.afficherDetails(noeud.toString(), type, construireChemin(chemin));
	}

	/** Transforme [Mon projet, src, Main.java] en « Mon projet / src / Main.java ». */
	private String construireChemin(TreePath chemin) {
		StringBuilder texte = new StringBuilder();
		for (Object element : chemin.getPath()) {
			if (texte.length() > 0) {
				texte.append(" / ");
			}
			texte.append(element);
		}
		return texte.toString();
	}
}
