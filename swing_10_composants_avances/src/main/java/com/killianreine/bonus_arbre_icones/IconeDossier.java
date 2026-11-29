package com.killianreine.bonus_arbre_icones;

import java.awt.Color;
import java.awt.Component;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.Icon;

/**
 * Une icône de dossier dessinée avec Graphics2D (onglet + corps).
 */
public class IconeDossier implements Icon {
	private static final Color COULEUR = new Color(234, 179, 8);
	private static final Color ONGLET = new Color(202, 138, 4);

	@Override
	public void paintIcon(Component c, Graphics g, int x, int y) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setColor(ONGLET);
		g2.fillRoundRect(x + 1, y + 2, 7, 4, 2, 2);
		g2.setColor(COULEUR);
		g2.fillRoundRect(x + 1, y + 4, 16, 11, 3, 3);
		g2.dispose();
	}

	@Override
	public int getIconWidth() {
		return 18;
	}

	@Override
	public int getIconHeight() {
		return 16;
	}
}
