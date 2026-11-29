package com.killianreine.bonus_table_style;

/**
 * Un produit de l'inventaire. Classe de données, sans aucun lien avec Swing.
 */
public class Produit {
	private String nom;
	private String categorie;
	private double prix;
	private int stock;
	private boolean enVente;

	public Produit(String nom, String categorie, double prix, int stock, boolean enVente) {
		this.nom = nom;
		this.categorie = categorie;
		this.prix = prix;
		this.stock = stock;
		this.enVente = enVente;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getCategorie() {
		return categorie;
	}

	public void setCategorie(String categorie) {
		this.categorie = categorie;
	}

	public double getPrix() {
		return prix;
	}

	public void setPrix(double prix) {
		this.prix = prix;
	}

	public int getStock() {
		return stock;
	}

	public void setStock(int stock) {
		this.stock = stock;
	}

	public boolean isEnVente() {
		return enVente;
	}

	public void setEnVente(boolean enVente) {
		this.enVente = enVente;
	}
}
