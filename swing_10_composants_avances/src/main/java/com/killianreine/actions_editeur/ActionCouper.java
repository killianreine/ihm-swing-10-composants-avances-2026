package com.killianreine.actions_editeur;

import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;

import javax.swing.AbstractAction;
import javax.swing.JTextArea;
import javax.swing.KeyStroke;

public class ActionCouper extends AbstractAction {
	private final JTextArea zone;

	public ActionCouper(JTextArea zone) {
		super("Couper");
		this.zone = zone;
		putValue(SHORT_DESCRIPTION, "Couper la sélection");
		putValue(MNEMONIC_KEY, KeyEvent.VK_P);
		putValue(ACCELERATOR_KEY, KeyStroke.getKeyStroke(KeyEvent.VK_X, ActionEvent.CTRL_MASK));
		setEnabled(false);
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		zone.cut();
	}
}
