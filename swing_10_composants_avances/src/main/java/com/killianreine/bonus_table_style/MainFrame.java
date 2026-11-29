package com.killianreine.bonus_table_style;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.border.EmptyBorder;

public class MainFrame extends JFrame {
	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Une JTable stylisée");
		setSize(700, 320);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		ModeleProduits modele = new ModeleProduits();
		modele.ajouter(new Produit("Clavier mécanique", "Clavier", 89.90, 12, true));
		modele.ajouter(new Produit("Souris sans fil", "Souris", 24.50, 0, false));
		modele.ajouter(new Produit("Écran 27 pouces", "Écran", 249.00, 5, true));
		modele.ajouter(new Produit("Casque audio", "Audio", 59.99, 8, true));
		modele.ajouter(new Produit("Tapis de souris", "Souris", 9.90, 40, true));

		JTable table = new JTable(modele);

		// Aspect général
		table.setRowHeight(32);
		table.setShowGrid(false);
		table.setIntercellSpacing(new Dimension(0, 0));
		table.setFillsViewportHeight(true); // le fond blanc remplit toute la zone

		// Renderers : par type de colonne, puis pour des colonnes précises
		table.setDefaultRenderer(String.class, new ZebreRenderer());
		table.setDefaultRenderer(Boolean.class, new CaseRenderer());
		table.getColumnModel().getColumn(2).setCellRenderer(new PrixRenderer());
		table.getColumnModel().getColumn(3).setCellRenderer(new StockRenderer());
		table.getTableHeader().setDefaultRenderer(new EnTeteRenderer());

		JScrollPane defilement = new JScrollPane(table);
		defilement.setBorder(new EmptyBorder(0, 0, 0, 0));
		defilement.getViewport().setBackground(Color.WHITE);
		add(defilement, BorderLayout.CENTER);
	}
}
