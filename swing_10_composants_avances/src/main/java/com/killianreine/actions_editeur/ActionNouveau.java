package com.killianreine.actions_editeur;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.JOptionPane;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;

public class ActionNouveau extends AbstractAction {
	private final JTextArea zone;

	public ActionNouveau(JTextArea zone) {
		super("Nouveau");
		this.zone = zone;
		putValue(SHORT_DESCRIPTION, "Effacer le texte et recommencer");
		putValue(MNEMONIC_KEY, KeyEvent.VK_N);
		putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_N, ActionEvent.CTRL_MASK));
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		if (zone.getText().isEmpty()) {
			return;
		}
		int reponse = JOptionPane.showConfirmDialog(zone, "Effacer tout le texte ?", "Nouveau",
				JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
		if (reponse == JOptionPane.YES_OPTION) {
			zone.setText("");
		}
	}
}
