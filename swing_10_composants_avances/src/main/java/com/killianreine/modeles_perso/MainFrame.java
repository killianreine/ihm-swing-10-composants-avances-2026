package com.killianreine.modeles_perso;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListDataEvent;
import javax.swing.event.ListDataListener;

public class MainFrame extends JFrame {
	private ModeleTaches modele;
	private JList<Tache> liste;
	private JTextField champ;
	private JLabel bilan;

	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Mes tâches");
		setSize(500, 380);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		initListe();
		initSaisie();
		initBoutons();
	}

	public void initListe() {
		modele = new ModeleTaches();
		modele.ajouter(new Tache("Relire le cours sur les modèles"));
		modele.ajouter(new Tache("Écrire un ListModel"));
		modele.ajouter(new Tache("Tester le renderer"));
		modele.basculer(0);

		liste = new JList<>(modele);
		liste.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		liste.setCellRenderer(new TacheRenderer());

		// Double-clic : terminer / reprendre la tâche
		liste.addMouseListener(new MouseAdapter() {
			@Override
			public void mouseClicked(MouseEvent e) {
				if (e.getClickCount() == 2) {
					basculer();
				}
			}
		});
		add(new JScrollPane(liste), BorderLayout.CENTER);
	}

	public void initSaisie() {
		champ = new JTextField(20);
		champ.addActionListener(e -> ajouter()); // Entrée dans le champ
		JButton ajouter = new JButton("Ajouter");
		ajouter.addActionListener(e -> ajouter());

		JPanel saisie = new JPanel(new FlowLayout());
		saisie.add(champ);
		saisie.add(ajouter);
		add(saisie, BorderLayout.NORTH);
	}

	public void initBoutons() {
		bilan = new JLabel();
		mettreAJourBilan();
		// Le bilan écoute le modèle, comme n'importe quelle vue
		modele.addListDataListener(new ListDataListener() {
			@Override
			public void intervalAdded(ListDataEvent e) {
				mettreAJourBilan();
			}

			@Override
			public void intervalRemoved(ListDataEvent e) {
				mettreAJourBilan();
			}

			@Override
			public void contentsChanged(ListDataEvent e) {
				mettreAJourBilan();
			}
		});

		JButton basculer = new JButton("Terminer / reprendre");
		basculer.addActionListener(e -> basculer());
		JButton supprimer = new JButton("Supprimer");
		supprimer.addActionListener(e -> supprimer());

		JPanel bas = new JPanel(new FlowLayout());
		bas.add(bilan);
		bas.add(basculer);
		bas.add(supprimer);
		add(bas, BorderLayout.SOUTH);
	}

	public void ajouter() {
		String titre = champ.getText().trim();
		if (!titre.isEmpty()) {
			modele.ajouter(new Tache(titre));
			champ.setText("");
		}
	}

	public void basculer() {
		int index = liste.getSelectedIndex();
		if (index != -1) {
			modele.basculer(index);
		}
	}

	public void supprimer() {
		int index = liste.getSelectedIndex();
		if (index != -1) {
			modele.supprimer(index);
		}
	}

	private void mettreAJourBilan() {
		bilan.setText(modele.nombreTerminees() + " / " + modele.getSize() + " terminées");
	}
}
