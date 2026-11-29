package com.killianreine.bonus_table_style;

import java.awt.Color;
import java.awt.Component;

import javax.swing.JTable;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * Lignes alternées (« zèbre »), marges intérieures et couleur de sélection.
 */
public class ZebreRenderer extends DefaultTableCellRenderer {
	public static final Color FOND_PAIR = Color.WHITE;
	public static final Color FOND_IMPAIR = new Color(245, 247, 250);
	public static final Color FOND_SELECTION = new Color(219, 228, 255);
	public static final Color TEXTE = new Color(40, 44, 52);

	@Override
	public Component getTableCellRendererComponent(JTable table, Object valeur, boolean selectionne,
			boolean focus, int ligne, int colonne) {
		super.getTableCellRendererComponent(table, valeur, selectionne, false, ligne, colonne);

		if (selectionne) {
			setBackground(FOND_SELECTION);
		} else {
			setBackground(ligne % 2 == 0 ? FOND_PAIR : FOND_IMPAIR);
		}
		setForeground(TEXTE);
		setBorder(new EmptyBorder(0, 10, 0, 10));
		return this;
	}
}
