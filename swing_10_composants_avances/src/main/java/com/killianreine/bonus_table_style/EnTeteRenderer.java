package com.killianreine.bonus_table_style;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;

import javax.swing.JTable;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableCellRenderer;

/**
 * Les cellules d'en-tête ont, elles aussi, un renderer.
 */
public class EnTeteRenderer extends DefaultTableCellRenderer {
	@Override
	public Component getTableCellRendererComponent(JTable table, Object valeur, boolean selectionne,
			boolean focus, int ligne, int colonne) {
		super.getTableCellRendererComponent(table, valeur, false, false, ligne, colonne);
		setBackground(new Color(30, 33, 41));
		setForeground(new Color(220, 223, 230));
		setFont(new Font("SansSerif", Font.BOLD, 12));
		// Le titre suit l'alignement des valeurs : à droite pour le prix, centré pour les cases
		Class<?> type = table.getColumnClass(colonne);
		setHorizontalAlignment(type == Double.class ? RIGHT : type == Boolean.class ? CENTER : LEFT);
		// Un trait d'accent sous l'en-tête + marges intérieures
		setBorder(new CompoundBorder(new MatteBorder(0, 0, 3, 0, new Color(99, 132, 255)),
				new EmptyBorder(8, 10, 8, 10)));
		return this;
	}
}
