package com.killianreine.bonus_liste_cartes;

import java.awt.BorderLayout;

import javax.swing.DefaultListModel;
import javax.swing.JFrame;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.border.EmptyBorder;

public class MainFrame extends JFrame {
	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Une liste en cartes");
		setSize(380, 420);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		DefaultListModel<Personne> modele = new DefaultListModel<>();
		modele.addElement(new Personne("Ada Lovelace", "Développeuse", true));
		modele.addElement(new Personne("Alan Turing", "Chercheur", false));
		modele.addElement(new Personne("Grace Hopper", "Architecte logiciel", true));
		modele.addElement(new Personne("Linus Torvalds", "Mainteneur", true));

		JList<Personne> liste = new JList<>(modele);
		liste.setCellRenderer(new CarteRenderer());

		JScrollPane defilement = new JScrollPane(liste);
		defilement.setBorder(new EmptyBorder(0, 0, 0, 0));
		add(defilement, BorderLayout.CENTER);
	}
}
