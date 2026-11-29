package com.killianreine.actions_editeur;

import javax.swing.Action;
import javax.swing.event.CaretEvent;
import javax.swing.event.CaretListener;

/**
 * Le « caret » est le curseur de texte. À chaque déplacement, on regarde s'il
 * y a une sélection : Copier et Couper ne sont actives que dans ce cas.
 */
public class SelectionListener implements CaretListener {
	private final Action copier;
	private final Action couper;

	public SelectionListener(Action copier, Action couper) {
		this.copier = copier;
		this.couper = couper;
	}

	@Override
	public void caretUpdate(CaretEvent e) {
		boolean selection = e.getDot() != e.getMark(); // début et fin de sélection différents
		copier.setEnabled(selection);
		couper.setEnabled(selection);
	}
}
