/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.client.schermate;

import theknife.Ristorante;
import theknife.client.FinestraPrincipale;
import theknife.client.PannelloStile;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;

/**
 * Schermata con i ristoranti del ristoratore, la media delle stelle e il numero di recensioni.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class SchermataMieiRistoranti extends PannelloStile {
	/**
	 * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Tabella con i ristoranti.
	 */
	private JTable tabella;

	/**
	 * Righe mostrate nella tabella.
	 */
	private DefaultTableModel modelloTabella;

	/**
	 * Ristoranti nello stesso ordine delle righe della tabella.
	 */
	private List<Ristorante> ristoranti = new ArrayList<>();

	/**
	 * Crea la schermata e carica i ristoranti del ristoratore.
	 *
	 * @param finestra la finestra principale del programma
	 */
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

	/**
	 * Chiede al server i ristoranti del ristoratore e riempie la tabella.
	 *
	 * @param finestra la finestra principale del programma
	 */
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

	/**
	 * Trova il ristorante selezionato nella tabella. Se non c'è, avvisa l'utente.
	 *
	 * @param finestra la finestra principale del programma
	 * @return il ristorante selezionato, oppure <code>null</code>
	 */
	private Ristorante ristoranteSelezionato(FinestraPrincipale finestra) {
		int riga = tabella.getSelectedRow();
		if (riga == -1) {
			JOptionPane.showMessageDialog(finestra, "Seleziona prima un ristorante dalla tabella.");
			return null;
		}
		return ristoranti.get(riga);
	}

	/**
	 * Apre la finestra con i dettagli del ristorante selezionato.
	 *
	 * @param finestra la finestra principale del programma
	 */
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

	/**
	 * Elimina il ristorante selezionato, dopo aver chiesto conferma.
	 *
	 * @param finestra la finestra principale del programma
	 */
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
