package com.killianreine.selecteurs;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;

import javax.swing.JButton;
import javax.swing.JColorChooser;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.filechooser.FileNameExtensionFilter;

public class MainFrame extends JFrame {
	private JTextArea zone;
	private JFileChooser selecteur;

	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Bloc-notes");
		setSize(600, 400);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		zone = new JTextArea();
		add(new JScrollPane(zone), BorderLayout.CENTER);

		// Un seul sélecteur, réutilisé : il se souvient du dernier dossier ouvert
		selecteur = new JFileChooser();
		selecteur.setFileFilter(new FileNameExtensionFilter("Fichiers texte (*.txt)", "txt"));

		JButton ouvrir = new JButton("Ouvrir...");
		ouvrir.addActionListener(e -> ouvrir());
		JButton enregistrer = new JButton("Enregistrer...");
		enregistrer.addActionListener(e -> enregistrer());
		JButton couleur = new JButton("Couleur du fond...");
		couleur.addActionListener(e -> choisirCouleur());

		JPanel haut = new JPanel(new FlowLayout(FlowLayout.LEFT));
		haut.add(ouvrir);
		haut.add(enregistrer);
		haut.add(couleur);
		add(haut, BorderLayout.NORTH);
	}

	public void ouvrir() {
		int reponse = selecteur.showOpenDialog(this); // boîte MODALE
		if (reponse != JFileChooser.APPROVE_OPTION) {
			return; // annulé ou fermé
		}
		File fichier = selecteur.getSelectedFile();
		try {
			byte[] contenu = Files.readAllBytes(fichier.toPath());
			zone.setText(new String(contenu, StandardCharsets.UTF_8));
			setTitle("Bloc-notes - " + fichier.getName());
		} catch (IOException ex) {
			JOptionPane.showMessageDialog(this, "Lecture impossible : " + ex.getMessage(), "Erreur",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	public void enregistrer() {
		int reponse = selecteur.showSaveDialog(this);
		if (reponse != JFileChooser.APPROVE_OPTION) {
			return;
		}
		File fichier = selecteur.getSelectedFile();
		if (!fichier.getName().toLowerCase().endsWith(".txt")) {
			fichier = new File(fichier.getParentFile(), fichier.getName() + ".txt");
		}
		if (fichier.exists()) {
			int ecraser = JOptionPane.showConfirmDialog(this, fichier.getName() + " existe déjà. Le remplacer ?",
					"Confirmation", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
			if (ecraser != JOptionPane.YES_OPTION) {
				return;
			}
		}
		try {
			Files.write(fichier.toPath(), zone.getText().getBytes(StandardCharsets.UTF_8));
			setTitle("Bloc-notes - " + fichier.getName());
		} catch (IOException ex) {
			JOptionPane.showMessageDialog(this, "Écriture impossible : " + ex.getMessage(), "Erreur",
					JOptionPane.ERROR_MESSAGE);
		}
	}

	public void choisirCouleur() {
		// Renvoie la couleur choisie, ou null si l'utilisateur annule
		Color couleur = JColorChooser.showDialog(this, "Couleur du fond", zone.getBackground());
		if (couleur != null) {
			zone.setBackground(couleur);
		}
	}
}
