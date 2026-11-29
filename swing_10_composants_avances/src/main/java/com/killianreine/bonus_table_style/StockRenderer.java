package com.killianreine.bonus_table_style;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JComponent;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;

/**
 * Une cellule entièrement dessinée : une pastille colorée selon le stock.
 * Le renderer est un JComponent qui implémente TableCellRenderer.
 */
public class StockRenderer extends JComponent implements TableCellRenderer {
	private static final Color ROUGE = new Color(220, 38, 38);
	private static final Color ORANGE = new Color(217, 119, 6);
	private static final Color VERT = new Color(22, 163, 74);

	private int stock;
	private boolean selectionne;
	private int ligne;

	@Override
	public Component getTableCellRendererComponent(JTable table, Object valeur, boolean selectionne,
			boolean focus, int ligne, int colonne) {
		// On mémorise seulement ce qu'il faut pour dessiner : paintComponent fera le reste
		this.stock = (Integer) valeur;
		this.selectionne = selectionne;
		this.ligne = ligne;
		return this;
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

		// Fond, identique aux autres colonnes
		if (selectionne) {
			g2.setColor(ZebreRenderer.FOND_SELECTION);
		} else {
			g2.setColor(ligne % 2 == 0 ? ZebreRenderer.FOND_PAIR : ZebreRenderer.FOND_IMPAIR);
		}
		g2.fillRect(0, 0, getWidth(), getHeight());

		// Pastille : rouge si épuisé, orange si stock faible, vert sinon
		Color couleur = stock == 0 ? ROUGE : stock < 10 ? ORANGE : VERT;
		String texte = stock == 0 ? "Épuisé" : stock + " en stock";

		g2.setFont(new Font("SansSerif", Font.BOLD, 11));
		FontMetrics fm = g2.getFontMetrics();
		int largeur = fm.stringWidth(texte) + 16;
		int hauteur = 18;
		int x = 10;
		int y = (getHeight() - hauteur) / 2;

		g2.setColor(couleur);
		g2.fillRoundRect(x, y, largeur, hauteur, hauteur, hauteur);
		g2.setColor(Color.WHITE);
		g2.drawString(texte, x + 8, y + (hauteur - fm.getHeight()) / 2 + fm.getAscent());

		g2.dispose();
	}
}
