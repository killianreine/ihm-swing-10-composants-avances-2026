package com.killianreine.bonus_arbre_icones;

import java.awt.BorderLayout;
import java.awt.Color;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.border.EmptyBorder;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;

public class MainFrame extends JFrame {
	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Un JTree avec des icônes");
		setSize(400, 420);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		DefaultMutableTreeNode racine = noeud("Mon projet", true);
		DefaultMutableTreeNode src = noeud("src", true);
		src.add(noeud("Main.java", false));
		src.add(noeud("MainFrame.java", false));
		DefaultMutableTreeNode doc = noeud("documentation", true);
		doc.add(noeud("cours.pdf", false));
		doc.add(noeud("schema.png", false));
		racine.add(src);
		racine.add(doc);
		racine.add(noeud("notes.txt", false));

		DefaultTreeModel modele = new DefaultTreeModel(racine);
		modele.setAsksAllowsChildren(true);

		JTree arbre = new JTree(modele);
		arbre.setCellRenderer(new ArbreRenderer());
		arbre.setRowHeight(26);            // plus d'air entre les lignes
		arbre.setShowsRootHandles(true);   // poignée devant la racine aussi
		arbre.setBorder(new EmptyBorder(8, 8, 8, 8));
		arbre.setBackground(Color.WHITE);
		for (int i = 0; i < arbre.getRowCount(); i++) {
			arbre.expandRow(i);
		}

		add(new JScrollPane(arbre), BorderLayout.CENTER);
	}

	private DefaultMutableTreeNode noeud(String nom, boolean dossier) {
		return new DefaultMutableTreeNode(new Element(nom, dossier), dossier);
	}
}
