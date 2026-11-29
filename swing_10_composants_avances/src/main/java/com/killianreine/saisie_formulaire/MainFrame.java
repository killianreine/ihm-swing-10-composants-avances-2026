package com.killianreine.saisie_formulaire;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

import javax.swing.JButton;
import javax.swing.JFormattedTextField;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSlider;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;
import javax.swing.SpinnerListModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.border.EmptyBorder;
import javax.swing.text.MaskFormatter;

public class MainFrame extends JFrame {
	private JSpinner places;
	private JSpinner date;
	private JSpinner seance;
	private JSlider note;
	private JLabel valeurNote;
	private JFormattedTextField telephone;
	private JFormattedTextField budget;

	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Réserver une séance");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		initSpinners();
		initSlider();
		initChampsFormates();
		initFormulaire();

		pack(); // la taille s'adapte au formulaire
		setLocationRelativeTo(null);
	}

	public void initSpinners() {
		// Nombre de places : valeur initiale 2, entre 1 et 10, par pas de 1
		places = new JSpinner(new SpinnerNumberModel(2, 1, 10, 1));

		// Date et heure : à partir de maintenant, au pas d'une heure
		date = new JSpinner(new SpinnerDateModel(new Date(), null, null, Calendar.HOUR_OF_DAY));
		date.setEditor(new JSpinner.DateEditor(date, "dd/MM/yyyy HH:mm"));

		// Une liste de valeurs fixes
		seance = new JSpinner(new SpinnerListModel(new String[] { "Matin", "Après-midi", "Soir" }));
	}

	public void initSlider() {
		note = new JSlider(0, 10, 5); // minimum, maximum, valeur initiale
		note.setMajorTickSpacing(5);
		note.setMinorTickSpacing(1);
		note.setPaintTicks(true);
		note.setPaintLabels(true);
		note.setSnapToTicks(true);

		valeurNote = new JLabel("Intérêt : 5 / 10");
		note.addChangeListener(e -> valeurNote.setText("Intérêt : " + note.getValue() + " / 10"));
	}

	public void initChampsFormates() {
		try {
			// # = un chiffre : la saisie est contrainte par le masque
			MaskFormatter masque = new MaskFormatter("## ## ## ## ##");
			masque.setPlaceholderCharacter('_');
			telephone = new JFormattedTextField(masque);
		} catch (ParseException e) {
			telephone = new JFormattedTextField(); // masque invalide : champ libre
		}

		// Un nombre au format français (1 234,5)
		budget = new JFormattedTextField(NumberFormat.getNumberInstance(Locale.FRANCE));
		budget.setValue(50);
		budget.setColumns(8);
	}

	public void initFormulaire() {
		JPanel formulaire = new JPanel(new GridLayout(6, 2, 8, 12));
		formulaire.setBorder(new EmptyBorder(16, 16, 16, 16));
		formulaire.add(new JLabel("Nombre de places :"));
		formulaire.add(places);
		formulaire.add(new JLabel("Date :"));
		formulaire.add(date);
		formulaire.add(new JLabel("Séance :"));
		formulaire.add(seance);
		formulaire.add(valeurNote);
		formulaire.add(note);
		formulaire.add(new JLabel("Téléphone :"));
		formulaire.add(telephone);
		formulaire.add(new JLabel("Budget (€) :"));
		formulaire.add(budget);
		add(formulaire, BorderLayout.CENTER);

		JButton valider = new JButton("Récapitulatif");
		valider.addActionListener(e -> recapitulatif());
		JPanel bas = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		bas.add(valider);
		add(bas, BorderLayout.SOUTH);
	}

	public void recapitulatif() {
		// getValue() renvoie un Object : on le convertit selon le modèle utilisé
		int nombre = (Integer) places.getValue();
		Date quand = (Date) date.getValue();
		String moment = (String) seance.getValue();
		Number montant = (Number) budget.getValue();

		String texte = nombre + " place(s), le " + new SimpleDateFormat("dd/MM/yyyy à HH:mm").format(quand)
				+ " (" + moment + ")\nIntérêt : " + note.getValue() + " / 10"
				+ "\nTéléphone : " + telephone.getText()
				+ "\nBudget : " + montant + " €";
		JOptionPane.showMessageDialog(this, texte, "Récapitulatif", JOptionPane.INFORMATION_MESSAGE);
	}
}
