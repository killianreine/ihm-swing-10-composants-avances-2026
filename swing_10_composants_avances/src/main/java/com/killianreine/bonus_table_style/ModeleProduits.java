package com.killianreine.bonus_table_style;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

/**
 * Le modèle de la table : il fait le lien entre une liste de Produit
 * et la grille (lignes x colonnes) que la JTable affiche.
 */
public class ModeleProduits extends AbstractTableModel {
	private static final String[] COLONNES = { "Nom", "Catégorie", "Prix", "Stock", "En vente" };

	private final List<Produit> produits = new ArrayList<>();

	// --- Les trois méthodes obligatoires ---

	@Override
	public int getRowCount() {
		return produits.size();
	}

	@Override
	public int getColumnCount() {
		return COLONNES.length;
	}

	@Override
	public Object getValueAt(int ligne, int colonne) {
		Produit produit = produits.get(ligne);
		switch (colonne) {
			case 0: return produit.getNom();
			case 1: return produit.getCategorie();
			case 2: return produit.getPrix();
			case 3: return produit.getStock();
			case 4: return produit.isEnVente();
			default: return null;
		}
	}

	// --- Les méthodes facultatives, redéfinies pour aller plus loin ---

	@Override
	public String getColumnName(int colonne) {
		return COLONNES[colonne];
	}

	@Override
	public Class<?> getColumnClass(int colonne) {
		switch (colonne) {
			case 2: return Double.class;
			case 3: return Integer.class;
			case 4: return Boolean.class;  // affiché sous forme de case à cocher
			default: return String.class;
		}
	}

	@Override
	public boolean isCellEditable(int ligne, int colonne) {
		return true;
	}

	@Override
	public void setValueAt(Object valeur, int ligne, int colonne) {
		Produit produit = produits.get(ligne);
		switch (colonne) {
			case 0: produit.setNom((String) valeur); break;
			case 1: produit.setCategorie((String) valeur); break;
			case 2: produit.setPrix((Double) valeur); break;
			case 3: produit.setStock((Integer) valeur); break;
			case 4: produit.setEnVente((Boolean) valeur); break;
			default: return;
		}
		fireTableCellUpdated(ligne, colonne);
	}

	// --- Nos méthodes pour ajouter, retirer et lire des produits ---

	public void ajouter(Produit produit) {
		produits.add(produit);
		int ligne = produits.size() - 1;
		fireTableRowsInserted(ligne, ligne);
	}

	public void supprimer(int ligne) {
		produits.remove(ligne);
		fireTableRowsDeleted(ligne, ligne);
	}

	public Produit getProduit(int ligne) {
		return produits.get(ligne);
	}
}
