package theknife;

import javax.swing.*;

import java.awt.Font;
import java.awt.event.*;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashSet;
import java.util.Set;

public class SchermataNuovoRistorante extends PannelloStile {

	private static final long serialVersionUID = 1L;
	
	private JTextField campoNome, campoNazione, campoCitta, campoIndirizzo;
	private JTextField campoLatitudine, campoLongitudine;
	private JComboBox<String> comboFascia;
	private JCheckBox checkDelivery, checkPrenotazione;
	private JList<String> listaCucine;
	private JTextField campoNuovaCucina;
	
	public SchermataNuovoRistorante(FinestraPrincipale finestra) {
		
		setLayout(null);

		JLabel titolo = new JLabel("NUOVO RISTORANTE");
		titolo.setHorizontalAlignment(SwingConstants.CENTER);
		titolo.setBounds(0, 54, 1184, 52);
		stileTitolo(titolo, ARANCIONE);
		add(titolo);

		// --- Colonna sinistra: dati testuali ---
		JLabel lblNome = new JLabel("nome*");
		lblNome.setBounds(176, 160, 110, 35);
		stileScritta(lblNome);
		add(lblNome);

		campoNome = new JTextField();
		campoNome.setColumns(10);
		campoNome.setBounds(330, 160, 224, 35);
		stileCampo(campoNome);
		add(campoNome);

		JLabel lblNazione = new JLabel("nazione*");
		lblNazione.setBounds(176, 220, 110, 35);
		stileScritta(lblNazione);
		add(lblNazione);

		campoNazione = new JTextField();
		campoNazione.setColumns(10);
		campoNazione.setBounds(330, 220, 224, 35);
		stileCampo(campoNazione);
		add(campoNazione);

		JLabel lblCitta = new JLabel("città*");
		lblCitta.setBounds(176, 280, 110, 35);
		stileScritta(lblCitta);
		add(lblCitta);

		campoCitta = new JTextField();
		campoCitta.setColumns(10);
		campoCitta.setBounds(330, 280, 224, 35);
		stileCampo(campoCitta);
		add(campoCitta);

		JLabel lblIndirizzo = new JLabel("indirizzo*");
		lblIndirizzo.setBounds(176, 340, 110, 35);
		stileScritta(lblIndirizzo);
		add(lblIndirizzo);

		campoIndirizzo = new JTextField();
		campoIndirizzo.setColumns(10);
		campoIndirizzo.setBounds(330, 340, 224, 35);
		stileCampo(campoIndirizzo);
		add(campoIndirizzo);

		JLabel lblLatitudine = new JLabel("latitudine*");
		lblLatitudine.setBounds(176, 400, 110, 35);
		stileScritta(lblLatitudine);
		add(lblLatitudine);

		campoLatitudine = new JTextField();
		campoLatitudine.setColumns(10);
		campoLatitudine.setBounds(330, 400, 224, 35);
		stileCampo(campoLatitudine);
		add(campoLatitudine);

		JLabel lblLongitudine = new JLabel("longitudine*");
		lblLongitudine.setBounds(176, 460, 142, 35);
		stileScritta(lblLongitudine);
		add(lblLongitudine);

		campoLongitudine = new JTextField();
		campoLongitudine.setColumns(10);
		campoLongitudine.setBounds(330, 460, 224, 35);
		stileCampo(campoLongitudine);
		add(campoLongitudine);

		// --- Colonna destra: fascia, servizi, cucine ---
		JLabel lblFascia = new JLabel("fascia di prezzo*");
		lblFascia.setBounds(572, 160, 165, 35);
		stileScritta(lblFascia);
		add(lblFascia);

		comboFascia = new JComboBox<String>();
		comboFascia.setModel(new DefaultComboBoxModel<String>(new String[] {"€", "€€", "€€€", "€€€€"}));
		comboFascia.setBounds(749, 160, 224, 35);
		stileTendina(comboFascia);
		add(comboFascia);

		checkDelivery = new JCheckBox("servizio delivery");
		checkDelivery.setOpaque(false);
		checkDelivery.setFont(new Font("Segoe UI", Font.BOLD, 16));
		checkDelivery.setBounds(749, 215, 224, 30);
		add(checkDelivery);

		checkPrenotazione = new JCheckBox("prenotazione online");
		checkPrenotazione.setOpaque(false);
		checkPrenotazione.setFont(new Font("Segoe UI", Font.BOLD, 16));
		checkPrenotazione.setBounds(749, 250, 224, 30);
		add(checkPrenotazione);

		JLabel lblCucine = new JLabel("cucine* (CTRL+clic per più di una)");
		lblCucine.setBounds(572, 295, 366, 30);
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
		JScrollPane scroll = new JScrollPane(listaCucine);
		scroll.setBounds(749, 330, 224, 150);
		add(scroll);

		//campo per scrivere cucine che non sono nella lista
		JLabel lblNuova = new JLabel ("altre cucine (separate da virgole)");
		lblNuova.setBounds(572, 490, 366, 30);
		stileScritta(lblNuova);
		add(lblNuova);
		
		campoNuovaCucina = new JTextField();
		campoNuovaCucina.setColumns(10);
		campoNuovaCucina.setBounds(749, 530, 224, 35);
		stileCampo(campoNuovaCucina);
		add(campoNuovaCucina);
		
		JLabel lblObbligatori = new JLabel("i campi contrassegnati da (*) sono obbligatori.");
		lblObbligatori.setHorizontalAlignment(SwingConstants.CENTER);
		lblObbligatori.setBounds(303, 594, 578, 30);
		stileScritta(lblObbligatori);
		add(lblObbligatori);

		// --- Pulsanti ---
		JButton btnAnnulla = new JButton("ANNULLA");
		btnAnnulla.setBounds(76, 661, 185, 43);
		stilePulsante(btnAnnulla, VERDE);
		btnAnnulla.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				warningAnnulla(finestra, new MenuRistoratore(finestra), "i dati inseriti andranno persi.");
			}
		});
		add(btnAnnulla);

		JButton btnConferma = new JButton("CONFERMA");
		btnConferma.setBounds(918, 661, 185, 43);
		stilePulsante(btnConferma, ARANCIONE);
		btnConferma.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				registra(finestra);
			}
		});
		add(btnConferma);
	}

	private void registra(FinestraPrincipale finestra) {

		// 1. Legge i campi. I testi vanno in minuscolo come i dati di dati.sql,
		//    altrimenti la ricerca per città troverebbe "milano" ma non "Milano".
		String nome = campoNome.getText().trim().toLowerCase();
		String nazione = campoNazione.getText().trim().toLowerCase();
		String citta = campoCitta.getText().trim().toLowerCase();
		String indirizzo = campoIndirizzo.getText().trim().toLowerCase();
		String testoLat = campoLatitudine.getText().trim().replace(',', '.');
		String testoLon = campoLongitudine.getText().trim().replace(',', '.');

		// 2. Campi obbligatori.
		if (nome.isEmpty() || nazione.isEmpty() || citta.isEmpty() || indirizzo.isEmpty()
				|| testoLat.isEmpty() || testoLon.isEmpty()) {
			JOptionPane.showMessageDialog(finestra, "Compila tutti i campi obbligatori (*).");
			return;
		}

		// I testi non devono superare la lunghezza delle colonne della tabella RistorantiTheKnife.
		if (controlloLunghezza(finestra, "Il nome", nome, 100)
				|| controlloLunghezza(finestra, "La nazione", nazione, 60)
				|| controlloLunghezza(finestra, "La città", citta, 60)
				|| controlloLunghezza(finestra, "L'indirizzo", indirizzo, 200)) {
			return;
		}

		// Città e nazione non possono contenere numeri o simboli.
		if (controlloSintassi(finestra, "La nazione", nazione, true)
				|| controlloSintassi(finestra, "La città", citta, true)) {
			return;
		}
		
		// L'indirizzo deve essere scritto come "via, numero civico, CAP".
		if (controlloIndirizzo(finestra, indirizzo)) {
			return;
		}

		// Unisce le cucine scelte dalla lista e quelle scritte a mano.
		// Il Set elimina da solo i duplicati (es. "pizza" scelta e anche riscritta).
		Set<String> cucineScelte = new LinkedHashSet<>(listaCucine.getSelectedValuesList());

		// Le cucine scritte a mano sono separate da virgole: split(",") le divide.
		for (String pezzo : campoNuovaCucina.getText().split(",")) {
			// trim: toglie spazi ai bordi; toLowerCase: tutto minuscolo, come nel database;
			// replaceAll("\\s+", " "): più spazi di fila diventano uno solo.
			String nuova = pezzo.trim().toLowerCase().replaceAll("\\s+", " ");
			if (nuova.isEmpty()) {
				continue;   // es. "pizza,,sushi" oppure campo lasciato vuoto
			}
			// Stessi controlli degli altri campi: lunghezza (Cucine.nome è VARCHAR(50)) e caratteri ammessi.
			if (controlloLunghezza(finestra, "Il tipo di cucina \"" + nuova + "\"", nuova, 50)
					|| controlloSintassi(finestra, "Il tipo di cucina \"" + nuova + "\"", nuova, false)) {
				return;
			}
			cucineScelte.add(nuova);
		}

		if (cucineScelte.isEmpty()) {
			JOptionPane.showMessageDialog(finestra, "Seleziona o scrivi almeno un tipo di cucina.");
			return;
		}
		List<String> cucine = new ArrayList<>(cucineScelte);

		// 3. Coordinate: devono essere numeri e rientrare nei limiti accettati dal DB.
		double lat, lon;
		try {
			lat = Double.parseDouble(testoLat);
			lon = Double.parseDouble(testoLon);
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(finestra, "Latitudine e longitudine devono essere numeri (es. 45.4642).");
			return;
		}
		// parseDouble accetta anche la parola "NaN" ("non è un numero"), che non è né minore
		// né maggiore di niente: i controlli sui limiti qui sotto la lascerebbero passare.
		if (Double.isNaN(lat) || Double.isNaN(lon)) {
			JOptionPane.showMessageDialog(finestra, "Latitudine e longitudine devono essere numeri (es. 45.4642).");
			return;
		}
		if (lat < -90 || lat > 90 || lon < -180 || lon > 180) {
			JOptionPane.showMessageDialog(finestra,
					"Latitudine tra -90 e 90, longitudine tra -180 e 180.");
			return;
		}

		// 4. Fascia: la posizione scelta nel menu (0..3) + 1 dà 1..4.
		int fascia = comboFascia.getSelectedIndex() + 1;

		// 5. Crea l'oggetto e lo manda al server.
//	    Il proprietario è l'utente loggato; l'id non si imposta (lo genera il database).
	try {
		String proprietario = finestra.getUtente().getUsername();

		Ristorante r = new Ristorante();
		r.setNome(nome);
		r.setNazione(nazione);
		r.setCitta(citta);
		r.setIndirizzo(indirizzo);
		r.setLatitudine(lat);
		r.setLongitudine(lon);
		r.setFascia(fascia);
		r.setDelivery(checkDelivery.isSelected());
		r.setPrenotazioneOnline(checkPrenotazione.isSelected());
		r.setProprietario(proprietario);
		r.setCucine(cucine);

		boolean inserito = finestra.getServer().aggiungiRistorante(r);
		if (inserito) {
			JOptionPane.showMessageDialog(finestra, "Ristorante aggiunto!");
			finestra.mostra(new MenuRistoratore(finestra));
		} else {
			JOptionPane.showMessageDialog(finestra,
					"Esiste già un ristorante con questo nome e questo indirizzo.");
		}
	} catch (RemoteException ex) {
		JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
				"Errore", JOptionPane.ERROR_MESSAGE);
	}
	}

	// Controlla che l'indirizzo sia scritto come "via, numero civico, CAP", per esempio
	// "via Roma, 12a, 20100": tre parti separate da virgole, la via di almeno 3 caratteri,
	// il civico di 1-3 cifre seguite al massimo da una lettera, il CAP di esattamente 5 cifre.
	// Se qualcosa non va avvisa l'utente e restituisce true, altrimenti restituisce false.
	private boolean controlloIndirizzo(FinestraPrincipale finestra, String indirizzo) {
		String esempio = "\nScrivilo come: via, numero civico, CAP (es. via Roma, 12a, 20100).";

		// split(",", -1) divide il testo a ogni virgola (il -1 tiene anche le parti vuote,
		// per esempio dopo una virgola in fondo): devono uscire esattamente tre parti.
		String[] parti = indirizzo.split(",", -1);
		if (parti.length != 3) {
			JOptionPane.showMessageDialog(finestra,
					"L'indirizzo deve avere via, numero civico e CAP separati da virgole." + esempio);
			return true;
		}
		String via = parti[0].trim();
		String civico = parti[1].trim();
		String cap = parti[2].trim();

		if (via.length() < 3) {
			JOptionPane.showMessageDialog(finestra, "La via deve avere almeno 3 caratteri." + esempio);
			return true;
		}

		// Numero civico: conta le cifre iniziali, poi guarda cosa resta dopo.
		int cifre = 0;
		while (cifre < civico.length() && civico.charAt(cifre) >= '0' && civico.charAt(cifre) <= '9') {
			cifre++;
		}
		int resto = civico.length() - cifre;
		boolean civicoValido = cifre >= 1 && cifre <= 3
				&& (resto == 0 || (resto == 1 && Character.isLetter(civico.charAt(cifre))));
		if (!civicoValido) {
			JOptionPane.showMessageDialog(finestra,
					"Il numero civico deve avere da 1 a 3 cifre, seguite al massimo da una lettera (es. 12 o 12a)."
							+ esempio);
			return true;
		}

		// CAP: esattamente 5 caratteri, tutti cifre.
		boolean capValido = cap.length() == 5;
		for (int i = 0; i < cap.length(); i++) {
			if (cap.charAt(i) < '0' || cap.charAt(i) > '9') {
				capValido = false;
			}
		}
		if (!capValido) {
			JOptionPane.showMessageDialog(finestra, "Il CAP deve avere esattamente 5 cifre." + esempio);
			return true;
		}
		return false;
	}
}