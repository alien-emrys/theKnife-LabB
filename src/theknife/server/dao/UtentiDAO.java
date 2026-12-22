/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.server.dao;

import theknife.Utente;
import theknife.server.CifraPassword;
import theknife.server.DatabaseConnection;
import java.sql.*;

import java.time.LocalDate;

/**
 * Legge e modifica nel database gli utenti registrati.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class UtentiDAO {
	/**
	 * Salva un nuovo utente. La password viene cifrata e i testi sono portati in minuscolo.
	 *
	 * @param username lo username scelto
	 * @param nome il nome
	 * @param cognome il cognome
	 * @param password la password scelta, di massimo 10 caratteri
	 * @param dataNascita la data di nascita, oppure <code>null</code>
	 * @param indirizzo l'indirizzo del domicilio
	 * @param citta la città del domicilio
	 * @param ruolo "cliente" oppure "ristoratore"
	 * @param nazione la nazione del domicilio
	 * @return <code>true</code> se l'utente è stato salvato, <code>false</code> se lo username
	 *         esiste già o la password è troppo lunga
	 * @throws SQLException se c'è un errore del database
	 */
	public static boolean registrazione(String username,String nome,String cognome,String password,LocalDate dataNascita,
			String indirizzo,String citta,String ruolo,String nazione) throws SQLException{
		if (password == null || password.length() > 10) {
			return false;
		}

		String query = "INSERT INTO Utenti (username,nome,cognome,password,data_nascita,indirizzo,citta,ruolo,nazione) "
				+ "VALUES (?,?,?,?,?,?,?,?,?)";

		try(Connection c = DatabaseConnection.getConnection();
				PreparedStatement p = c.prepareStatement(query)){
			p.setString(1, username.toLowerCase());
			p.setString(2, nome.toLowerCase());
			p.setString(3, cognome.toLowerCase());
			p.setString(4, CifraPassword.cifra(password));
			p.setObject(5, dataNascita);
			p.setString(6, indirizzo.toLowerCase());
			p.setString(7, citta.toLowerCase());
			p.setString(8, ruolo.toLowerCase());
			p.setString(9, nazione.toLowerCase());

			p.executeUpdate();
			return true;
		}catch(SQLException e) {
			if("23505".equals(e.getSQLState()) || "23503".equals(e.getSQLState())) {
				return false;
			}

				throw e;
		}
	}

	/**
	 * Cerca l'utente con lo username e la password indicati.
	 *
	 * @param username lo username dell'utente
	 * @param password la password, non ancora cifrata
	 * @return i dati dell'utente, oppure <code>null</code> se username o password sono sbagliati
	 * @throws SQLException se c'è un errore del database
	 */
	public static Utente login(String username,String password) throws SQLException{
		String query = "SELECT * FROM Utenti WHERE username = ? AND password = ?";

		try (Connection c = DatabaseConnection.getConnection();
				PreparedStatement p = c.prepareStatement(query)){
			p.setString(1, username.toLowerCase());
			p.setString(2, CifraPassword.cifra(password));

			try(ResultSet r = p.executeQuery()) {
				if(r.next()) {
					Utente utente = new Utente();
					utente.setUsername(r.getString("username"));
					utente.setNome(r.getString("nome"));
					utente.setCognome(r.getString("cognome"));
					utente.setDataNascita(r.getObject("data_nascita",LocalDate.class));
					utente.setIndirizzo(r.getString("indirizzo"));
					utente.setCitta(r.getString("citta"));
					utente.setRuolo(r.getString("ruolo"));
					utente.setNazione(r.getString("nazione"));

					return utente;
				}
					return null;
			}
		}
	}

	/**
	 * Elimina un utente. I dati collegati vengono eliminati a cascata dal database.
	 *
	 * @param username lo username dell'utente
	 * @return <code>true</code> se l'utente è stato eliminato, <code>false</code> se non esiste
	 * @throws SQLException se c'è un errore del database
	 */
	public static boolean eliminaAccount(String username) throws SQLException{
		String query = "DELETE FROM Utenti WHERE username = ?";
		try(Connection c = DatabaseConnection.getConnection();
				PreparedStatement p = c.prepareStatement(query)){
			p.setString(1, username.toLowerCase());
			int righe = p.executeUpdate();
			return righe>0;
		}
	}
}
