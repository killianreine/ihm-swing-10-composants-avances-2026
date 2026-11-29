package com.killianreine.table_inventaire;

import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * Affiche un prix avec deux décimales et le symbole euro, aligné à droite.
 * La valeur stockée dans le modèle reste un Double : seul l'affichage change.
 */
public class PrixRenderer extends DefaultTableCellRenderer {
	public PrixRenderer() {
		setHorizontalAlignment(SwingConstants.RIGHT);
	}

	@Override
	protected void setValue(Object valeur) {
		if (valeur instanceof Double) {
			setText(String.format("%.2f €", (Double) valeur));
		} else {
			super.setValue(valeur);
		}
	}
}
