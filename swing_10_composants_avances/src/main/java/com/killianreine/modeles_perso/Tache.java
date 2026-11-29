package com.killianreine.modeles_perso;

/**
 * Une tâche à faire. Classe de données : elle ne connaît rien de Swing.
 */
public class Tache {
	private final String titre;
	private boolean terminee;

	public Tache(String titre) {
		this.titre = titre;
		this.terminee = false;
	}

	public String getTitre() {
		return titre;
	}

	public boolean isTerminee() {
		return terminee;
	}

	public void basculer() {
		terminee = !terminee;
	}
}
