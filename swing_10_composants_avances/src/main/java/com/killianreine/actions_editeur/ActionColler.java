package com.killianreine.actions_editeur;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;

public class ActionColler extends AbstractAction {
	private final JTextArea zone;

	public ActionColler(JTextArea zone) {
		super("Coller");
		this.zone = zone;
		putValue(SHORT_DESCRIPTION, "Coller le contenu du presse-papiers");
		putValue(MNEMONIC_KEY, KeyEvent.VK_O);
		putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_V, ActionEvent.CTRL_MASK));
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		zone.paste();
	}
}
