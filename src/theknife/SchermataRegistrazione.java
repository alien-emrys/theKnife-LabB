package theknife;

import javax.swing.*;
import javax.swing.text.MaskFormatter;


import java.awt.event.*;
import java.rmi.RemoteException;
import java.text.ParseException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;

public class SchermataRegistrazione extends PannelloStile {

	private static final long serialVersionUID = 1L;
	private JTextField username;
	private JPasswordField passwordField;
	private JPasswordField passwordField_1;
	private JTextField nome;
	private JTextField cognome;
	private JTextField campoIndirizzo;
	private JTextField campoCitta;
	private JTextField campoNazione;
	private JFormattedTextField campoData;
	private JComboBox<String> comboBoxRuolo;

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
		
		// La maschera della data: ogni # è una cifra, le / restano fisse.
		MaskFormatter maschera = null;
		try {
		    maschera = new MaskFormatter("##/##/####");
		    // Al posto delle cifre che mancano si vede il trattino basso.
		    maschera.setPlaceholderCharacter('_');
		} catch (ParseException ex) {
		    // Capita solo se la maschera è scritta male: con "##/##/####" non succede.
		}
		campoData = new JFormattedTextField(maschera);
		campoData.setHorizontalAlignment(SwingConstants.CENTER);
		// Se l'utente lascia la data a metà ed esce dal campo, il testo resta com'è.
		// Senza questa riga Java lo cancellerebbe senza avvisare.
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
	
	private void registra(FinestraPrincipale finestra) {
		
		// 1. Legge quello che l'utente ha scritto.
		String testoUsername = username.getText().trim();
		String testoPassword = new String(passwordField.getPassword());
		String testoConferma = new String(passwordField_1.getPassword());
		String testoNome = nome.getText().trim();
		String testoCognome = cognome.getText().trim();
		String testoIndirizzo = campoIndirizzo.getText().trim();
		String testoCitta = campoCitta.getText().trim();
		String testoNazione = campoNazione.getText().trim();
		String ruolo = (String) comboBoxRuolo.getSelectedItem();
		
		// 2. Controlla che i campi con l'asterisco non siano vuoti.
		//    Il ruolo è vuoto se è rimasta scelta la prima voce, quella vuota.
		if (testoUsername.isEmpty() || testoPassword.isEmpty() || testoNome.isEmpty()
				|| testoCognome.isEmpty() || testoIndirizzo.isEmpty() || testoCitta.isEmpty()
				|| testoNazione.isEmpty() || ruolo.isEmpty()) {
			JOptionPane.showMessageDialog(finestra, "Compila tutti i campi obbligatori (*).");
			return;
		}

		// I testi non devono superare la lunghezza delle colonne della tabella Utenti.
		if (controlloLunghezza(finestra, "Lo username", testoUsername, 30)
				|| controlloLunghezza(finestra, "La password", testoPassword, 10)
				|| controlloLunghezza(finestra, "Il nome", testoNome, 50)
				|| controlloLunghezza(finestra, "Il cognome", testoCognome, 50)
				|| controlloLunghezza(finestra, "L'indirizzo", testoIndirizzo, 100)
				|| controlloLunghezza(finestra, "La città", testoCitta, 60)
				|| controlloLunghezza(finestra, "La nazione", testoNazione, 60)) {
			return;
		}

		// Lo username non può avere spazi in mezzo (quelli all'inizio e alla fine li ha già tolti trim).
		if (testoUsername.contains(" ")) {
			JOptionPane.showMessageDialog(finestra, "Lo username non può contenere spazi.");
			return;
		}

		// Nome, cognome, città e nazione non possono contenere numeri o simboli.
		if (controlloSintassi(finestra, "Il nome", testoNome, false)
				|| controlloSintassi(finestra, "Il cognome", testoCognome, false)
				|| controlloSintassi(finestra, "La città", testoCitta, true)
				|| controlloSintassi(finestra, "La nazione", testoNazione, true)) {
			return;
		}
		
		// 3. Controlla che le due password siano uguali.
		if (!testoPassword.equals(testoConferma)) {
			JOptionPane.showMessageDialog(finestra, "Le due password non coincidono.");
			return;
		}
		
		// 4. La data è facoltativa: se il campo è rimasto vuoto resta null.
		LocalDate dataNascita = null;
		String testoData = campoData.getText();
		if (!testoData.equals("__/__/____")) {
			try {
				// STRICT rifiuta le date che non esistono, come 31/02.
				DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu")
						.withResolverStyle(ResolverStyle.STRICT);
				dataNascita = LocalDate.parse(testoData, formato);
			} catch (DateTimeParseException ex) {
				JOptionPane.showMessageDialog(finestra, "La data di nascita non è valida.");
				return;
			}
			// La data di nascita può essere al massimo quella di ieri:
			// non sono ammesse né la data di oggi né date nel futuro.
			LocalDate ieri = LocalDate.now().minusDays(1);
			if (dataNascita.isAfter(ieri)) {
				JOptionPane.showMessageDialog(finestra, "La data di nascita inserita non è valida");
				return;
			}
		}
		
		// 5. Mette i dati in un oggetto Utente e lo manda al server.
		//    La password viaggia a parte, perché Utente non ha il campo password.
		Utente utente = new Utente(testoUsername, testoNome, testoCognome, dataNascita,
				testoIndirizzo, testoCitta, ruolo, testoNazione);
		try {
			boolean registrato = finestra.getServer().registrazione(utente, testoPassword);
			if (registrato) {
				messaggioBenvenuto(finestra, "REGISTRAZIONE", "Registrazione completata!\nBenvenuto " + utente.getUsername() + "!");
				finestra.mostra(new MenuIniziale(finestra));
			} else {
				// false vuol dire che esiste già un utente con questo username.
				JOptionPane.showMessageDialog(finestra, "Questo username è già in uso: scegline un altro.");
			}
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
		}
	}
}