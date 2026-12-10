package theknife;

import java.sql.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class RistorantiDAO {
	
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
	
	public static boolean eliminaRistorante(int idRistorante, String proprietario) throws SQLException {
		String sql = "DELETE FROM RistorantiTheKnife WHERE id = ? AND proprietario = ?";
		
		try (Connection connection = DatabaseConnection.getConnection()) {
			try (PreparedStatement statement = connection.prepareStatement(sql)) {
				statement.setInt(1, idRistorante);
				statement.setString(2, proprietario);
				return statement.executeUpdate() == 1;
			}
		} catch (SQLException e) {
			System.out.println("Errore durante l'eliminazione del ristorante: " + e.getMessage());
			return false;
		}
	}
	
/*
 * Riepilogo contentente tutti i dati di un singolo ristorante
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

	    // Una sola connessione per entrambe le query
	    try (Connection connection = DatabaseConnection.getConnection()) {

	        Ristorante ristorante = null;

	        // 1) Dati del ristorante + statistiche sulle recensioni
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

	        // Se l'id non esiste, inutile cercare le cucine
	        if (ristorante == null) {
	            return null;
	        }

	        // 2) Tipi di cucina (possono essere più di uno)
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
	
/*
 * Lista che mostra tutti i ristoranti del proprietario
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

	public static String riepilogoRistorante(int idRistorante, String proprietario) throws SQLException {

	    String sql = """
	            SELECT r.nome, r.indirizzo,
	               COALESCE(AVG(rec.stelle), 0) AS media_stelle,
	               COUNT(rec.stelle)            AS numero_recensioni
	        FROM RistorantiTheKnife r
	        LEFT JOIN Recensioni rec ON rec.ristorante = r.id
	        WHERE r.id = ? AND r.proprietario = ?
	        GROUP BY r.id
	        """;
	    
	    try (Connection connection = DatabaseConnection.getConnection()) {
	    	try (PreparedStatement statement = connection.prepareStatement(sql)) {
	    		
	    		statement.setInt(1, idRistorante);
	    		statement.setString(2, proprietario);

	    		try (ResultSet rs = statement.executeQuery()) {
	                if (rs.next()) {
	                    int numero = rs.getInt("numero_recensioni");
	                    String media = (numero == 0)
	                            ? "nessuna recensione"
	                            : String.format("%.1f", rs.getDouble("media_stelle"));

	                    return "Nome: " + rs.getString("nome") + "\n"
	                         + "Indirizzo: " + rs.getString("indirizzo") + "\n"
	                         + "Media stelle: " + media + "\n"
	                         + "Numero recensioni: " + numero;
	                }
	                return null;
	    		}
	    	}	
	    } catch (SQLException e) {
			System.out.println("Errore durante la lettura del riepilogo: " + e.getMessage());
			return null;		
	    }
	} 
	
	public static List<Ristorante> cercaRistorante(CriteriRicerca c) throws SQLException {
/*
 * Si esegue un controllo sulla correttezza del campo obbligatorio prima della connessione
 * così, in caso di errore, non si spreca una connessione.
 * Ho reso anche la Nazione obbligatoria perché possono esistere cittù dal nome uguale in nazioni diverse
 */
	    if (c.getNazione() == null || c.getNazione().isBlank() || c.getCitta() == null || c.getCitta().isBlank()) {
	        throw new IllegalArgumentException("La località è obbligatoria");
	    }
/*
 * Base della query di ricerca: questa non cambia mai, con append si concatenano
 * pezzi a questa stringa già esistente invece di crearne di nuove ogni volta
 * (diversa da String, che con "+" ne crea di nuove)
 * LOWER: ignora maiuscole e minuscole
 */
	    StringBuilder sql = new StringBuilder("""
	            SELECT r.*
	            FROM RistorantiTheKnife r
	            WHERE LOWER(r.nazione) = LOWER(?)
	            AND LOWER(r.citta) = LOWER(?)
	            """);
	    
	    List<Object> parametri = new ArrayList<>();
	    parametri.add(c.getNazione().trim());
	    parametri.add(c.getCitta().trim());
/*
 * Per filtrare le cucine: si applica solo se l'utente ha scelto almeno una cucina, altrimenti il blocco viene saltato
 */
	    if (c.getCucine() != null && !c.getCucine().isEmpty()) {
/*
 * Per creare la query con i punti interrogativi, in base a quante cucine da cercare sceglie l'utente
 * Collection.nCopies crea una lista con tanti "?" quante sono le cucine cercate
 * String.join unisce i "?" in un'unica stringa separandoli con la virgola
 */
	        String segnaposto = String.join(", ", Collections.nCopies(c.getCucine().size(), "?"));
/*
 * Questa istruzione aggiunge la query della tipologia di cucine alla precedente
 * SELECT 1 è una convenzione: non legge nessuna colonna e serve solo per indicare l'esistenza dei dati cercati,
 * non i dati veri e propri in se. Restituisce una riga con valore 1 per ogni ristorante trovato (ma non ci interessa)
 */
	        sql.append(" AND EXISTS (SELECT 1 FROM RistorantiCucine rc"
	                 + " WHERE rc.ristorante = r.id AND rc.cucina IN (" + segnaposto + "))");
/*
 * prende una cucina alla volta e le mette nella lista parametri
 */
	        for (String cucina : c.getCucine()) {
	            parametri.add(cucina.trim().toLowerCase());
	        }
	    }
/*
 * filtri sul prezzo, due controlli indipendenti.
 */
	    if (c.getPrezzoMin() != null) {
	        sql.append(" AND r.fascia >= ?");
	        parametri.add(Ristorante.fasciaDaPrezzo(c.getPrezzoMin()));
	    }
	    if (c.getPrezzoMax() != null) {
	        sql.append(" AND r.fascia <= ?");
	        parametri.add(Ristorante.fasciaDaPrezzo(c.getPrezzoMax()));
	    }
/*
 * filtri su delivery e prenotazione.
 * Se l'utente le seleziona, diventano true e mostrano i risultati con questi filtri.
 * - l'utente, da console, deve selezionatli con CriteriRicerca.setSoloDelivery(true)
 * Se l'utente non selezione nulla, di base sono false e mostrano tutti i risultati
 * - sono false di default nella classe CriteriRicerca
 */
	    if (c.isSoloDelivery()) {
	        sql.append(" AND r.delivery = TRUE");
	    }
	    if (c.isSoloPrenotazione()) {
	        sql.append(" AND r.prenotazione_online = TRUE");
	    }
/*
 * Filtro stelle: calcolare dalle recensioni (non eistono nella tabella dei ristoranti
 * Con un primo controllo si escludono i ristoranti che non hanno recensioni
 */
	    if (c.getStelleMin() != null) {
/*
 * Sottoquery, collegamento tra le due tabelle: rec.ristorante = r.id
 */
	        sql.append(" AND (SELECT AVG(rec.stelle) FROM Recensioni rec"
	                 + " WHERE rec.ristorante = r.id) >= ?");
	        parametri.add(c.getStelleMin());
	    }
/*
 * Ultimo passo: si indica che si volgiono mostrare in ordine alfabaetico i risultati
 */
	    sql.append(" ORDER BY r.nome");
/*
 * Esecuzione e lettura dei risultati
 */
	    List<Ristorante> risultati = new ArrayList<>();
	    try (Connection connection = DatabaseConnection.getConnection();
/*
 * sql.toString() trasforma la StringBuilder nella stringa finale
 */
	        PreparedStatement ps = connection.prepareStatement(sql.toString())) {
/*
 * Queste istruzioni collegano i "?" delle query agli elementi salvati nella lista parametri
 */
	        for (int i = 0; i < parametri.size(); i++) {
/*
 * Legge il valore alla posizione i della lista e
 * ps.setObjects lo inserisce nel "?" in posizione i + 1 
 * i + 1 per "?" perché nella JDBC le posizioni di "?" partono da 1
 */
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
	
	public static List<Ristorante> cercaVicini(String nazione, String citta) throws SQLException {
	    CriteriRicerca c = new CriteriRicerca();
	    c.setNazione(nazione);
	    c.setCitta(citta);
	    return cercaRistorante(c);
	}
	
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
	
	/*
	 * Elenco di tutti i tipi di cucina presenti nel database, in ordine alfabetico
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
