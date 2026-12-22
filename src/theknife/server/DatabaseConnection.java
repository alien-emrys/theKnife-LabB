/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.server;

import java.sql.*;

/**
 * Crea le connessioni al database. I dati per collegarsi si impostano una volta sola, all'avvio del
 * server.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class DatabaseConnection {
	/**
	 * Indirizzo JDBC del database.
	 */
	private static String url;

	/**
	 * Nome utente di PostgreSQL.
	 */
	private static String utente;

	/**
	 * Password di PostgreSQL.
	 */
	private static String password;

	/**
	 * Costruttore privato: la classe ha solo metodi statici.
	 */
	private DatabaseConnection() { }

	/**
	 * Salva i dati per collegarsi al database <code>dbtk</code>.
	 *
	 * @param host il computer su cui si trova il database
	 * @param utente il nome utente di PostgreSQL
	 * @param password la password di PostgreSQL
	 */
	public static void configura(String host, String utente, String password) {
		 DatabaseConnection.url = "jdbc:postgresql://" + host + "/dbtk";
		 DatabaseConnection.utente = utente;
	     DatabaseConnection.password = password;
	}

	/**
	 * Apre una nuova connessione. Chi la chiede deve anche chiuderla.
	 *
	 * @return la connessione aperta
	 * @throws SQLException se il collegamento non riesce
	 */
	public static Connection getConnection() throws SQLException {
		return DriverManager.getConnection(url, utente, password);
	}
}
