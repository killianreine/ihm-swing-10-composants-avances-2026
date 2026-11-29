package com.killianreine.bonus_liste_cartes;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.ListCellRenderer;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;

/**
 * Un renderer qui renvoie un PANNEAU complet : avatar à gauche,
 * nom et rôle sur deux lignes à droite. Le même panneau sert à toutes les lignes.
 */
public class CarteRenderer extends JPanel implements ListCellRenderer<Personne> {
	private static final Color FOND = Color.WHITE;
	private static final Color FOND_SELECTION = new Color(232, 238, 255);

	private final Avatar avatar = new Avatar();
	private final JLabel nom = new JLabel();
	private final JLabel role = new JLabel();

	public CarteRenderer() {
		setLayout(new BorderLayout(12, 0));
		setBorder(new CompoundBorder(new MatteBorder(0, 0, 1, 0, new Color(235, 237, 241)),
				new EmptyBorder(8, 12, 8, 12)));

		nom.setFont(new Font("SansSerif", Font.BOLD, 14));
		nom.setForeground(new Color(30, 33, 41));
		role.setFont(new Font("SansSerif", Font.PLAIN, 12));
		role.setForeground(new Color(110, 116, 130));

		JPanel textes = new JPanel(new GridLayout(2, 1));
		textes.setOpaque(false);
		textes.add(nom);
		textes.add(role);

		add(avatar, BorderLayout.WEST);
		add(textes, BorderLayout.CENTER);
	}

	@Override
	public Component getListCellRendererComponent(JList<? extends Personne> liste, Personne personne,
			int index, boolean selectionne, boolean focus) {
		avatar.afficher(personne, index);
		nom.setText(personne.getNom());
		role.setText(personne.getRole() + (personne.isEnLigne() ? " · en ligne" : " · absent"));
		setBackground(selectionne ? FOND_SELECTION : FOND);
		return this;
	}
}
