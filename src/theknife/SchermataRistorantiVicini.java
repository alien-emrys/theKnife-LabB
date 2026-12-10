package theknife;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.event.*;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;

// Schermata che mostra i ristoranti vicini a un luogo.
// Il luogo di partenza e':
//  - il domicilio dell'utente, se e' collegato;
//  - il luogo indicato nel pop-up "Continua come ospite", se e' un ospite.
// L'utente puo' comunque cambiare luogo scrivendo nei due campi e premendo CERCA.
public class SchermataRistorantiVicini extends PannelloStile {

	private static final long serialVersionUID = 1L;
	// Il luogo in cui cercare, deciso nel costruttore.
	private String nazione, citta;
	private JTable tabella;
	private DefaultTableModel modelloTabella;
	private JLabel lblEsito;

	// Ristoranti mostrati in tabella, nello stesso ordine delle righe:
	// serve per sapere quale ristorante e' stato selezionato.
	private List<Ristorante> risultati = new ArrayList<>();

	public SchermataRistorantiVicini(FinestraPrincipale finestra, String ospiteNazione, String ospiteCitta) {
		setLayout(null);

		JLabel titolo = new JLabel("RISTORANTI VICINI A TE");
		titolo.setHorizontalAlignment(SwingConstants.CENTER);
		titolo.setBounds(321, 40, 541, 52);
		stileTitolo(titolo, ARANCIONE);
		add(titolo);

		// Luogo: domicilio dell'utente collegato oppure luogo indicato dall'ospite.
		// In minuscolo, come i dati salvati nel database.
		if (finestra.getUtente() != null) {
			nazione = finestra.getUtente().getNazione().trim().toLowerCase();
			citta = finestra.getUtente().getCitta().trim().toLowerCase();
		} else {
			nazione = ospiteNazione.trim().toLowerCase();
			citta = ospiteCitta.trim().toLowerCase();
		}

		// Al posto dei campi, una scritta che dice in quale luogo si sta cercando.
		JLabel lblLuogo = new JLabel("luogo: " + citta + ", " + nazione);
		lblLuogo.setHorizontalAlignment(SwingConstants.CENTER);
		lblLuogo.setBounds(303, 120, 578, 35);
		stileScritta(lblLuogo);
		add(lblLuogo);

		// --- Tabella dei risultati ---
		// Le celle non sono modificabili: la tabella serve solo a leggere.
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

		// --- Pulsanti ---
		JButton btnIndietro = new JButton("INDIETRO");
		btnIndietro.setBounds(76, 661, 185, 43);
		stilePulsante(btnIndietro, VERDE);
		btnIndietro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (finestra.getUtente() == null) {
					finestra.mostra(new SchermataOspite(finestra, nazione, citta));
				} else {
					// Utente loggato: torna al suo menu.
					finestra.mostra(new MenuCliente(finestra));
				}
			}
		});
		add(btnIndietro);

		JButton btnDettagli = new JButton("DETTAGLI");
		btnDettagli.setBounds(499, 661, 185, 43);
		stilePulsante(btnDettagli, VERDE);
		btnDettagli.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostraDettagli(finestra);
			}
		});
		add(btnDettagli);
		
		JButton btnRecensioni = new JButton("RECENSIONI");
		// Al centro, tra INDIETRO e DETTAGLI: (1184 - 185) / 2 = 499.
		btnRecensioni.setBounds(918, 661, 185, 43);
		stilePulsante(btnRecensioni, VERDE);
		btnRecensioni.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int riga = tabella.getSelectedRow();
				if (riga < 0) {
					JOptionPane.showMessageDialog(finestra, "Seleziona prima un ristorante dalla tabella.");
					return;
				}
				// Il terzo parametro è questa schermata: con "Indietro" si torna qui
				// e la tabella ha ancora i risultati di prima.
				finestra.mostra(new SchermataRecensioni(finestra, risultati.get(riga),
						SchermataRistorantiVicini.this));
			}
		});
		add(btnRecensioni);

		// Appena si apre la schermata parte subito la ricerca nel luogo di partenza.
		cerca(finestra);
	}

	// Chiede al server i ristoranti del luogo scritto nei campi e riempie la tabella.
	private void cerca(FinestraPrincipale finestra) {

		// 3. Chiamata al server (RMI).
		try {
			risultati = finestra.getServer().ristorantiVicini(nazione, citta);
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
			return;
		}

		// 4. Svuota la tabella e la riempie con i risultati nuovi.
		modelloTabella.setRowCount(0);
		for (Ristorante r : risultati) {
			modelloTabella.addRow(new Object[] {
					r.getNome(), r.getCitta(), r.getIndirizzo(),
					"€".repeat(r.getFascia()),            // fascia 3 -> "€€€"
					r.isDelivery() ? "sì" : "no",
					r.isPrenotazioneOnline() ? "sì" : "no" });
		}

		if (risultati.isEmpty()) {
			lblEsito.setText("nessun ristorante trovato in questo luogo.");
		} else {
			lblEsito.setText("ristoranti trovati: " + risultati.size());
		}
	}

	// Mostra in un pop-up tutte le informazioni del ristorante selezionato.
	private void mostraDettagli(FinestraPrincipale finestra) {

		int riga = tabella.getSelectedRow();
		if (riga < 0) {
			JOptionPane.showMessageDialog(finestra, "Seleziona prima un ristorante dalla tabella.");
			return;
		}

		try {
			// Il server restituisce il ristorante completo: cucine, media stelle e numero recensioni.
			Ristorante r = finestra.getServer().visualizzaRistorante(risultati.get(riga).getId());
			if (r == null) {
				JOptionPane.showMessageDialog(finestra, "Il ristorante non esiste più.");
				return;
			}
			String media = (r.getNumeroRecensioni() == 0)
					? "nessuna recensione"
					: String.format("%.1f", r.getMediaStelle());

			String testo = "Nome: " + r.getNome() + "\n"
					+ "Luogo: " + r.getIndirizzo() + ", " + r.getCitta() + " (" + r.getNazione() + ")\n"
					+ "Fascia di prezzo: " + "€".repeat(r.getFascia()) + "\n"
					+ "Cucine: " + String.join(", ", r.getCucine()) + "\n"
					+ "Delivery: " + (r.isDelivery() ? "sì" : "no") + "\n"
					+ "Prenotazione online: " + (r.isPrenotazioneOnline() ? "sì" : "no") + "\n"
					+ "Media stelle: " + media + "\n"
					+ "Numero recensioni: " + r.getNumeroRecensioni();
			JOptionPane.showMessageDialog(finestra, testo, "DETTAGLI RISTORANTE", JOptionPane.INFORMATION_MESSAGE);
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
		}
		
	}
	
}