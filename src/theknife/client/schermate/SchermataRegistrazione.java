/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.client.schermate;

import theknife.Utente;
import theknife.client.FinestraPrincipale;
import theknife.client.PannelloStile;
import javax.swing.*;
import javax.swing.text.MaskFormatter;

import java.awt.event.*;
import java.rmi.RemoteException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

/**
 * Schermata per registrarsi come cliente o come ristoratore.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class SchermataRegistrazione extends PannelloStile {
	/**
	 * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Campo per lo username.
	 */
	private JTextField username;

	/**
	 * Campo per la password.
	 */
	private JPasswordField passwordField;

	/**
	 * Campo per ripetere la password.
	 */
	private JPasswordField passwordField_1;

	/**
	 * Campo per il nome.
	 */
	private JTextField nome;

	/**
	 * Campo per il cognome.
	 */
	private JTextField cognome;

	/**
	 * Campo per l'indirizzo.
	 */
	private JTextField campoIndirizzo;

	/**
	 * Campo per la città.
	 */
	private JTextField campoCitta;

	/**
	 * Campo per la nazione.
	 */
	private JTextField campoNazione;

	/**
	 * Campo per la data di nascita, nel formato giorno/mese/anno.
	 */
	private JFormattedTextField campoData;

	/**
	 * Menu a tendina per scegliere il ruolo.
	 */
	private JComboBox<String> comboBoxRuolo;

	/**
	 * Crea la schermata con i campi e i pulsanti.
	 *
	 * @param finestra la finestra principale del programma
	 */
	public SchermataRegistrazione(FinestraPrincipale finestra) {
		setLayout(null);

		JButton btnAnnulla = new JButton("ANNULLA");
		btnAnnulla.setBounds(76, 661, 185, 43);
		stilePulsante(btnAnnulla, VERDE);

		btnAnnulla.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				warningAnnulla(finestra,new MenuIniziale(finestra),"i tuoi dati andranno persi.");
			}
		});

		add(btnAnnulla);

		JLabel lblRegistrazione = new JLabel("REGISTRAZIONE");
		lblRegistrazione.setHorizontalAlignment(SwingConstants.CENTER);
		lblRegistrazione.setBounds(421, 54, 341, 52);
		stileTitolo(lblRegistrazione,ARANCIONE);
		add(lblRegistrazione);

		username = new JTextField();
		username.setBounds(292, 234, 224, 35);
		stileCampo(username);
		add(username);
		username.setColumns(10);

		JLabel lbluser = new JLabel("username*");
		lbluser.setBounds(186, 234, 99, 35);
		stileScritta(lbluser);
		add(lbluser);

		JLabel lblPassword = new JLabel("password*");
		lblPassword.setBounds(186, 294, 99, 35);
		stileScritta(lblPassword);
		add(lblPassword);

		passwordField = new JPasswordField();
		passwordField.setBounds(292, 294, 224, 35);
		stileCampo(passwordField);
		add(passwordField);

		JLabel lblInserimento = new JLabel("inserisci i tuoi dati nei campi sottostanti.");
		lblInserimento.setHorizontalAlignment(SwingConstants.CENTER);
		lblInserimento.setBounds(303, 141, 578, 30);
		stileScritta(lblInserimento);
		add(lblInserimento);

		passwordField_1 = new JPasswordField();
		passwordField_1.setBounds(292, 357, 224, 35);
		stileCampo(passwordField_1);
		add(passwordField_1);

		JLabel lblReinserireLaPassword = new JLabel("reinserire la password*");
		stileScritta(lblReinserireLaPassword);
		lblReinserireLaPassword.setBounds(76, 357, 199, 35);
		add(lblReinserireLaPassword);

		JLabel lblNome = new JLabel("nome*");
		lblNome.setBounds(210, 425, 65, 35);
		stileScritta(lblNome);
		add(lblNome);

		nome = new JTextField();
		nome.setColumns(10);
		nome.setBounds(292, 425, 224, 35);
		stileCampo(nome);
		add(nome);

		JLabel lblCognome = new JLabel("cognome*");
		lblCognome.setBounds(186, 492, 99, 35);
		stileScritta(lblCognome);
		add(lblCognome);

		cognome = new JTextField();
		cognome.setColumns(10);
		cognome.setBounds(292, 492, 224, 35);
		stileCampo(cognome);
		add(cognome);

		JButton btnConferma = new JButton("CONFERMA");
		btnConferma.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int scelta = warningConferma(finestra,"i tuoi dati non saranno modificabili in seguito.");
				if(scelta==JOptionPane.YES_OPTION) {
					registra(finestra);
				}
			}
		});
		btnConferma.setBounds(918, 661, 185, 43);
		stilePulsante(btnConferma,ARANCIONE);
		add(btnConferma);

		JLabel lblData = new JLabel("data di nascita");
		lblData.setBounds(607, 234, 135, 35);
		stileScritta(lblData);
		add(lblData);

		campoIndirizzo = new JTextField();
		campoIndirizzo.setColumns(10);
		campoIndirizzo.setBounds(749, 294, 224, 35);
		stileCampo(campoIndirizzo);
		add(campoIndirizzo);

		JLabel lblIndirizzo = new JLabel("indirizzo*");
		lblIndirizzo.setBounds(655, 294, 87, 35);
		stileScritta(lblIndirizzo);
		add(lblIndirizzo);

		JLabel lblCitta = new JLabel("città*");
		lblCitta.setBounds(682, 357, 60, 35);
		stileScritta(lblCitta);
		add(lblCitta);

		campoCitta = new JTextField();
		campoCitta.setColumns(10);
		campoCitta.setBounds(749, 357, 224, 35);
		stileCampo(campoCitta);
		add(campoCitta);

		JLabel lblNazione = new JLabel("nazione*");
		lblNazione.setBounds(655, 425, 87, 35);
		stileScritta(lblNazione);
		add(lblNazione);

		campoNazione = new JTextField();
		campoNazione.setColumns(10);
		campoNazione.setBounds(749, 425, 224, 35);
		stileCampo(campoNazione);
		add(campoNazione);

		MaskFormatter maschera = null;
		try {
		    maschera = new MaskFormatter("##/##/####");
		    maschera.setPlaceholderCharacter('_');
		} catch (ParseException ex) {
		}
		campoData = new JFormattedTextField(maschera);
		campoData.setHorizontalAlignment(SwingConstants.CENTER);
		campoData.setFocusLostBehavior(JFormattedTextField.PERSIST);
		campoData.setBounds(749, 234, 110, 35);
		stileCampo(campoData);
		add(campoData);

		JLabel lblRuolo = new JLabel("ruolo*");
		lblRuolo.setBounds(677, 492, 65, 35);
		stileScritta(lblRuolo);
		add(lblRuolo);

		JLabel lblICampiContrassegnati = new JLabel("i campi contrassegnati da (*) sono obbligatori.");
		lblICampiContrassegnati.setHorizontalAlignment(SwingConstants.CENTER);
		lblICampiContrassegnati.setBounds(303, 594, 578, 30);
		stileScritta(lblICampiContrassegnati);
		add(lblICampiContrassegnati);

		comboBoxRuolo = new JComboBox<>();
		comboBoxRuolo.setModel(new DefaultComboBoxModel<>(new String[] {"", "cliente", "ristoratore"}));
		comboBoxRuolo.setBounds(749, 489, 224, 35);
		stileTendina(comboBoxRuolo);
		add(comboBoxRuolo);
	}

	/**
	 * Controlla i dati inseriti e, se vanno bene, chiede al server di registrare l'utente.
	 *
	 * @param finestra la finestra principale del programma
	 */
	private void registra(FinestraPrincipale finestra) {
		String testoUsername = username.getText().trim();
		String testoPassword = new String(passwordField.getPassword());
		String testoConferma = new String(passwordField_1.getPassword());
		String testoNome = nome.getText().trim();
		String testoCognome = cognome.getText().trim();
		String testoIndirizzo = campoIndirizzo.getText().trim();
		String testoCitta = campoCitta.getText().trim();
		String testoNazione = campoNazione.getText().trim();
		String ruolo = (String) comboBoxRuolo.getSelectedItem();

		if (testoUsername.isEmpty() || testoPassword.isEmpty() || testoNome.isEmpty()
				|| testoCognome.isEmpty() || testoIndirizzo.isEmpty() || testoCitta.isEmpty()
				|| testoNazione.isEmpty() || ruolo.isEmpty()) {
			JOptionPane.showMessageDialog(finestra, "Compila tutti i campi obbligatori (*).");
			return;
		}

		if (controlloLunghezza(finestra, "Lo username", testoUsername, 30)
				|| controlloLunghezza(finestra, "La password", testoPassword, 10)
				|| controlloLunghezza(finestra, "Il nome", testoNome, 50)
				|| controlloLunghezza(finestra, "Il cognome", testoCognome, 50)
				|| controlloLunghezza(finestra, "L'indirizzo", testoIndirizzo, 100)
				|| controlloLunghezza(finestra, "La città", testoCitta, 60)
				|| controlloLunghezza(finestra, "La nazione", testoNazione, 60)) {
			return;
		}

		if (testoUsername.contains(" ")) {
			JOptionPane.showMessageDialog(finestra, "Lo username non può contenere spazi.");
			return;
		}

		if (controlloSintassi(finestra, "Il nome", testoNome, false)
				|| controlloSintassi(finestra, "Il cognome", testoCognome, false)
				|| controlloSintassi(finestra, "La città", testoCitta, true)
				|| controlloSintassi(finestra, "La nazione", testoNazione, true)) {
			return;
		}

		if (!testoPassword.equals(testoConferma)) {
			JOptionPane.showMessageDialog(finestra, "Le due password non coincidono.");
			return;
		}

		LocalDate dataNascita = null;
		String testoData = campoData.getText();
		if (!testoData.equals("__/__/____")) {
			try {
				DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu")
						.withResolverStyle(ResolverStyle.STRICT);
				dataNascita = LocalDate.parse(testoData, formato);
			} catch (DateTimeParseException ex) {
				JOptionPane.showMessageDialog(finestra, "La data di nascita non è valida.");
				return;
			}
			LocalDate ieri = LocalDate.now().minusDays(1);
			if (dataNascita.isAfter(ieri)) {
				JOptionPane.showMessageDialog(finestra, "La data di nascita inserita non è valida");
				return;
			}
		}

		Utente utente = new Utente(testoUsername, testoNome, testoCognome, dataNascita,
				testoIndirizzo, testoCitta, ruolo, testoNazione);
		try {
			boolean registrato = finestra.getServer().registrazione(utente, testoPassword);
			if (registrato) {
				messaggioBenvenuto(finestra, "REGISTRAZIONE", "Registrazione completata!\nBenvenuto " + utente.getUsername() + "!");
				finestra.mostra(new MenuIniziale(finestra));
			} else {
				JOptionPane.showMessageDialog(finestra, "Questo username è già in uso: scegline un altro.");
			}
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
		}
	}
}
