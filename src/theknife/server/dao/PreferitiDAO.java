/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.server.dao;

import theknife.Ristorante;
import theknife.server.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Legge e modifica nel database le liste dei ristoranti preferiti.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class PreferitiDAO {
	/**
	 * Aggiunge un ristorante ai preferiti di un cliente.
	 *
	 * @param cliente lo username del cliente
	 * @param idRistorante il codice del ristorante
	 * @return <code>true</code> se è stato aggiunto, <code>false</code> se c'era già o se il
	 *         ristorante non esiste
	 * @throws SQLException se c'è un errore del database
	 */
	public static boolean aggiungi(String cliente, int idRistorante) throws SQLException {
		String query = "INSERT INTO Preferiti(cliente,ristorante) VALUES (?,?) ";
		try(Connection c = DatabaseConnection.getConnection();
				PreparedStatement p = c.prepareStatement(query)){
			p.setString(1, cliente.toLowerCase());
			p.setInt(2, idRistorante);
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
	 * Toglie un ristorante dai preferiti di un cliente.
	 *
	 * @param cliente lo username del cliente
	 * @param idRistorante il codice del ristorante
	 * @return <code>true</code> se è stato tolto, <code>false</code> se non era tra i preferiti
	 * @throws SQLException se c'è un errore del database
	 */
	public static boolean rimuovi(String cliente, int idRistorante) throws SQLException {
			String query = "DELETE FROM Preferiti WHERE cliente = ? AND ristorante = ?";
			try(Connection c = DatabaseConnection.getConnection();
					PreparedStatement p = c.prepareStatement(query)){
				p.setString(1, cliente.toLowerCase());
				p.setInt(2, idRistorante);
				int righe = p.executeUpdate();
				return righe>0;
			}
	}

	/**
	 * Legge i ristoranti preferiti di un cliente, in ordine alfabetico.
	 *
	 * @param cliente lo username del cliente
	 * @return la lista dei preferiti, vuota se non ce ne sono
	 * @throws SQLException se c'è un errore del database
	 */
	public static List<Ristorante> visualizza(String cliente) throws SQLException {
		String query = "SELECT r.* FROM Preferiti p JOIN RistorantiTheKnife r "
			+"ON r.id = p.ristorante WHERE p.cliente = ? ORDER BY r.nome";
		List<Ristorante> lista = new ArrayList<>();

		try(Connection c = DatabaseConnection.getConnection();
				PreparedStatement p = c.prepareStatement(query)){
			p.setString(1, cliente.toLowerCase());

			try(ResultSet result = p.executeQuery()){
				while(result.next()) {
					Ristorante r = new Ristorante();
					r.setId(result.getInt("id"));
					r.setNome(result.getString("nome"));
					r.setNazione(result.getString("nazione"));
					r.setCitta(result.getString("citta"));
					r.setIndirizzo(result.getString("indirizzo"));
					r.setLatitudine(result.getDouble("latitudine"));
					r.setLongitudine(result.getDouble("longitudine"));
					r.setFascia(result.getInt("fascia"));
					r.setDelivery(result.getBoolean("delivery"));
					r.setPrenotazioneOnline(result.getBoolean("prenotazione_online"));
					r.setProprietario(result.getString("proprietario"));
					lista.add(r);
				}
			}
		}
		return lista;
	}
}
