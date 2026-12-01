package theknife;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class SchermataRegistrazione extends PannelloStile {
	private JTextField username;
	private JPasswordField passwordField;
	private JPasswordField passwordField_1;
	private JTextField nome;
	private JTextField cognome;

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
		lblRegistrazione.setBounds(457, 60, 269, 52);
		stileTitolo(lblRegistrazione);
		add(lblRegistrazione);
		
		username = new JTextField();
		username.setBounds(311, 225, 224, 35);
		stileCampo(username);
		add(username);
		username.setColumns(10);
		
		JLabel lbluser = new JLabel("username");
		lbluser.setBounds(217, 225, 87, 35);
		stileScritta(lbluser);
		add(lbluser);
		
		JLabel lblPassword = new JLabel("password");
		lblPassword.setBounds(217, 285, 87, 35);
		stileScritta(lblPassword);
		add(lblPassword);
		
		passwordField = new JPasswordField();
		passwordField.setBounds(311, 285, 224, 35);
		stileCampo(passwordField);
		add(passwordField);
		
		JLabel lblInserimento = new JLabel("Inserisci i tuoi dati nei campi sottostanti");
		lblInserimento.setHorizontalAlignment(SwingConstants.CENTER);
		lblInserimento.setBounds(294, 147, 595, 30);
		stileScritta(lblInserimento);
		add(lblInserimento);
		
		passwordField_1 = new JPasswordField();
		passwordField_1.setBounds(311, 348, 224, 35);
		stileCampo(passwordField_1);
		add(passwordField_1);
		
		JLabel lblReinserireLaPassword = new JLabel("reinserire la password");
		stileScritta(lblReinserireLaPassword);
		lblReinserireLaPassword.setBounds(112, 348, 193, 35);
		add(lblReinserireLaPassword);
		
		JLabel lblNome = new JLabel("nome");
		lblNome.setBounds(245, 416, 60, 35);
		stileScritta(lblNome);
		add(lblNome);
		
		nome = new JTextField();
		nome.setColumns(10);
		nome.setBounds(311, 416, 224, 35);
		stileCampo(nome);
		add(nome);
		
		JLabel lblCognome = new JLabel("cognome");
		lblCognome.setBounds(217, 483, 87, 35);
		stileScritta(lblCognome);
		add(lblCognome);
		
		cognome = new JTextField();
		cognome.setColumns(10);
		cognome.setBounds(311, 483, 224, 35);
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
		
	}
}