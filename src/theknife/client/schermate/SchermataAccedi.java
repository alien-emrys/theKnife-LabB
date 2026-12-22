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
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.JTextField;
import javax.swing.JPasswordField;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.rmi.RemoteException;
import java.awt.event.ActionEvent;

/**
 * Schermata per entrare con username e password.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class SchermataAccedi extends PannelloStile {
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
	 * Crea la schermata con i campi e i pulsanti.
	 *
	 * @param finestra la finestra principale del programma
	 */
	public SchermataAccedi(FinestraPrincipale finestra) {
		setLayout(null);

		JLabel lblAccedi = new JLabel("EFFETTUA L'ACCESSO");
		lblAccedi.setBounds(384, 77, 418, 52);
		lblAccedi.setHorizontalAlignment(SwingConstants.CENTER);
		stileTitolo(lblAccedi,ARANCIONE);
		add(lblAccedi);

		JLabel lbluser = new JLabel("username");
		lbluser.setBounds(429, 306, 99, 35);
		stileScritta(lbluser);
		add(lbluser);

		username = new JTextField();
		username.setBounds(535, 306, 224, 35);
		username.setColumns(10);
		stileCampo(username);
		add(username);

		JLabel lblPassword = new JLabel("password");
		lblPassword.setBounds(429, 391, 99, 35);
		stileScritta(lblPassword);
		add(lblPassword);

		passwordField = new JPasswordField();
		passwordField.setBounds(535, 391, 224, 35);
		stileCampo(passwordField);
		add(passwordField);

		JLabel lblInserisci = new JLabel("inserisci le tue credenziali di accesso.");
		lblInserisci.setBounds(304, 176, 578, 30);
		lblInserisci.setHorizontalAlignment(SwingConstants.CENTER);
		stileScritta(lblInserisci);
		add(lblInserisci);

		JButton btnAnnulla = new JButton("TORNA INDIETRO");
		btnAnnulla.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.mostra(new MenuIniziale(finestra));
			}
		});
		btnAnnulla.setBounds(96, 642, 185, 43);
		stilePulsante(btnAnnulla,VERDE);
		add(btnAnnulla);

		JButton btnConferma = new JButton("CONFERMA");
		btnConferma.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				verifica(finestra);
			}
		});
		btnConferma.setBounds(895, 642, 185, 43);
		stilePulsante(btnConferma,ARANCIONE);
		add(btnConferma);
	}

	/**
	 * Chiede al server di controllare username e password. Se sono giusti salva l'utente nella
	 * finestra e apre il menu del suo ruolo.
	 *
	 * @param finestra la finestra principale del programma
	 */
	private void verifica(FinestraPrincipale finestra) {
		String testoUsername = username.getText().trim();
		String testoPassword = new String(passwordField.getPassword());

		if(testoUsername.isEmpty() || testoPassword.isEmpty()) {
			JOptionPane.showMessageDialog(finestra, "Compila tutti i campi.");
			return;
		}

		try {
			Utente utente = finestra.getServer().login(testoUsername, testoPassword);

			if(utente!=null) {
				messaggioBenvenuto(finestra, "ACCESSO", "Accesso completato!\nBentornato " + utente.getUsername() + "!");
				finestra.setUtente(utente);

				if(utente.getRuolo().equals("cliente"))
					finestra.mostra(new MenuCliente(finestra));
				else
					finestra.mostra(new MenuRistoratore(finestra));
			}else {
				JOptionPane.showMessageDialog(finestra, "Username o Password errati, riprova.");
			}
		} catch (RemoteException e) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
		}
	}
}
