package theknife;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.text.MaskFormatter;

import java.awt.*;
import java.awt.event.*;
import java.text.ParseException;

public class SchermataRegistrazione extends PannelloStile {
	private JTextField username;
	private JPasswordField passwordField;
	private JPasswordField passwordField_1;
	private JTextField nome;
	private JTextField cognome;
	private JTextField campoIndirizzo;
	private JTextField campoCitta;
	private JTextField campoNazione;

	public SchermataRegistrazione(FinestraPrincipale finestra) {
		setLayout(null);
		
		JButton btnAnnulla = new JButton("ANNULLA");
		btnAnnulla.setBounds(76, 673, 185, 43);
		stilePulsante(btnAnnulla, VERDE);
		
		btnAnnulla.addActionListener(new ActionListener() {
			
			public void actionPerformed(ActionEvent e) {
				
				warningAnnulla(finestra,new MenuIniziale(finestra));
			}
		});
		
		add(btnAnnulla);
		
		JLabel lblRegistrazione = new JLabel("REGISTRAZIONE");
		lblRegistrazione.setHorizontalAlignment(SwingConstants.CENTER);
		lblRegistrazione.setBounds(421, 60, 341, 52);
		stileTitolo(lblRegistrazione,ARANCIONE);
		add(lblRegistrazione);
		
		username = new JTextField();
		username.setBounds(292, 240, 224, 35);
		stileCampo(username);
		add(username);
		username.setColumns(10);
		
		JLabel lbluser = new JLabel("username*");
		lbluser.setBounds(186, 240, 99, 35);
		stileScritta(lbluser);
		add(lbluser);
		
		JLabel lblPassword = new JLabel("password*");
		lblPassword.setBounds(186, 300, 99, 35);
		stileScritta(lblPassword);
		add(lblPassword);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(292, 300, 224, 35);
		stileCampo(passwordField);
		add(passwordField);
		
		JLabel lblInserimento = new JLabel("inserisci i tuoi dati nei campi sottostanti.");
		lblInserimento.setHorizontalAlignment(SwingConstants.CENTER);
		lblInserimento.setBounds(303, 147, 578, 30);
		stileScritta(lblInserimento);
		add(lblInserimento);
		
		passwordField_1 = new JPasswordField();
		passwordField_1.setBounds(292, 363, 224, 35);
		stileCampo(passwordField_1);
		add(passwordField_1);
		
		JLabel lblReinserireLaPassword = new JLabel("reinserire la password*");
		stileScritta(lblReinserireLaPassword);
		lblReinserireLaPassword.setBounds(76, 363, 199, 35);
		add(lblReinserireLaPassword);
		
		JLabel lblNome = new JLabel("nome*");
		lblNome.setBounds(210, 431, 65, 35);
		stileScritta(lblNome);
		add(lblNome);
		
		nome = new JTextField();
		nome.setColumns(10);
		nome.setBounds(292, 431, 224, 35);
		stileCampo(nome);
		add(nome);
		
		JLabel lblCognome = new JLabel("cognome*");
		lblCognome.setBounds(186, 498, 99, 35);
		stileScritta(lblCognome);
		add(lblCognome);
		
		cognome = new JTextField();
		cognome.setColumns(10);
		cognome.setBounds(292, 498, 224, 35);
		stileCampo(cognome);
		add(cognome);
		
		JButton btnCompleta = new JButton("COMPLETA");
		btnCompleta.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnCompleta.setBounds(918, 673, 185, 43);
		stilePulsante(btnCompleta,ARANCIONE);
		add(btnCompleta);
		
		JLabel lblData = new JLabel("data di nascita");
		lblData.setBounds(607, 240, 135, 35);
		stileScritta(lblData);
		add(lblData);
		
		campoIndirizzo = new JTextField();
		campoIndirizzo.setColumns(10);
		campoIndirizzo.setBounds(749, 300, 224, 35);
		stileCampo(campoIndirizzo);
		add(campoIndirizzo);
		
		JLabel lblIndirizzo = new JLabel("indirizzo*");
		lblIndirizzo.setBounds(655, 300, 87, 35);
		stileScritta(lblIndirizzo);
		add(lblIndirizzo);
		
		JLabel lblCitta = new JLabel("città*");
		lblCitta.setBounds(682, 363, 60, 35);
		stileScritta(lblCitta);
		add(lblCitta);
		
		campoCitta = new JTextField();
		campoCitta.setColumns(10);
		campoCitta.setBounds(749, 363, 224, 35);
		stileCampo(campoCitta);
		add(campoCitta);
		
		JLabel lblNazione = new JLabel("nazione*");
		lblNazione.setBounds(655, 431, 87, 35);
		stileScritta(lblNazione);
		add(lblNazione);
		
		campoNazione = new JTextField();
		campoNazione.setColumns(10);
		campoNazione.setBounds(749, 431, 224, 35);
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
		JFormattedTextField campoData = new JFormattedTextField(maschera);
		campoData.setText("  /  /    ");
		campoData.setHorizontalAlignment(SwingConstants.CENTER);
		// Se l'utente lascia la data a metà ed esce dal campo, il testo resta com'è.
		// Senza questa riga Java lo cancellerebbe senza avvisare.
		campoData.setFocusLostBehavior(JFormattedTextField.PERSIST);
		campoData.setBounds(749, 240, 110, 35);
		stileCampo(campoData);
		add(campoData);
		
		JLabel lblRuolo = new JLabel("ruolo*");
		lblRuolo.setBounds(677, 498, 65, 35);
		stileScritta(lblRuolo);
		add(lblRuolo);
		
		JLabel lblICampiContrassegnati = new JLabel("i campi contrassegnati da * sono obbligatori.");
		lblICampiContrassegnati.setHorizontalAlignment(SwingConstants.CENTER);
		lblICampiContrassegnati.setBounds(303, 600, 578, 30);
		stileScritta(lblICampiContrassegnati);
		add(lblICampiContrassegnati);
		
		JComboBox comboBoxRuolo = new JComboBox();
		comboBoxRuolo.setModel(new DefaultComboBoxModel(new String[] {"", "cliente", "ristoratore"}));
		comboBoxRuolo.setBounds(749, 495, 224, 35);
		stileTendina(comboBoxRuolo);
		add(comboBoxRuolo);
		
		
		
	}
}