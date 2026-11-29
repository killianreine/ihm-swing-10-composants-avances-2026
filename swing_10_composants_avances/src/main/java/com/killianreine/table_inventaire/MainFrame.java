package com.killianreine.table_inventaire;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.DefaultCellEditor;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.TableRowSorter;

public class MainFrame extends JFrame {
	private static final String[] CATEGORIES = { "Clavier", "Souris", "Écran", "Audio" };

	private ModeleProduits modele;
	private JTable table;
	private TableRowSorter<ModeleProduits> trieur;

	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Inventaire");
		setSize(700, 400);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		initTable();
		initRecherche();
		initBoutons();
	}

	public void initTable() {
		modele = new ModeleProduits();
		modele.ajouter(new Produit("Clavier mécanique", "Clavier", 89.90, 12, true));
		modele.ajouter(new Produit("Souris sans fil", "Souris", 24.50, 0, false));
		modele.ajouter(new Produit("Écran 27 pouces", "Écran", 249.00, 5, true));
		modele.ajouter(new Produit("Casque audio", "Audio", 59.99, 8, true));
		modele.ajouter(new Produit("Tapis de souris", "Souris", 9.90, 40, true));

		table = new JTable(modele);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

		// Affichage : le prix passe par notre renderer
		table.getColumnModel().getColumn(2).setCellRenderer(new PrixRenderer());

		// Édition : la catégorie se choisit dans une liste déroulante
		JComboBox<String> choixCategorie = new JComboBox<>(CATEGORIES);
		table.getColumnModel().getColumn(1).setCellEditor(new DefaultCellEditor(choixCategorie));

		// Tri au clic sur les en-têtes + filtre
		trieur = new TableRowSorter<>(modele);
		table.setRowSorter(trieur);

		add(new JScrollPane(table), BorderLayout.CENTER);
	}

	public void initRecherche() {
		JTextField recherche = new JTextField(20);
		recherche.getDocument().addDocumentListener(new FiltreListener(recherche, trieur));

		JPanel haut = new JPanel(new FlowLayout(FlowLayout.LEFT));
		haut.add(new JLabel("Rechercher un produit :"));
		haut.add(recherche);
		add(haut, BorderLayout.NORTH);
	}

	public void initBoutons() {
		JButton ajouter = new JButton("Ajouter");
		ajouter.addActionListener(e -> ajouter());
		JButton supprimer = new JButton("Supprimer");
		supprimer.addActionListener(e -> supprimer());

		JPanel bas = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		bas.add(ajouter);
		bas.add(supprimer);
		add(bas, BorderLayout.SOUTH);
	}

	public void ajouter() {
		modele.ajouter(new Produit("Nouveau produit", CATEGORIES[0], 0.0, 0, false));

		// La nouvelle ligne est la dernière du MODÈLE : on cherche sa position dans la VUE
		int ligneVue = table.convertRowIndexToView(modele.getRowCount() - 1);
		if (ligneVue != -1) { // -1 si le filtre la masque
			table.setRowSelectionInterval(ligneVue, ligneVue);
			table.scrollRectToVisible(table.getCellRect(ligneVue, 0, true));
			table.editCellAt(ligneVue, 0);
		}
	}

	public void supprimer() {
		int ligneVue = table.getSelectedRow();
		if (ligneVue == -1) {
			JOptionPane.showMessageDialog(this, "Sélectionnez d'abord un produit.", "Aucun produit", JOptionPane.INFORMATION_MESSAGE);
			return;
		}

		// Avec un tri ou un filtre, la ligne affichée n'est pas forcément la même dans le modèle
		int ligneModele = table.convertRowIndexToModel(ligneVue);
		Produit produit = modele.getProduit(ligneModele);

		int reponse = JOptionPane.showConfirmDialog(this,
				"Supprimer « " + produit.getNom() + " » ?",
				"Confirmation",
				JOptionPane.YES_NO_OPTION,
				JOptionPane.WARNING_MESSAGE);
		if (reponse == JOptionPane.YES_OPTION) {
			modele.supprimer(ligneModele);
		}
	}
}
