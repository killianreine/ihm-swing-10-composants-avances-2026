package com.killianreine.bonus_table_style;

import java.awt.Component;

import javax.swing.JCheckBox;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.TableCellRenderer;

/**
 * Les booléens sont affichés par une case à cocher : on reprend ici
 * les mêmes couleurs de fond que les autres colonnes.
 */
public class CaseRenderer extends JCheckBox implements TableCellRenderer {
	public CaseRenderer() {
		setHorizontalAlignment(SwingConstants.CENTER);
		setOpaque(true);
	}

	@Override
	public Component getTableCellRendererComponent(JTable table, Object valeur, boolean selectionne,
			boolean focus, int ligne, int colonne) {
		setSelected(Boolean.TRUE.equals(valeur));
		if (selectionne) {
			setBackground(ZebreRenderer.FOND_SELECTION);
		} else {
			setBackground(ligne % 2 == 0 ? ZebreRenderer.FOND_PAIR : ZebreRenderer.FOND_IMPAIR);
		}
		return this;
	}
}
