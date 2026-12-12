package theknife;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;

public class SchermataMieiRistoranti extends PannelloStile {
	private static final long serialVersionUID = 1L;

	private JTable tabella;
	private DefaultTableModel modelloTabella;

	private List<Ristorante> ristoranti = new ArrayList<>();

	public SchermataMieiRistoranti(FinestraPrincipale finestra) {
		setLayout(null);

		JLabel titolo = new JLabel("I MIEI RISTORANTI");
		titolo.setHorizontalAlignment(SwingConstants.CENTER);
		titolo.setBounds(367, 26, 449, 78);
		stileTitolo(titolo, ARANCIONE);
		add(titolo);

		String[] colonne = {"nome", "città", "indirizzo", "fascia", "media stelle", "recensioni"};
		modelloTabella = new DefaultTableModel(colonne, 0) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int riga, int colonna) {
				return false;
			}
		};
		tabella = new JTable(modelloTabella);
		tabella.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tabella.setRowHeight(28);

		JScrollPane scroll = new JScrollPane(tabella);
		stileTabella(tabella, scroll);
		scroll.setBounds(76, 140, 1027, 440);
		add(scroll);

		caricaRistoranti(finestra);

		JButton btnIndietro = new JButton("INDIETRO");
		btnIndietro.setBounds(76, 661, 185, 43);
		stilePulsante(btnIndietro, VERDE);
		btnIndietro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.mostra(new MenuRistoratore(finestra));
			}
		});
		add(btnIndietro);

		JButton btnRiepilogo = new JButton("MOSTRA DETTAGLI");
		btnRiepilogo.setBounds(357, 661, 185, 43);
		stilePulsante(btnRiepilogo, VERDE);
		btnRiepilogo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostraDettagli(finestra);
			}
		});
		add(btnRiepilogo);

		JButton btnElimina = new JButton("ELIMINA");
		btnElimina.setBounds(918, 661, 185, 43);
		stilePulsante(btnElimina, ARANCIONE);
		btnElimina.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				elimina(finestra);
			}
		});
		add(btnElimina);

		JButton btnRecensioni = new JButton("RECENSIONI");
		btnRecensioni.setBounds(637, 661, 185, 43);
		stilePulsante(btnRecensioni, VERDE);
		btnRecensioni.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Ristorante r = ristoranteSelezionato(finestra);
				if (r == null) {
					return;
				}
				finestra.mostra(new SchermataRecensioni(finestra, r, SchermataMieiRistoranti.this));
			}
		});
		add(btnRecensioni);
	}

	private void caricaRistoranti(FinestraPrincipale finestra) {
		modelloTabella.setRowCount(0);
		ristoranti.clear();
		try {
			String proprietario = finestra.getUtente().getUsername();
			ristoranti = finestra.getServer().visualizzaRiepilogo(proprietario);
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
			return;
		}

		for (Ristorante r : ristoranti) {
			String media = (r.getNumeroRecensioni() == 0)
					? "nessuna recensione"
					: String.format("%.1f", r.getMediaStelle());
			modelloTabella.addRow(new Object[] {
					r.getNome(), r.getCitta(), r.getIndirizzo(),
					"€".repeat(r.getFascia()), media, r.getNumeroRecensioni()
			});
		}
	}

	private Ristorante ristoranteSelezionato(FinestraPrincipale finestra) {
		int riga = tabella.getSelectedRow();
		if (riga == -1) {
			JOptionPane.showMessageDialog(finestra, "Seleziona prima un ristorante dalla tabella.");
			return null;
		}
		return ristoranti.get(riga);
	}

	private void mostraDettagli(FinestraPrincipale finestra) {
		Ristorante selezionato = ristoranteSelezionato(finestra);
		if (selezionato == null) return;
		try {
			Ristorante r = finestra.getServer().visualizzaRistorante(selezionato.getId());
			if (r == null) {
				JOptionPane.showMessageDialog(finestra, "Ristorante non trovato.");
				return;
			}
			DialogDettagliRistorante.mostra(finestra, r);
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
		}
	}

	private void elimina(FinestraPrincipale finestra) {
		Ristorante r = ristoranteSelezionato(finestra);
		if (r == null) return;

		int scelta = JOptionPane.showConfirmDialog(finestra,
				"Eliminare \"" + r.getNome() + "\"? Verranno eliminate anche le sue recensioni.",
				"Conferma eliminazione", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
		if (scelta != JOptionPane.YES_OPTION) return;

		try {
			String proprietario = finestra.getUtente().getUsername();
			if (finestra.getServer().eliminaRistorante(r.getId(), proprietario)) {
				caricaRistoranti(finestra);
			} else {
				JOptionPane.showMessageDialog(finestra, "Eliminazione non riuscita.");
			}
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
		}
	}
}
