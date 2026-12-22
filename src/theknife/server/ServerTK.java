/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.server;

import theknife.TheKnifeService;
import theknife.Utente;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

/**
 * Avvia il server: si collega al database e rende disponibili i servizi ai client.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class ServerTK {
	/**
	 * Chiede i dati per collegarsi al database finché non sono giusti, poi registra i servizi e
	 * resta acceso fino a quando si preme il pulsante per spegnerlo.
	 *
	 * @param args non usati
	 */
	public static void main(String[] args) {
		JTextField campoHost = new JTextField("localhost", 20);
		JTextField campoUtente = new JTextField("postgres", 20);
		JPasswordField campoPassword = new JPasswordField(20);
		Object[] contenuto = {
				"Host del database (per esempio localhost):", campoHost,
				"Utente di PostgreSQL:", campoUtente,
				"Password:", campoPassword };

		while (true) {
			int scelta = JOptionPane.showConfirmDialog(null, contenuto, "SERVER THEKNIFE - ACCESSO AL DATABASE",
					JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);

			if (scelta != JOptionPane.OK_OPTION) {
				return;
			}

			String host = campoHost.getText().trim().toLowerCase();
			if (host.isEmpty()) {
				host = "localhost";
			}
			String utente = campoUtente.getText().trim();
			String password = new String(campoPassword.getPassword());

			DatabaseConnection.configura(host, utente, password);
			try (Connection c = DatabaseConnection.getConnection()) {
				break;
			} catch (SQLException e) {
				JOptionPane.showMessageDialog(null, "Connessione al database non riuscita:\n" + e.getMessage(),
						"Errore", JOptionPane.ERROR_MESSAGE);
			}
		}

		try {
			TheKnifeServiceImpl servizio = new TheKnifeServiceImpl();
			Registry registry = LocateRegistry.createRegistry(TheKnifeService.PORTA);
			registry.rebind(TheKnifeService.NOME, servizio);
		} catch (RemoteException e) {
			JOptionPane.showMessageDialog(null, "Avvio del server non riuscito:\n" + e.getMessage(),
					"Errore", JOptionPane.ERROR_MESSAGE);
			return;
		}

		Object[] pulsanti = { "Spegni server" };
		JOptionPane.showOptionDialog(null,
				"Server avviato sulla porta " + TheKnifeService.PORTA + ".\nI client possono collegarsi.\n\nPer spegnere il server premi il pulsante.",
				"SERVER THEKNIFE", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
				null, pulsanti, pulsanti[0]);
		System.exit(0);
	}
}
