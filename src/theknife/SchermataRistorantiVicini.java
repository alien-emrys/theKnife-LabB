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

	private JTextField campoNazione, campoCitta;
	private JTable tabella;
	private DefaultTableModel modelloTabella;
	private JLabel lblEsito;

	// Ristoranti mostrati in tabella, nello stesso ordine delle righe:
	// serve per sapere quale ristorante e' stato selezionato.
	private List<Ristorante> risultati = new ArrayList<>();

	public SchermataRistorantiVicini(FinestraPrincipale finestra, String lblNazione, String lblCitta) {
		setLayout(null);

		JLabel titolo = new JLabel("RISTORANTI VICINI A TE");
		titolo.setHorizontalAlignment(SwingConstants.CENTER);
		titolo.setBounds(321, 40, 541, 52);
		stileTitolo(titolo, ARANCIONE);
		add(titolo);

		// --- Riga del luogo: nazione, città e pulsante CERCA ---
		campoNazione = aggiungiRiga("nazione*", 76, 120, 180, 120, 224);
		campoCitta = aggiungiRiga("città*", 440, 120, 530, 120, 224);

		// Luogo di partenza: domicilio dell'utente o luogo dell'ospite.
		if (finestra.getUtente() != null) {
			campoNazione.setText(finestra.getUtente().getNazione());
			campoCitta.setText(finestra.getUtente().getCitta());
		} else {
			campoNazione.setText(lblNazione);
			campoCitta.setText(lblCitta);
		}

		JButton btnCerca = new JButton("CERCA");
		btnCerca.setBounds(918, 116, 185, 43);
		stilePulsante(btnCerca, ARANCIONE);
		btnCerca.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				cerca(finestra);
			}
		});
		add(btnCerca);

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
					// Ospite: torna al menu iniziale (login / registrazione / ospite).
					finestra.mostra(new MenuIniziale(finestra));
				} else {
					// Utente loggato: torna al suo menu.
					finestra.mostra(new MenuCliente(finestra));
				}
			}
		});
		add(btnIndietro);

		JButton btnDettagli = new JButton("DETTAGLI");
		btnDettagli.setBounds(918, 661, 185, 43);
		stilePulsante(btnDettagli, VERDE);
		btnDettagli.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostraDettagli(finestra);
			}
		});
		add(btnDettagli);

		// Appena si apre la schermata parte subito la ricerca nel luogo di partenza.
		cerca(finestra);
	}

	/** Crea etichetta + campo di testo e restituisce il campo (evita ripetizioni). */
	private JTextField aggiungiRiga(String testo, int xL, int yL, int xC, int yC, int larghezza) {
		JLabel etichetta = new JLabel(testo);
		etichetta.setBounds(xL, yL, 99, 35);
		stileScritta(etichetta);
		add(etichetta);
		JTextField campo = new JTextField();
		campo.setColumns(10);
		campo.setBounds(xC, yC, larghezza, 35);
		stileCampo(campo);
		add(campo);
		return campo;
	}

	// Chiede al server i ristoranti del luogo scritto nei campi e riempie la tabella.
	private void cerca(FinestraPrincipale finestra) {

		// 1. Legge i campi. In minuscolo, come i dati salvati nel database.
		String nazione = campoNazione.getText().trim().toLowerCase();
		String citta = campoCitta.getText().trim().toLowerCase();

		// 2. Il luogo è obbligatorio (lo richiede anche il server).
		if (nazione.isEmpty() || citta.isEmpty()) {
			JOptionPane.showMessageDialog(finestra, "Inserisci nazione e città.");
			return;
		}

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