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

import java.awt.Font;
import java.awt.event.*;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * Schermata con cui il ristoratore inserisce un nuovo ristorante.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class SchermataNuovoRistorante extends PannelloStile {
	/**
	 * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Campi per nome, nazione, città e indirizzo.
	 */
	private JTextField campoNome, campoNazione, campoCitta, campoIndirizzo;

	/**
	 * Campi per le coordinate.
	 */
	private JTextField campoLatitudine, campoLongitudine;

	/**
	 * Menu a tendina per la fascia di prezzo.
	 */
	private JComboBox<String> comboFascia;

	/**
	 * Caselle per la consegna a domicilio e la prenotazione online.
	 */
	private JCheckBox checkDelivery, checkPrenotazione;

	/**
	 * Elenco dei tipi di cucina già presenti nel database.
	 */
	private JList<String> listaCucine;

	/**
	 * Campo per scrivere altri tipi di cucina, separati da virgole.
	 */
	private JTextField campoNuovaCucina;

	/**
	 * Crea la schermata e carica l'elenco delle cucine.
	 *
	 * @param finestra la finestra principale del programma
	 */
	public SchermataNuovoRistorante(FinestraPrincipale finestra) {
		setLayout(null);

		JLabel titolo = new JLabel("NUOVO RISTORANTE");
		titolo.setHorizontalAlignment(SwingConstants.CENTER);
		titolo.setBounds(0, 54, 1184, 52);
		stileTitolo(titolo, ARANCIONE);
		add(titolo);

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

		JLabel lblTogli = new JLabel("<html>per togliere una cucina<br>già scelta, fai di nuovo<br>CTRL+clic su di essa.</html>");
		lblTogli.setVerticalAlignment(SwingConstants.TOP);
		lblTogli.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 15));
		lblTogli.setForeground(VERDE);
		lblTogli.setBounds(572, 335, 170, 70);
		add(lblTogli);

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

	/**
	 * Controlla i dati inseriti e, se vanno bene, chiede al server di salvare il ristorante.
	 *
	 * @param finestra la finestra principale del programma
	 */
	private void registra(FinestraPrincipale finestra) {
		String nome = controlloSpaziIndirizzo(campoNome.getText()).toLowerCase();
		String nazione = controlloSpaziIndirizzo(campoNazione.getText()).toLowerCase();
		String citta = controlloSpaziIndirizzo(campoCitta.getText()).toLowerCase();
		String indirizzo = campoIndirizzo.getText().trim().toLowerCase();
		String testoLat = campoLatitudine.getText().trim().replace(',', '.');
		String testoLon = campoLongitudine.getText().trim().replace(',', '.');

		if (nome.isEmpty() || nazione.isEmpty() || citta.isEmpty() || indirizzo.isEmpty()
				|| testoLat.isEmpty() || testoLon.isEmpty()) {
			JOptionPane.showMessageDialog(finestra, "Compila tutti i campi obbligatori (*).");
			return;
		}

		if (controlloLunghezza(finestra, "Il nome", nome, 100)
				|| controlloLunghezza(finestra, "La nazione", nazione, 60)
				|| controlloLunghezza(finestra, "La città", citta, 60)
				|| controlloLunghezza(finestra, "L'indirizzo", indirizzo, 200)) {
			return;
		}

		if (controlloSintassi(finestra, "La nazione", nazione, true)
				|| controlloSintassi(finestra, "La città", citta, true)) {
			return;
		}

		if (controlloIndirizzo(finestra, indirizzo)) {
			return;
		}
		int virgola1 = indirizzo.indexOf(',');
		int virgola2 = indirizzo.indexOf(',', virgola1 + 1);
		indirizzo = controlloSpaziIndirizzo(indirizzo.substring(0, virgola1)) + ", "
				+ indirizzo.substring(virgola1 + 1, virgola2).trim() + ", "
				+ indirizzo.substring(virgola2 + 1).trim();

		Set<String> cucineScelte = new LinkedHashSet<>(listaCucine.getSelectedValuesList());

		for (String pezzo : campoNuovaCucina.getText().split(",")) {
			String nuova = pezzo.trim().toLowerCase().replaceAll("\\s+", " ");
			if (nuova.isEmpty()) {
				continue;
			}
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

		double lat, lon;
		try {
			lat = Double.parseDouble(testoLat);
			lon = Double.parseDouble(testoLon);
		} catch (NumberFormatException ex) {
			JOptionPane.showMessageDialog(finestra, "Latitudine e longitudine devono essere numeri (es. 45.4642).");
			return;
		}
		if (Double.isNaN(lat) || Double.isNaN(lon)) {
			JOptionPane.showMessageDialog(finestra, "Latitudine e longitudine devono essere numeri (es. 45.4642).");
			return;
		}
		if (lat < -90 || lat > 90 || lon < -180 || lon > 180) {
			JOptionPane.showMessageDialog(finestra,
					"Latitudine tra -90 e 90, longitudine tra -180 e 180.");
			return;
		}

		int fascia = comboFascia.getSelectedIndex() + 1;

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

	/**
	 * Toglie gli spazi all'inizio e alla fine del testo e riduce a uno solo gli spazi ripetuti.
	 * Serve a salvare nomi e indirizzi sempre nello stesso modo, così che lo stesso ristorante
	 * scritto con spazi diversi venga riconosciuto come già presente.
	 *
	 * @param testo il testo scritto dall'utente
	 * @return il testo senza spazi in più
	 */
	private static String controlloSpaziIndirizzo(String testo) {
		StringBuilder risultato = new StringBuilder();
		for (char c : testo.trim().toCharArray()) {
			if (c != ' ' || risultato.charAt(risultato.length() - 1) != ' ') {
				risultato.append(c);
			}
		}
		return risultato.toString();
	}

	/**
	 * Controlla che l'indirizzo sia scritto come "via, numero civico, CAP". Se non lo è mostra un
	 * avviso.
	 *
	 * @param finestra la finestra principale del programma
	 * @param indirizzo l'indirizzo da controllare
	 * @return <code>true</code> se l'indirizzo è sbagliato, <code>false</code> se va bene
	 */
	private boolean controlloIndirizzo(FinestraPrincipale finestra, String indirizzo) {
		String esempio = "\nScrivilo come: via, numero civico, CAP (es. via Roma, 12a, 20100).";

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
