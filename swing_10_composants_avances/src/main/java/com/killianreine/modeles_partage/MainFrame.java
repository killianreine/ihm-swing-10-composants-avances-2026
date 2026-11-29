package com.killianreine.modeles_partage;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.DefaultComboBoxModel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;
import javax.swing.border.TitledBorder;

public class MainFrame extends JFrame {
	private DefaultComboBoxModel<String> modele; // UN SEUL modèle...
	private JList<String> liste;                 // ... affiché par deux vues
	private JComboBox<String> combo;
	private JTextField champ;

	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Un modèle, plusieurs vues");
		setSize(600, 360);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		initModele();
		initVues();
		initSaisie();
	}

	public void initModele() {
		modele = new DefaultComboBoxModel<>();
		modele.addElement("Java");
		modele.addElement("Python");
		modele.addElement("C++");
	}

	public void initVues() {
		liste = new JList<>(modele);
		combo = new JComboBox<>(modele);

		JPanel panneauListe = new JPanel(new BorderLayout());
		panneauListe.setBorder(new TitledBorder("Vue 1 : JList"));
		panneauListe.add(new JScrollPane(liste), BorderLayout.CENTER);

		JPanel panneauCombo = new JPanel(new BorderLayout(0, 12));
		panneauCombo.setBorder(new TitledBorder("Vue 2 : JComboBox"));
		panneauCombo.add(combo, BorderLayout.NORTH);

		JLabel compteur = new JLabel();
		modele.addListDataListener(new CompteurListener(modele, compteur));
		compteur.setText("Éléments : " + modele.getSize());
		panneauCombo.add(compteur, BorderLayout.CENTER);

		JPanel vues = new JPanel(new GridLayout(1, 2, 12, 0));
		vues.setBorder(new EmptyBorder(12, 12, 0, 12));
		vues.add(panneauListe);
		vues.add(panneauCombo);
		add(vues, BorderLayout.CENTER);
	}

	public void initSaisie() {
		champ = new JTextField(15);
		JButton ajouter = new JButton("Ajouter");
		ajouter.addActionListener(e -> ajouter());
		JButton supprimer = new JButton("Supprimer la sélection");
		supprimer.addActionListener(e -> supprimer());

		JPanel saisie = new JPanel(new FlowLayout());
		saisie.add(champ);
		saisie.add(ajouter);
		saisie.add(supprimer);
		add(saisie, BorderLayout.SOUTH);
	}

	public void ajouter() {
		String texte = champ.getText().trim();
		if (!texte.isEmpty()) {
			modele.addElement(texte); // on modifie le MODÈLE, jamais les vues
			champ.setText("");
		}
	}

	public void supprimer() {
		String selection = liste.getSelectedValue();
		if (selection != null) {
			modele.removeElement(selection);
		}
	}
}
