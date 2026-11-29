package com.killianreine.arbre_simple;

import java.awt.BorderLayout;
import java.awt.GridLayout;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTree;
import javax.swing.border.EmptyBorder;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreeSelectionModel;

public class MainFrame extends JFrame {
	private JTree arbre;
	private JLabel nom;
	private JLabel type;
	private JLabel chemin;

	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Un premier JTree");
		setSize(650, 380);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		initArbre();
		initDetails();
	}

	public void initArbre() {
		// 1. La racine
		DefaultMutableTreeNode racine = new DefaultMutableTreeNode("Mon projet");

		// 2. Les nœuds intermédiaires
		DefaultMutableTreeNode src = new DefaultMutableTreeNode("src");
		DefaultMutableTreeNode ressources = new DefaultMutableTreeNode("ressources");

		// 3. Les feuilles
		src.add(new DefaultMutableTreeNode("Main.java"));
		src.add(new DefaultMutableTreeNode("MainFrame.java"));
		ressources.add(new DefaultMutableTreeNode("logo.png"));

		// 4. On assemble l'arborescence
		racine.add(src);
		racine.add(ressources);
		racine.add(new DefaultMutableTreeNode("README.md"));

		arbre = new JTree(racine);
		arbre.getSelectionModel().setSelectionMode(TreeSelectionModel.SINGLE_TREE_SELECTION);
		arbre.expandRow(1); // déplie « src »
		arbre.addTreeSelectionListener(new SelectionListener(this));
	}

	public void initDetails() {
		nom = new JLabel("Nom : -");
		type = new JLabel("Type : -");
		chemin = new JLabel("Chemin : -");

		JPanel details = new JPanel(new GridLayout(3, 1, 0, 8));
		details.setBorder(new EmptyBorder(16, 16, 16, 16));
		details.add(nom);
		details.add(type);
		details.add(chemin);

		JPanel droite = new JPanel(new BorderLayout());
		droite.add(details, BorderLayout.NORTH);

		JSplitPane separation = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, new JScrollPane(arbre), droite);
		separation.setDividerLocation(220);
		add(separation, BorderLayout.CENTER);
	}

	/** Appelée par le SelectionListener avec les informations du nœud sélectionné. */
	public void afficherDetails(String nomNoeud, String typeNoeud, String cheminNoeud) {
		nom.setText("Nom : " + nomNoeud);
		type.setText("Type : " + typeNoeud);
		chemin.setText("Chemin : " + cheminNoeud);
	}
}
