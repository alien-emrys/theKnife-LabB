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
 * Schermata con i ristoranti preferiti del cliente.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class SchermataPreferiti extends PannelloStile {
	/**
	 * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Tabella con i preferiti.
	 */
	private JTable tabella;

	/**
	 * Righe mostrate nella tabella.
	 */
	private DefaultTableModel modelloTabella;

	/**
	 * Scritta con il numero di preferiti.
	 */
	private JLabel lblEsito;

	/**
	 * Ristoranti nello stesso ordine delle righe della tabella.
	 */
	private List<Ristorante> preferiti = new ArrayList<>();

	/**
	 * Crea la schermata e carica i preferiti del cliente.
	 *
	 * @param finestra la finestra principale del programma
	 */
	public SchermataPreferiti(FinestraPrincipale finestra) {
		setLayout(null);

		JLabel titolo = new JLabel("I MIEI PREFERITI");
		titolo.setHorizontalAlignment(SwingConstants.CENTER);
		titolo.setBounds(321, 40, 541, 52);
		stileTitolo(titolo, ARANCIONE);
		add(titolo);

		JLabel lblIstruzioni = new JLabel("seleziona un ristorante dalla tabella.");
		lblIstruzioni.setHorizontalAlignment(SwingConstants.CENTER);
		lblIstruzioni.setBounds(303, 120, 578, 35);
		stileScritta(lblIstruzioni);
		add(lblIstruzioni);

		modelloTabella = new DefaultTableModel(
				new String[] {"nome", "città", "indirizzo", "fascia", "delivery", "prenotazione"}, 0) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int riga, int colonna) {
				return false;
			}
		};
		tabella = new JTable(modelloTabella);

		JScrollPane scroll = new JScrollPane(tabella);
		stileTabella(tabella, scroll);
		scroll.setBounds(76, 190, 1027, 400);
		add(scroll);

		lblEsito = new JLabel("");
		lblEsito.setHorizontalAlignment(SwingConstants.CENTER);
		lblEsito.setBounds(303, 605, 578, 30);
		stileScritta(lblEsito);
		add(lblEsito);

		JButton btnIndietro = new JButton("INDIETRO");
		btnIndietro.setBounds(76, 661, 185, 43);
		stilePulsante(btnIndietro, VERDE);
		btnIndietro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.mostra(new MenuCliente(finestra));
			}
		});
		add(btnIndietro);

		JButton btnRimuovi = new JButton("RIMUOVI");
		btnRimuovi.setBounds(357, 661, 185, 43);
		stilePulsante(btnRimuovi, ARANCIONE);
		btnRimuovi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				rimuovi(finestra);
			}
		});
		add(btnRimuovi);

		JButton btnRecensioni = new JButton("RECENSIONI");
		btnRecensioni.setBounds(637, 661, 185, 43);
		stilePulsante(btnRecensioni, VERDE);
		btnRecensioni.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Ristorante r = ristoranteSelezionato(finestra);
				if (r == null) {
					return;
				}

				finestra.mostra(new SchermataRecensioni(finestra, r, SchermataPreferiti.this));
			}
		});
		add(btnRecensioni);

		JButton btnDettagli = new JButton("DETTAGLI");
		btnDettagli.setBounds(918, 661, 185, 43);
		stilePulsante(btnDettagli, VERDE);
		btnDettagli.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostraDettagli(finestra);
			}
		});
		add(btnDettagli);

		caricaPreferiti(finestra);
	}

	/**
	 * Chiede al server i preferiti del cliente e riempie la tabella.
	 *
	 * @param finestra la finestra principale del programma
	 */
	private void caricaPreferiti(FinestraPrincipale finestra) {
		try {
			String cliente = finestra.getUtente().getUsername();
			preferiti = finestra.getServer().visualizzaPreferiti(cliente);
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
			return;
		}

		modelloTabella.setRowCount(0);
		for (Ristorante r : preferiti) {
			modelloTabella.addRow(new Object[] {
					r.getNome(), r.getCitta(), r.getIndirizzo(),
					"€".repeat(r.getFascia()),
					r.isDelivery() ? "sì" : "no",
					r.isPrenotazioneOnline() ? "sì" : "no" });
		}

		if (preferiti.isEmpty()) {
			lblEsito.setText("non hai ancora ristoranti preferiti.");
		} else {
			lblEsito.setText("ristoranti preferiti: " + preferiti.size());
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
		if (riga < 0) {
			JOptionPane.showMessageDialog(finestra, "Seleziona prima un ristorante dalla tabella.");
			return null;
		}
		return preferiti.get(riga);
	}

	/**
	 * Toglie dai preferiti il ristorante selezionato, dopo aver chiesto conferma.
	 *
	 * @param finestra la finestra principale del programma
	 */
	private void rimuovi(FinestraPrincipale finestra) {
		Ristorante r = ristoranteSelezionato(finestra);
		if (r == null) {
			return;
		}

		int scelta = warningConferma(finestra, "\"" + r.getNome() + "\" verrà tolto dai preferiti.");
		if (scelta != JOptionPane.YES_OPTION) {
			return;
		}

		try {
			String cliente = finestra.getUtente().getUsername();
			if (finestra.getServer().rimuoviPreferito(cliente, r.getId())) {
				caricaPreferiti(finestra);
			} else {
				JOptionPane.showMessageDialog(finestra, "Il ristorante non era più tra i preferiti.");
				caricaPreferiti(finestra);
			}
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
		}
	}

	/**
	 * Apre la finestra con i dettagli del ristorante selezionato.
	 *
	 * @param finestra la finestra principale del programma
	 */
	private void mostraDettagli(FinestraPrincipale finestra) {
		Ristorante selezionato = ristoranteSelezionato(finestra);
		if (selezionato == null) {
			return;
		}
		try {
			Ristorante r = finestra.getServer().visualizzaRistorante(selezionato.getId());
			if (r == null) {
				JOptionPane.showMessageDialog(finestra, "Il ristorante non esiste più.");
				return;
			}
			DialogDettagliRistorante.mostra(finestra, r);
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
		}
	}
}
