package com.killianreine.table_inventaire;

import java.util.regex.Pattern;

import javax.swing.JTextField;
import javax.swing.RowFilter;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.TableRowSorter;

/**
 * À chaque frappe dans le champ de recherche, filtre les lignes de la table
 * dont le NOM (colonne 0) contient le texte saisi, sans tenir compte de la casse.
 */
public class FiltreListener implements DocumentListener {
	private final JTextField champ;
	private final TableRowSorter<ModeleProduits> trieur;

	public FiltreListener(JTextField champ, TableRowSorter<ModeleProduits> trieur) {
		this.champ = champ;
		this.trieur = trieur;
	}

	private void filtrer() {
		String texte = champ.getText().trim();
		if (texte.isEmpty()) {
			trieur.setRowFilter(null); // plus de filtre : toutes les lignes
		} else {
			// (?i) : insensible à la casse ; Pattern.quote : le texte est cherché tel quel
			trieur.setRowFilter(RowFilter.regexFilter("(?i)" + Pattern.quote(texte), 0));
		}
	}

	@Override
	public void insertUpdate(DocumentEvent e) {
		filtrer();
	}

	@Override
	public void removeUpdate(DocumentEvent e) {
		filtrer();
	}

	@Override
	public void changedUpdate(DocumentEvent e) {
		filtrer();
	}
}
