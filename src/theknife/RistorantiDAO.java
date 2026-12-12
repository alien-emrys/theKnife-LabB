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

		try (Connection connection = DatabaseConnection.getConnection();
				PreparedStatement statement = connection.prepareStatement(sql)) {
			statement.setInt(1, idRistorante);
			statement.setString(2, proprietario);
			return statement.executeUpdate() == 1;
		}
	}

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
