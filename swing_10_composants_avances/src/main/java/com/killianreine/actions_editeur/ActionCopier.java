package com.killianreine.actions_editeur;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;

/**
 * Une action décrit TOUT ce qu'il faut savoir sur une commande : son libellé,
 * son info-bulle, ses raccourcis... et ce qu'elle fait. Chaque composant qui
 * l'utilise (menu, bouton, menu contextuel) lit ces informations.
 */
public class ActionCopier extends AbstractAction {
	private final JTextArea zone;

	public ActionCopier(JTextArea zone) {
		super("Copier");
		this.zone = zone;
		putValue(SHORT_DESCRIPTION, "Copier la sélection");
		putValue(MNEMONIC_KEY, KeyEvent.VK_C);
		putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_C, ActionEvent.CTRL_MASK));
		setEnabled(false); // rien n'est sélectionné au démarrage
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		zone.copy();
	}
}
