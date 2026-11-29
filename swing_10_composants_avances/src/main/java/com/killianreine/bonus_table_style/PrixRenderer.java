package com.killianreine.bonus_table_style;

import javax.swing.SwingConstants;

/**
 * Le prix, aligné à droite, avec le style zèbre du reste de la table.
 */
public class PrixRenderer extends ZebreRenderer {
	public PrixRenderer() {
		setHorizontalAlignment(SwingConstants.RIGHT);
	}

	@Override
	protected void setValue(Object valeur) {
		setText(valeur instanceof Double ? String.format("%.2f €", (Double) valeur) : String.valueOf(valeur));
	}
}
