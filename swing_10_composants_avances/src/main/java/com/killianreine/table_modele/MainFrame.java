package com.killianreine.table_modele;

import java.awt.BorderLayout;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;

public class MainFrame extends JFrame {
	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Une JTable et son modèle");
		setSize(600, 250);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		ModeleProduits modele = new ModeleProduits();
		modele.ajouter(new Produit("Clavier mécanique", "Clavier", 89.90, 12, true));
		modele.ajouter(new Produit("Souris sans fil", "Souris", 24.50, 0, false));
		modele.ajouter(new Produit("Écran 27 pouces", "Écran", 249.00, 5, true));

		JTable table = new JTable(modele);
		// Une JTable doit TOUJOURS être placée dans un JScrollPane pour afficher ses en-têtes
		add(new JScrollPane(table), BorderLayout.CENTER);
	}
}
