package com.killianreine.bonus_liste_cartes;

public class Personne {
	private final String nom;
	private final String role;
	private final boolean enLigne;

	public Personne(String nom, String role, boolean enLigne) {
		this.nom = nom;
		this.role = role;
		this.enLigne = enLigne;
	}

	public String getNom() {
		return nom;
	}

	public String getRole() {
		return role;
	}

	public boolean isEnLigne() {
		return enLigne;
	}

	/** « Ada Lovelace » donne « AL ». */
	public String getInitiales() {
		StringBuilder initiales = new StringBuilder();
		for (String mot : nom.split(" ")) {
			if (!mot.isEmpty() && initiales.length() < 2) {
				initiales.append(Character.toUpperCase(mot.charAt(0)));
			}
		}
		return initiales.toString();
	}
}
