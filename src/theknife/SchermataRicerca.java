package theknife;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.event.*;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;

// Schermata di ricerca dei ristoranti con filtri.
// Funziona sia per l'ospite sia per l'utente collegato:
//  - il luogo e' obbligatorio e parte gia' compilato (domicilio dell'utente
//    oppure luogo indicato dall'ospite), ma si puo' cambiare;
//  - gli altri filtri sono facoltativi e si possono combinare (campo vuoto = nessun filtro);
//  - solo il cliente collegato vede il pulsante PREFERITO.
public class SchermataRicerca extends PannelloStile {

	private static final long serialVersionUID = 1L;

	private JTextField campoNazione, campoCitta;
	private JTextField campoPrezzoMin, campoPrezzoMax;
	private JComboBox<String> comboStelle;
	private JCheckBox checkDelivery, checkPrenotazione;
	private JList<String> listaCucine;
	private JTable tabella;
	private DefaultTableModel modelloTabella;
	private JLabel lblEsito;

	// Ristoranti mostrati in tabella, nello stesso ordine delle righe:
	// serve per sapere quale ristorante e' stato selezionato.
	private List<Ristorante> risultati = new ArrayList<>();

	public SchermataRicerca(FinestraPrincipale finestra,String ospiteNazione, String ospiteCitta) {
		 
		setLayout(null);

		JLabel titolo = new JLabel("CERCA RISTORANTI");
		titolo.setHorizontalAlignment(SwingConstants.CENTER);
		titolo.setBounds(321, 25, 541, 52);
		stileTitolo(titolo, ARANCIONE);
		add(titolo);

		// --- Colonna sinistra: luogo e filtri ---
		JLabel lblNazione = new JLabel("nazione*");
		lblNazione.setBounds(76, 120, 99, 35);
		stileScritta(lblNazione);
		add(lblNazione);
		
		campoNazione = new JTextField();
		campoNazione.setColumns(10);
		campoNazione.setBounds(214, 120, 210, 35);
		stileCampo(campoNazione);
		add(campoNazione);

		JLabel lblCitta = new JLabel("città*");
		lblCitta.setBounds(452, 120, 80, 35);
		stileScritta(lblCitta);
		add(lblCitta);

		campoCitta = new JTextField();
		campoCitta.setColumns(10);
		campoCitta.setBounds(544, 120, 210, 35);
		stileCampo(campoCitta);
		add(campoCitta);
		
		// Luogo di partenza: domicilio dell'utente o luogo dell'ospite.
		if (finestra.getUtente() != null) {
			campoNazione.setText(finestra.getUtente().getNazione());
			campoCitta.setText(finestra.getUtente().getCitta());
		} else {
			campoNazione.setText(ospiteNazione);
			campoCitta.setText(ospiteCitta);
		}

		JLabel lblPrezzoMin = new JLabel("prezzo da (€)");
		lblPrezzoMin.setBounds(76, 180, 126, 35);
		stileScritta(lblPrezzoMin);
		add(lblPrezzoMin);

		campoPrezzoMin = new JTextField();
		campoPrezzoMin.setColumns(10);
		campoPrezzoMin.setBounds(214, 180, 100, 35);
		stileCampo(campoPrezzoMin);
		add(campoPrezzoMin);

		JLabel lblPrezzoMax = new JLabel("a (€)");
		lblPrezzoMax.setBounds(339, 180, 50, 35);
		stileScritta(lblPrezzoMax);
		add(lblPrezzoMax);

		campoPrezzoMax = new JTextField();
		campoPrezzoMax.setColumns(10);
		campoPrezzoMax.setBounds(390, 180, 100, 35);
		stileCampo(campoPrezzoMax);
		add(campoPrezzoMax);
		
		JLabel lblStelle = new JLabel("stelle min");
		lblStelle.setBounds(530, 180, 99, 35);
		stileScritta(lblStelle);
		add(lblStelle);

		comboStelle = new JComboBox<String>();
		comboStelle.setModel(new DefaultComboBoxModel<String>(new String[] {"qualsiasi", "1", "2", "3", "4", "5"}));
		comboStelle.setBounds(630, 180, 124, 35);
		stileTendina(comboStelle);
		add(comboStelle);

		checkDelivery = new JCheckBox("solo delivery");
		checkDelivery.setOpaque(false);
		checkDelivery.setFont(new Font("Segoe UI", Font.BOLD, 16));
		checkDelivery.setBounds(76, 235, 224, 30);
		add(checkDelivery);

		checkPrenotazione = new JCheckBox("solo prenotazione online");
		checkPrenotazione.setOpaque(false);
		checkPrenotazione.setFont(new Font("Segoe UI", Font.BOLD, 16));
		checkPrenotazione.setBounds(76, 268, 260, 30);
		add(checkPrenotazione);

		// --- Colonna destra: cucine ---
		JLabel lblCucine = new JLabel("cucine (CTRL+clic per più di una)");
		lblCucine.setBounds(780, 85, 323, 30);
		stileScritta(lblCucine);
		add(lblCucine);

		// Le cucine vengono dal database: le chiediamo al server.
		DefaultListModel<String> modello = new DefaultListModel<>();
		try {
			for (String c : finestra.getServer().getCucine()) modello.addElement(c);
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
		}
		listaCucine = new JList<>(modello);
		listaCucine.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		JScrollPane scrollCucine = new JScrollPane(listaCucine);
		scrollCucine.setBounds(780, 120, 323, 140);
		add(scrollCucine);

		JButton btnCerca = new JButton("CERCA");
		btnCerca.setBounds(918, 272, 185, 43);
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
		stileTabella(tabella, scroll);
		scroll.setBounds(76, 330, 1027, 265);
		add(scroll);

		lblEsito = new JLabel("");
		lblEsito.setHorizontalAlignment(SwingConstants.CENTER);
		lblEsito.setBounds(303, 610, 578, 30);
		stileScritta(lblEsito);
		add(lblEsito);

		// --- Pulsanti ---
		JButton btnIndietro = new JButton("INDIETRO");
		btnIndietro.setBounds(76, 661, 185, 43);
		stilePulsante(btnIndietro, VERDE);
		btnIndietro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Utente u = finestra.getUtente();
				if (u == null) {
					finestra.mostra(new SchermataOspite(finestra, ospiteNazione, ospiteCitta));
				} else if (u.getRuolo().equals("ristoratore")) {
					finestra.mostra(new MenuRistoratore(finestra));
				} else {
					finestra.mostra(new MenuCliente(finestra));
				}
			}
		});
		add(btnIndietro);

		// Il pulsante dei preferiti esiste solo per il cliente collegato:
		// l'ospite e il ristoratore non hanno una lista dei preferiti.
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
				// Il terzo parametro è questa schermata: con "Indietro" si torna qui
				// e la tabella ha ancora i risultati della ricerca.
				finestra.mostra(new SchermataRecensioni(finestra, risultati.get(riga),
						SchermataRicerca.this));
			}
		});
		add(btnRecensioni);
	}

	// Legge i filtri, li manda al server e riempie la tabella con i risultati.
	private void cerca(FinestraPrincipale finestra) {

		// 1. Luogo obbligatorio. I testi vanno in minuscolo come i dati del database.
		String nazione = campoNazione.getText().trim().toLowerCase();
		String citta = campoCitta.getText().trim().toLowerCase();
		if (nazione.isEmpty() || citta.isEmpty()) {
			JOptionPane.showMessageDialog(finestra, "Inserisci nazione e città.");
			return;
		}

		CriteriRicerca criteri = new CriteriRicerca();
		criteri.setNazione(nazione);
		criteri.setCitta(citta);

		// 2. Prezzi: campo vuoto = nessun limite (resta null); altrimenti devono essere interi.
		try {
			String min = campoPrezzoMin.getText().trim();
			String max = campoPrezzoMax.getText().trim();
			if (!min.isEmpty()) criteri.setPrezzoMin(Integer.parseInt(min));
			if (!max.isEmpty()) criteri.setPrezzoMax(Integer.parseInt(max));
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(finestra, "I prezzi devono essere numeri interi (es. 30).");
			return;
		}
		if (criteri.getPrezzoMin() != null && criteri.getPrezzoMax() != null
				&& criteri.getPrezzoMin() > criteri.getPrezzoMax()) {
			JOptionPane.showMessageDialog(finestra, "Il prezzo minimo non può superare il massimo.");
			return;
		}

		// 3. Gli altri filtri: cucine, servizi e stelle.
		criteri.setCucine(new ArrayList<>(listaCucine.getSelectedValuesList()));
		criteri.setSoloDelivery(checkDelivery.isSelected());
		criteri.setSoloPrenotazione(checkPrenotazione.isSelected());

		// Posizione 0 = "qualsiasi"; le altre posizioni coincidono con le stelle (1..5).
		if (comboStelle.getSelectedIndex() > 0) {
			criteri.setStelleMin(comboStelle.getSelectedIndex());
		}

		// 4. Chiamata al server (RMI).
		try {
			risultati = finestra.getServer().cercaRistorante(criteri);
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
			return;
		}

		// 5. Svuota la tabella e la riempie con i risultati nuovi.
		modelloTabella.setRowCount(0);
		for (Ristorante r : risultati) {
			modelloTabella.addRow(new Object[] {
					r.getNome(), r.getCitta(), r.getIndirizzo(),
					"€".repeat(r.getFascia()),            // fascia 3 -> "€€€"
					r.isDelivery() ? "sì" : "no",
					r.isPrenotazioneOnline() ? "sì" : "no" });
		}

		if (risultati.isEmpty()) {
			lblEsito.setText("nessun ristorante corrisponde ai filtri scelti.");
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
			DialogDettagliRistorante.mostra(finestra, r);
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
		}
	}

	// Aggiunge il ristorante selezionato alla lista dei preferiti del cliente collegato.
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
			} else {
				JOptionPane.showMessageDialog(finestra, "Questo ristorante è già tra i tuoi preferiti.");
			}
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
		}
	}
}