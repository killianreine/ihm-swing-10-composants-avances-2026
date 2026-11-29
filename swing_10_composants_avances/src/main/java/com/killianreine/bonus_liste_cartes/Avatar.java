package com.killianreine.bonus_liste_cartes;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;

import javax.swing.JComponent;

/**
 * Un disque avec des initiales et une pastille de statut (en ligne / absent).
 */
public class Avatar extends JComponent {
	private static final Color[] COULEURS = {
		new Color(99, 132, 255), new Color(234, 88, 12), new Color(22, 163, 74), new Color(219, 39, 119)
	};

	private String initiales = "";
	private Color couleur = COULEURS[0];
	private boolean enLigne;

	public Avatar() {
		setPreferredSize(new Dimension(44, 44));
	}

	public void afficher(Personne personne, int index) {
		initiales = personne.getInitiales();
		couleur = COULEURS[index % COULEURS.length];
		enLigne = personne.isEnLigne();
	}

	@Override
	protected void paintComponent(Graphics g) {
		Graphics2D g2 = (Graphics2D) g.create();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

		int taille = 36;
		int x = (getWidth() - taille) / 2;
		int y = (getHeight() - taille) / 2;
		g2.setColor(couleur);
		g2.fillOval(x, y, taille, taille);

		g2.setColor(Color.WHITE);
		g2.setFont(new Font("SansSerif", Font.BOLD, 13));
		FontMetrics fm = g2.getFontMetrics();
		g2.drawString(initiales, x + (taille - fm.stringWidth(initiales)) / 2,
				y + (taille - fm.getHeight()) / 2 + fm.getAscent());

		// Pastille de statut, entourée de blanc pour se détacher du disque
		int p = 12;
		g2.setColor(Color.WHITE);
		g2.fillOval(x + taille - p + 1, y + taille - p + 1, p, p);
		g2.setColor(enLigne ? new Color(22, 163, 74) : new Color(148, 163, 184));
		g2.fillOval(x + taille - p + 3, y + taille - p + 3, p - 4, p - 4);

		g2.dispose();
	}
}
