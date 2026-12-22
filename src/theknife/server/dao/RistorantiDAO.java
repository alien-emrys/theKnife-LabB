/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.server.dao;

import theknife.CriteriRicerca;
import theknife.Ristorante;
import theknife.server.DatabaseConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Legge e modifica nel database i ristoranti e i tipi di cucina.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class RistorantiDAO {
	/**
	 * Salva un nuovo ristorante con le sue cucine. Le query sono in una transazione: o si salva
	 * tutto o niente.
	 *
	 * @param ristorante il ristorante da salvare
	 * @return <code>true</code> se è stato salvato, <code>false</code> se esiste già o se il
	 *         proprietario non è registrato
	 * @throws SQLException se c'è un errore del database
	 */
	public static boolean aggiungiRistorante(Ristorante ristorante) throws SQLException {
		String sqlInserimento = """
				INSERT INTO RistorantiTheKnife (nome, nazione, citta, indirizzo,
				latitudine, longitudine, fascia, delivery, prenotazione_online, proprietario)
				VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
				RETURNING id
				""";
		String sqlCucine = """
				INSERT INTO Cucine (nome) VALUES (?) ON CONFLICT DO NOTHING
				""";
		String sqlCoppia = """
				INSERT INTO RistorantiCucine(ristorante, cucina) VALUES (?,?) ON CONFLICT DO NOTHING
				""";

		try (Connection connection = DatabaseConnection.getConnection()) {
			connection.setAutoCommit(false);
			try {
				int id;
				try (PreparedStatement ps = connection.prepareStatement(sqlInserimento)) {
					ps.setString(1, ristorante.getNome().toLowerCase());
					ps.setString(2, ristorante.getNazione().toLowerCase());
					ps.setString(3, ristorante.getCitta().toLowerCase());
					ps.setString(4, ristorante.getIndirizzo().toLowerCase());
					ps.setDouble(5, ristorante.getLatitudine());
					ps.setDouble(6, ristorante.getLongitudine());
					ps.setInt(7, ristorante.getFascia());
					ps.setBoolean(8, ristorante.isDelivery());
					ps.setBoolean(9, ristorante.isPrenotazioneOnline());
					ps.setString(10, ristorante.getProprietario());

					try (ResultSet rs = ps.executeQuery()) {
						rs.next();
						id = rs.getInt("id");
					}
				}
				for (String cucina : ristorante.getCucine()) {
					try (PreparedStatement ps = connection.prepareStatement(sqlCucine)) {
						ps.setString(1, cucina.toLowerCase());
						ps.executeUpdate();
					}
					try (PreparedStatement ps = connection.prepareStatement(sqlCoppia)) {
						ps.setInt(1, id);
						ps.setString(2, cucina.toLowerCase());
						ps.executeUpdate();
					}
				}
				connection.commit();
				return true;
			} catch (SQLException e) {
				connection.rollback();
				if("23505".equals(e.getSQLState()) || "23503".equals(e.getSQLState())) {
					return false;
				}
				throw e;
			}
		}
	}

	/**
	 * Elimina un ristorante, se appartiene al ristoratore indicato.
	 *
	 * @param idRistorante il codice del ristorante
	 * @param proprietario lo username del ristoratore
	 * @return <code>true</code> se è stato eliminato, <code>false</code> se non esiste o è di un
	 *         altro ristoratore
	 * @throws SQLException se c'è un errore del database
	 */
	public static boolean eliminaRistorante(int idRistorante, String proprietario) throws SQLException {
		String sql = "DELETE FROM RistorantiTheKnife WHERE id = ? AND proprietario = ?";

		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, idRistorante);
			statement.setString(2, proprietario);
			return statement.executeUpdate() == 1;
		}
	}

	/**
	 * Legge tutti i dati di un ristorante, con le cucine, la media delle stelle e il numero di
	 * recensioni.
	 *
	 * @param id il codice del ristorante
	 * @return il ristorante, oppure <code>null</code> se non esiste
	 * @throws SQLException se c'è un errore del database
	 */
	public static Ristorante visualizzaRistorante(int id) throws SQLException {
	    String sqlRistorante = """
	            SELECT r.*,
	                   COALESCE(AVG(rec.stelle), 0) AS media_stelle,
	                   COUNT(rec.stelle)            AS numero_recensioni
	            FROM RistorantiTheKnife r
	            LEFT JOIN Recensioni rec ON rec.ristorante = r.id
	            WHERE r.id = ?
	            GROUP BY r.id
	            """;

	    String sqlCucine = """
	            SELECT cucina
	            FROM RistorantiCucine
	            WHERE ristorante = ?
	            ORDER BY cucina
	            """;

	    try (Connection connection = DatabaseConnection.getConnection()) {
	        Ristorante ristorante = null;

	        try (PreparedStatement ps = connection.prepareStatement(sqlRistorante)) {
	            ps.setInt(1, id);
	            try (ResultSet rs = ps.executeQuery()) {
	                if (rs.next()) {
	                    ristorante = leggiRiga(rs);
	                    ristorante.setMediaStelle(rs.getDouble("media_stelle"));
	                    ristorante.setNumeroRecensioni(rs.getInt("numero_recensioni"));
	                }
	            }
	        }

	        if (ristorante == null) {
	            return null;
	        }

	        List<String> cucine = new ArrayList<>();
	        try (PreparedStatement ps = connection.prepareStatement(sqlCucine)) {
	            ps.setInt(1, id);
	            try (ResultSet rs = ps.executeQuery()) {
	                while (rs.next()) {
	                    cucine.add(rs.getString("cucina"));
	                }
	            }
	        }
	        ristorante.setCucine(cucine);

	        return ristorante;
	    }
	}

	/**
	 * Legge i ristoranti di un ristoratore, con la media delle stelle e il numero di recensioni.
	 *
	 * @param proprietario lo username del ristoratore
	 * @return la lista dei ristoranti in ordine alfabetico, vuota se non ce ne sono
	 * @throws SQLException se c'è un errore del database
	 */
	public static List<Ristorante> listaRistoranti(String proprietario) throws SQLException {
	    List<Ristorante> risultati = new ArrayList<>();

	    String sql = """
	            SELECT r.*,
	                   COALESCE(AVG(rec.stelle), 0) AS media_stelle,
	                   COUNT(rec.stelle)            AS numero_recensioni
	            FROM RistorantiTheKnife r
	            LEFT JOIN Recensioni rec ON rec.ristorante = r.id
	            WHERE r.proprietario = ?
	            GROUP BY r.id
	            ORDER BY r.nome
	            """;

	    try (Connection connection = DatabaseConnection.getConnection();
	         PreparedStatement ps = connection.prepareStatement(sql)) {
	        ps.setString(1, proprietario);

	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                Ristorante r = leggiRiga(rs);
	                r.setMediaStelle(rs.getDouble("media_stelle"));
	                r.setNumeroRecensioni(rs.getInt("numero_recensioni"));
	                risultati.add(r);
	            }
	        }
	    }
	    return risultati;
	}

	/**
	 * Cerca i ristoranti che rispettano i filtri scelti. La query viene composta aggiungendo solo
	 * le condizioni che servono.
	 *
	 * @param c i filtri della ricerca
	 * @return la lista dei ristoranti trovati, in ordine alfabetico
	 * @throws SQLException se c'è un errore del database
	 * @throws IllegalArgumentException se mancano la nazione o la città
	 */
	public static List<Ristorante> cercaRistorante(CriteriRicerca c) throws SQLException {
	    if (c.getNazione() == null || c.getNazione().isBlank() || c.getCitta() == null || c.getCitta().isBlank()) {
	        throw new IllegalArgumentException("La località è obbligatoria");
	    }
	    StringBuilder sql = new StringBuilder("""
	            SELECT r.*
	            FROM RistorantiTheKnife r
	            WHERE LOWER(r.nazione) = LOWER(?)
	            AND LOWER(r.citta) = LOWER(?)
	            """);

	    List<Object> parametri = new ArrayList<>();
	    parametri.add(c.getNazione().trim());
	    parametri.add(c.getCitta().trim());
	    if (c.getCucine() != null && !c.getCucine().isEmpty()) {
	        String segnaposto = String.join(", ", Collections.nCopies(c.getCucine().size(), "?"));
	        sql.append(" AND EXISTS (SELECT 1 FROM RistorantiCucine rc"
	                 + " WHERE rc.ristorante = r.id AND rc.cucina IN (" + segnaposto + "))");
	        for (String cucina : c.getCucine()) {
	            parametri.add(cucina.trim().toLowerCase());
	        }
	    }
	    if (c.getPrezzoMin() != null) {
	        sql.append(" AND r.fascia >= ?");
	        parametri.add(Ristorante.fasciaDaPrezzo(c.getPrezzoMin()));
	    }
	    if (c.getPrezzoMax() != null) {
	        sql.append(" AND r.fascia <= ?");
	        parametri.add(Ristorante.fasciaDaPrezzo(c.getPrezzoMax()));
	    }
	    if (c.isSoloDelivery()) {
	        sql.append(" AND r.delivery = TRUE");
	    }
	    if (c.isSoloPrenotazione()) {
	        sql.append(" AND r.prenotazione_online = TRUE");
	    }
	    if (c.getStelleMin() != null) {
	        sql.append(" AND (SELECT AVG(rec.stelle) FROM Recensioni rec"
	                 + " WHERE rec.ristorante = r.id) >= ?");
	        parametri.add(c.getStelleMin());
	    }
	    sql.append(" ORDER BY r.nome");
	    List<Ristorante> risultati = new ArrayList<>();
	    try (Connection connection = DatabaseConnection.getConnection();
	        PreparedStatement ps = connection.prepareStatement(sql.toString())) {
	        for (int i = 0; i < parametri.size(); i++) {
	            ps.setObject(i + 1, parametri.get(i));
	        }
	        try (ResultSet rs = ps.executeQuery()) {
	            while (rs.next()) {
	                risultati.add(leggiRiga(rs));
	            }
	        }
	    }
	    return risultati;
	}

	/**
	 * Cerca i ristoranti che si trovano in una città.
	 *
	 * @param nazione la nazione in cui cercare
	 * @param citta la città in cui cercare
	 * @return la lista dei ristoranti trovati, in ordine alfabetico
	 * @throws SQLException se c'è un errore del database
	 */
	public static List<Ristorante> cercaVicini(String nazione, String citta) throws SQLException {
	    CriteriRicerca c = new CriteriRicerca();
	    c.setNazione(nazione);
	    c.setCitta(citta);
	    return cercaRistorante(c);
	}

	/**
	 * Crea un ristorante con i dati della riga corrente di una query.
	 *
	 * @param result il risultato della query, già posizionato sulla riga da leggere
	 * @return il ristorante con i dati letti, senza le cucine
	 * @throws SQLException se la riga non si può leggere
	 */
	public static Ristorante leggiRiga(ResultSet result) throws SQLException {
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
		return r;
	}

	/**
	 * Legge tutti i tipi di cucina presenti nel database.
	 *
	 * @return i tipi di cucina in ordine alfabetico
	 * @throws SQLException se c'è un errore del database
	 */
	public static List<String> getCucine() throws SQLException {
	    List<String> cucine = new ArrayList<>();
	    String sql = "SELECT nome FROM Cucine ORDER BY nome";

	    try (Connection connection = DatabaseConnection.getConnection();
	         PreparedStatement ps = connection.prepareStatement(sql);
	         ResultSet rs = ps.executeQuery()) {
	        while (rs.next()) {
	            cucine.add(rs.getString("nome"));
	        }
	    }
	    return cucine;
	}
}
