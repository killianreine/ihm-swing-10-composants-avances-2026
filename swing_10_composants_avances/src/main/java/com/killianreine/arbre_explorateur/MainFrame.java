package com.killianreine.arbre_explorateur;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTree;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.DefaultTreeModel;
import javax.swing.tree.TreePath;
import javax.swing.tree.TreeSelectionModel;

public class MainFrame extends JFrame {
	private DefaultTreeModel modele;
	private JTree arbre;

	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Explorateur");
		setSize(520, 420);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		initArbre();
		initBoutons();
	}

	public void initArbre() {
		DefaultMutableTreeNode racine = creerNoeud(new Element("Documents", true));
		DefaultMutableTreeNode cours = creerNoeud(new Element("Cours", true));
		cours.add(creerNoeud(new Element("swing.pdf", false)));
		racine.add(cours);
		racine.add(creerNoeud(new Element("Photos", true)));
		racine.add(creerNoeud(new Element("notes.txt", false)));

		modele = new DefaultTreeModel(racine);
		// Un nœud sans enfant reste affiché comme un dossier s'il PEUT en avoir
		modele.setAsksAllowsChildren(true);

		arbre = new JTree(modele);
		arbre.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
		arbre.setSelectionRow(0);
		add(new JScrollPane(arbre), BorderLayout.CENTER);
	}

	public void initBoutons() {
		JButton dossier = new JButton("Nouveau dossier");
		dossier.addActionListener(e -> ajouter(true));
		JButton fichier = new JButton("Nouveau fichier");
		fichier.addActionListener(e -> ajouter(false));
		JButton renommer = new JButton("Renommer");
		renommer.addActionListener(e -> renommer());
		JButton supprimer = new JButton("Supprimer");
		supprimer.addActionListener(e -> supprimer());

		JPanel bas = new JPanel(new FlowLayout());
		bas.add(dossier);
		bas.add(fichier);
		bas.add(renommer);
		bas.add(supprimer);
		add(bas, BorderLayout.SOUTH);
	}

	/** Un nœud de dossier peut avoir des enfants, un nœud de fichier non. */
	private DefaultMutableTreeNode creerNoeud(Element element) {
		return new DefaultMutableTreeNode(element, element.isDossier());
	}

	private DefaultMutableTreeNode noeudSelectionne() {
		TreePath chemin = arbre.getSelectionPath();
		return chemin == null ? null : (DefaultMutableTreeNode) chemin.getLastPathComponent();
	}

	public void ajouter(boolean dossier) {
		DefaultMutableTreeNode selection = noeudSelectionne();
		if (selection == null) {
			return;
		}
		// Si un fichier est sélectionné, on ajoute dans son dossier parent
		DefaultMutableTreeNode parent = selection.getAllowsChildren()
				? selection
				: (DefaultMutableTreeNode) selection.getParent();

		String nom = JOptionPane.showInputDialog(this, "Nom :", dossier ? "Nouveau dossier" : "Nouveau fichier",
				JOptionPane.QUESTION_MESSAGE);
		if (nom == null || nom.trim().isEmpty()) {
			return; // annulé
		}

		DefaultMutableTreeNode nouveau = creerNoeud(new Element(nom.trim(), dossier));
		// On passe par le MODÈLE : il prévient l'arbre, qui se redessine
		modele.insertNodeInto(nouveau, parent, parent.getChildCount());

		TreePath chemin = new TreePath(nouveau.getPath());
		arbre.scrollPathToVisible(chemin);
		arbre.setSelectionPath(chemin);
	}

	public void renommer() {
		DefaultMutableTreeNode selection = noeudSelectionne();
		if (selection == null) {
			return;
		}
		Element element = (Element) selection.getUserObject();
		String nom = (String) JOptionPane.showInputDialog(this, "Nouveau nom :", "Renommer",
				JOptionPane.QUESTION_MESSAGE, null, null, element.getNom());
		if (nom != null && !nom.trim().isEmpty()) {
			element.setNom(nom.trim());
			modele.nodeChanged(selection); // l'objet a changé : on prévient le modèle
		}
	}

	public void supprimer() {
		DefaultMutableTreeNode selection = noeudSelectionne();
		if (selection == null || selection.isRoot()) {
			JOptionPane.showMessageDialog(this, "Impossible de supprimer la racine.", "Suppression",
					JOptionPane.WARNING_MESSAGE);
			return;
		}
		int reponse = JOptionPane.showConfirmDialog(this,
				"Supprimer « " + selection + " » et tout son contenu ?",
				"Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
		if (reponse == JOptionPane.YES_OPTION) {
			modele.removeNodeFromParent(selection);
		}
	}
}
