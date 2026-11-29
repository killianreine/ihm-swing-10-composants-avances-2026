package com.killianreine.bonus_arbre_icones;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.Icon;

/**
 * Une icône de fichier : une feuille colorée selon l'extension, avec ses initiales.
 */
public class IconeFichier implements Icon {
	private final Color couleur;
	private final String extension;

	public IconeFichier(String nomFichier) {
		int point = nomFichier.lastIndexOf('.');
		this.extension = point == -1 ? "" : nomFichier.substring(point + 1).toLowerCase();
		this.couleur = couleurPour(extension);
	}

	private static Color couleurPour(String extension) {
		switch (extension) {
			case "java": return new Color(234, 88, 12);
			case "pdf": return new Color(220, 38, 38);
			case "png":
			case "jpg": return new Color(124, 58, 237);
			default: return new Color(100, 116, 139);
		}
	}

	@Override
	public void paintIcon(Component c, Graphics g, int x, int y) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setColor(couleur);
		g2.fillRoundRect(x + 2, y + 1, 13, 15, 3, 3);

		String initiales = extension.isEmpty() ? "?" : extension.substring(0, Math.min(2, extension.length())).toUpperCase();
		g2.setColor(Color.WHITE);
		g2.setFont(new Font("SansSerif", Font.BOLD, 7));
		int largeur = g2.getFontMetrics().stringWidth(initiales);
		g2.drawString(initiales, x + 2 + (13 - largeur) / 2, y + 12);
		g2.dispose();
	}

	@Override
	public int getIconWidth() {
		return 18;
	}

	@Override
	public int getIconHeight() {
		return 17;
	}
}
