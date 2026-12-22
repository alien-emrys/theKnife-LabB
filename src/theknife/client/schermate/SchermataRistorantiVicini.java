/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.client.schermate;

import theknife.Ristorante;
import theknife.Utente;
import theknife.client.FinestraPrincipale;
import theknife.client.PannelloStile;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.event.*;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;

/**
 * Schermata con i ristoranti della città in cui abita l'utente o in cui si trova l'ospite.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class SchermataRistorantiVicini extends PannelloStile {
	/**
	 * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Nazione e città in cui cercare.
	 */
	private String nazione, citta;

	/**
	 * Tabella con i ristoranti trovati.
	 */
	private JTable tabella;

	/**
	 * Righe mostrate nella tabella.
	 */
	private DefaultTableModel modelloTabella;

	/**
	 * Scritta con il numero di ristoranti trovati.
	 */
	private JLabel lblEsito;

	/**
	 * Ristoranti nello stesso ordine delle righe della tabella.
	 */
	private List<Ristorante> risultati = new ArrayList<>();

	/**
	 * Crea la schermata e fa subito la ricerca.
	 *
	 * @param finestra la finestra principale del programma
	 * @param ospiteNazione la nazione indicata dall'ospite, <code>null</code> se l'utente ha fatto
	 *         l'accesso
	 * @param ospiteCitta la città indicata dall'ospite, <code>null</code> se l'utente ha fatto
	 *         l'accesso
	 */
	public SchermataRistorantiVicini(FinestraPrincipale finestra, String ospiteNazione, String ospiteCitta) {
		setLayout(null);

		JLabel titolo = new JLabel("RISTORANTI VICINI A TE");
		titolo.setHorizontalAlignment(SwingConstants.CENTER);
		titolo.setBounds(321, 40, 541, 52);
		stileTitolo(titolo, ARANCIONE);
		add(titolo);

		if (finestra.getUtente() != null) {
			nazione = finestra.getUtente().getNazione().trim().toLowerCase();
			citta = finestra.getUtente().getCitta().trim().toLowerCase();
		} else {
			nazione = ospiteNazione.trim().toLowerCase();
			citta = ospiteCitta.trim().toLowerCase();
		}

		JLabel lblLuogo = new JLabel("luogo: " + citta + ", " + nazione);
		lblLuogo.setHorizontalAlignment(SwingConstants.CENTER);
		lblLuogo.setBounds(303, 120, 578, 35);
		stileScritta(lblLuogo);
		add(lblLuogo);

		modelloTabella = new DefaultTableModel(
				new String[] {"nome", "città", "indirizzo", "fascia", "delivery", "prenotazione"}, 0) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int riga, int colonna) {
				return false;
			}
		};
		tabella = new JTable(modelloTabella);
		tabella.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
		tabella.setRowHeight(28);
		tabella.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tabella.getTableHeader().setReorderingAllowed(false);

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
				if (finestra.getUtente() == null) {
					finestra.mostra(new SchermataOspite(finestra, nazione, citta));
				} else {
					finestra.mostra(new MenuCliente(finestra));
				}
			}
		});
		add(btnIndietro);

		Utente u = finestra.getUtente();
		if (u != null && u.getRuolo().equals("cliente")) {
			JButton btnPreferito = new JButton("PREFERITO");
			btnPreferito.setBounds(357, 661, 185, 43);
			stilePulsante(btnPreferito, ARANCIONE);
			btnPreferito.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					aggiungiAiPreferiti(finestra);
				}
			});
			add(btnPreferito);
		}

		JButton btnDettagli = new JButton("DETTAGLI");
		btnDettagli.setBounds(918, 661, 185, 43);
		stilePulsante(btnDettagli, VERDE);
		btnDettagli.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostraDettagli(finestra);
			}
		});
		add(btnDettagli);

		JButton btnRecensioni = new JButton("RECENSIONI");
		btnRecensioni.setBounds(637, 661, 185, 43);
		stilePulsante(btnRecensioni, VERDE);
		btnRecensioni.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int riga = tabella.getSelectedRow();
				if (riga < 0) {
					JOptionPane.showMessageDialog(finestra, "Seleziona prima un ristorante dalla tabella.");
					return;
				}
				finestra.mostra(new SchermataRecensioni(finestra, risultati.get(riga),
						SchermataRistorantiVicini.this));
			}
		});
		add(btnRecensioni);

		cerca(finestra);
	}

	/**
	 * Chiede al server i ristoranti della città e riempie la tabella.
	 *
	 * @param finestra la finestra principale del programma
	 */
	private void cerca(FinestraPrincipale finestra) {
		try {
			risultati = finestra.getServer().ristorantiVicini(nazione, citta);
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
			return;
		}

		modelloTabella.setRowCount(0);
		for (Ristorante r : risultati) {
			modelloTabella.addRow(new Object[] {
					r.getNome(), r.getCitta(), r.getIndirizzo(),
					"€".repeat(r.getFascia()),
					r.isDelivery() ? "sì" : "no",
					r.isPrenotazioneOnline() ? "sì" : "no" });
		}

		if (risultati.isEmpty()) {
			lblEsito.setText("nessun ristorante trovato in questo luogo.");
		} else {
			lblEsito.setText("ristoranti trovati: " + risultati.size());
		}
	}

	/**
	 * Apre la finestra con i dettagli del ristorante selezionato.
	 *
	 * @param finestra la finestra principale del programma
	 */
	private void mostraDettagli(FinestraPrincipale finestra) {
		int riga = tabella.getSelectedRow();
		if (riga < 0) {
			JOptionPane.showMessageDialog(finestra, "Seleziona prima un ristorante dalla tabella.");
			return;
		}

		try {
			Ristorante r = finestra.getServer().visualizzaRistorante(risultati.get(riga).getId());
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

	/**
	 * Aggiunge il ristorante selezionato ai preferiti del cliente.
	 *
	 * @param finestra la finestra principale del programma
	 */
	private void aggiungiAiPreferiti(FinestraPrincipale finestra) {
		int riga = tabella.getSelectedRow();
		if (riga < 0) {
			JOptionPane.showMessageDialog(finestra, "Seleziona prima un ristorante dalla tabella.");
			return;
		}
		try {
			Ristorante r = risultati.get(riga);
			boolean aggiunto = finestra.getServer().aggiungiPreferito(finestra.getUtente().getUsername(), r.getId());
			if (aggiunto) {
				JOptionPane.showMessageDialog(finestra, "\"" + r.getNome() + "\" è stato aggiunto ai preferiti.");
			} else if (finestra.getServer().visualizzaRistorante(r.getId()) == null) {
				JOptionPane.showMessageDialog(finestra, "Il ristorante non esiste più.");
			} else {
				JOptionPane.showMessageDialog(finestra, "Questo ristorante è già tra i tuoi preferiti.");
			}
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
		}
	}
}
