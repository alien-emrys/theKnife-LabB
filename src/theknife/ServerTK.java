package theknife;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.sql.Connection;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

public class ServerTK {

	public static void main(String[] args) {

		// Le tre caselle del pop-up.
		// Host e utente partono già compilati con i valori più comuni.
		JTextField campoHost = new JTextField("localhost", 20);
		JTextField campoUtente = new JTextField("postgres", 20);
		JPasswordField campoPassword = new JPasswordField(20);
		Object[] contenuto = {
				"Host del database (per esempio localhost):", campoHost,
				"Utente di PostgreSQL:", campoUtente,
				"Password:", campoPassword };

		// Ripete il pop-up finché la connessione al database non riesce
		// oppure l'utente preme Annulla.
		while (true) {
			int scelta = JOptionPane.showConfirmDialog(null, contenuto, "SERVER THEKNIFE - ACCESSO AL DATABASE",
					JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);

			// Annulla o X: il server non parte.
			if (scelta != JOptionPane.OK_OPTION) {
				return;
			}

			// Se l'host è vuoto si usa localhost.
			String host = campoHost.getText().trim().toLowerCase();
			if (host.isEmpty()) {
				host = "localhost";
			}
			String utente = campoUtente.getText().trim();
			// La password senza trim: potrebbe contenere spazi.
			String password = new String(campoPassword.getPassword());

			// Prova a collegarsi al database con i dati inseriti.
			DatabaseConnection.configura(host, utente, password);
			try (Connection c = DatabaseConnection.getConnection()) {
				// Connessione riuscita: esce dal ciclo.
				break;
			} catch (SQLException e) {
				// Connessione fallita: avvisa e il ciclo riapre il pop-up con i dati già scritti.
				JOptionPane.showMessageDialog(null, "Connessione al database non riuscita:\n" + e.getMessage(),
						"Errore", JOptionPane.ERROR_MESSAGE);
			}
		}

		try {
			// Crea l'oggetto con i servizi e lo registra con il nome "TheKnife".
			TheKnifeServiceImpl servizio = new TheKnifeServiceImpl();
			Registry registry = LocateRegistry.createRegistry(TheKnifeService.PORTA);
			registry.rebind(TheKnifeService.NOME, servizio);
		} catch (RemoteException e) {
			JOptionPane.showMessageDialog(null, "Avvio del server non riuscito:\n" + e.getMessage(),
					"Errore", JOptionPane.ERROR_MESSAGE);
			return;
		}

		// Il server è acceso e risponde ai client mentre questo pop-up resta aperto.
		// Quando si preme "Spegni server" (o si chiude il pop-up) il programma termina.
		Object[] pulsanti = { "Spegni server" };
		JOptionPane.showOptionDialog(null,
				"Server avviato sulla porta " + TheKnifeService.PORTA + ".\nI client possono collegarsi.\n\nPer spegnere il server premi il pulsante.",
				"SERVER THEKNIFE", JOptionPane.DEFAULT_OPTION, JOptionPane.INFORMATION_MESSAGE,
				null, pulsanti, pulsanti[0]);
		System.exit(0);
	}
}
