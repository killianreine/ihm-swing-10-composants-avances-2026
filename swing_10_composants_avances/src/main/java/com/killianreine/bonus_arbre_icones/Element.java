package com.killianreine.bonus_arbre_icones;

/**
 * L'objet rangé dans chaque nœud de l'arbre : un dossier ou un fichier.
 */
public class Element {
	private String nom;
	private final boolean dossier;

	public Element(String nom, boolean dossier) {
		this.nom = nom;
		this.dossier = dossier;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public boolean isDossier() {
		return dossier;
	}

	@Override
	public String toString() {
		return nom; // c'est ce texte que le JTree affiche
	}
}
