package com.killianreine.actions_editeur;

import java.awt.BorderLayout;
import java.awt.event.KeyEvent;

import javax.swing.Action;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JPopupMenu;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JToolBar;

public class MainFrame extends JFrame {
	private JTextArea zone;

	// Chaque action n'est créée qu'UNE fois...
	private Action nouveau;
	private Action couper;
	private Action copier;
	private Action coller;

	public MainFrame() {
		init();
		setVisible(true);
	}

	public void init() {
		setTitle("Éditeur");
		setSize(650, 420);
		setLocationRelativeTo(null);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout());

		zone = new JTextArea("Sélectionnez du texte puis faites un clic droit.");
		zone.setLineWrap(true);
		add(new JScrollPane(zone), BorderLayout.CENTER);

		initActions();
		initMenu();
		initBarreOutils();
		initMenuContextuel();
	}

	public void initActions() {
		nouveau = new ActionNouveau(zone);
		couper = new ActionCouper(zone);
		copier = new ActionCopier(zone);
		coller = new ActionColler(zone);
		zone.addCaretListener(new SelectionListener(copier, couper));
	}

	// ... puis utilisée à TROIS endroits

	public void initMenu() {
		JMenuBar menu = new JMenuBar();

		JMenu fichier = new JMenu("Fichier");
		fichier.setMnemonic(KeyEvent.VK_F);
		fichier.add(nouveau);

		JMenu edition = new JMenu("Édition");
		edition.setMnemonic(KeyEvent.VK_E);
		edition.add(couper);
		edition.add(copier);
		edition.add(coller);

		menu.add(fichier);
		menu.add(edition);
		setJMenuBar(menu);
	}

	public void initBarreOutils() {
		JToolBar barre = new JToolBar("Outils");
		barre.add(nouveau);
		barre.addSeparator();
		barre.add(couper);
		barre.add(copier);
		barre.add(coller);
		add(barre, BorderLayout.NORTH);
	}

	public void initMenuContextuel() {
		JPopupMenu contextuel = new JPopupMenu();
		contextuel.add(couper);
		contextuel.add(copier);
		contextuel.add(coller);
		contextuel.addSeparator();
		contextuel.add(nouveau);
		zone.setComponentPopupMenu(contextuel); // clic droit sur la zone de texte
	}
}
