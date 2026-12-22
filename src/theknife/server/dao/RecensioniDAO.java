/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.server.dao;

import theknife.Recensione;
import theknife.server.DatabaseConnection;
import java.sql.Connection;

import java.sql.PreparedStatement;

import java.sql.ResultSet;

import java.sql.SQLException;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Legge e modifica nel database le recensioni dei clienti e le risposte dei ristoratori.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class RecensioniDAO {
    /**
     * Costruttore privato: la classe ha solo metodi statici.
     */
    private RecensioniDAO() {
    }

    /**
     * Legge tutte le recensioni di un ristorante.
     *
     * @param idRistorante il codice del ristorante
     * @return la lista delle recensioni, vuota se non ce ne sono
     * @throws SQLException se c'è un errore del database
     */
    public static List<Recensione> perRistorante(int idRistorante)
            throws SQLException {
        List<Recensione> recensioni = new ArrayList<>();

        String sql = "SELECT cliente, ristorante, stelle, testo, risposta "
                   + "FROM recensioni "
                   + "WHERE ristorante = ?";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, idRistorante);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Recensione recensione = new Recensione(
                            rs.getString("cliente"),
                            rs.getInt("ristorante"),
                            null,
                            rs.getInt("stelle"),
                            rs.getString("testo"),
                            rs.getString("risposta")
                    );

                    recensioni.add(recensione);
                }
            }
        }

        return recensioni;
    }

    /**
     * Legge tutte le recensioni scritte da un cliente, con il nome dei ristoranti.
     *
     * @param cliente lo username del cliente
     * @return la lista delle recensioni, vuota se non ce ne sono
     * @throws SQLException se c'è un errore del database
     */
    public static List<Recensione> perCliente(String cliente)
            throws SQLException {
        List<Recensione> recensioni = new ArrayList<>();

        if (cliente == null) {
            return recensioni;
        }

        String sql = "SELECT rec.cliente, rec.ristorante, "
                   + "ris.nome AS nome_ristorante, "
                   + "rec.stelle, rec.testo, rec.risposta "
                   + "FROM recensioni rec "
                   + "JOIN ristorantitheknife ris "
                   + "ON rec.ristorante = ris.id "
                   + "WHERE rec.cliente = ?";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, cliente.toLowerCase(Locale.ROOT));

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Recensione recensione = new Recensione(
                            rs.getString("cliente"),
                            rs.getInt("ristorante"),
                            rs.getString("nome_ristorante"),
                            rs.getInt("stelle"),
                            rs.getString("testo"),
                            rs.getString("risposta")
                    );

                    recensioni.add(recensione);
                }
            }
        }

        return recensioni;
    }

    /**
     * Salva una nuova recensione. L'autore deve essere un cliente e può recensire ogni ristorante
     * una volta sola.
     *
     * @param recensione la recensione da salvare
     * @return <code>true</code> se è stata salvata, <code>false</code> se i dati non vanno bene o
     *         se esiste già
     * @throws SQLException se c'è un errore del database
     */
    public static boolean aggiungi(Recensione recensione)
            throws SQLException {
        if (recensione == null || recensione.getCliente() == null) {
            return false;
        }

        if (recensione.getStelle() < 1
                || recensione.getStelle() > 5) {
            return false;
        }

        if (recensione.getTesto() != null
                && recensione.getTesto().length() > 250) {
            return false;
        }

        String sql = "INSERT INTO recensioni "
                   + "(cliente, ristorante, stelle, testo) "
                   + "SELECT username, ?, ?, ? "
                   + "FROM utenti "
                   + "WHERE username = ? AND ruolo = 'cliente' "

                   + "ON CONFLICT (cliente, ristorante) DO NOTHING";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, recensione.getIdRistorante());

            ps.setInt(2, recensione.getStelle());

            ps.setString(3, recensione.getTesto());

            ps.setString(4, recensione.getCliente().toLowerCase(Locale.ROOT));

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            if ("23503".equals(e.getSQLState())) {
                return false;
            }

            throw e;
        }
    }

    /**
     * Cambia le stelle e il testo di una recensione. Se uno dei due è diverso da prima, la risposta
     * del ristoratore viene cancellata.
     *
     * @param recensione la recensione con i nuovi dati
     * @return <code>true</code> se è stata modificata, <code>false</code> se i dati non vanno bene
     *         o se non esiste
     * @throws SQLException se c'è un errore del database
     */
    public static boolean modifica(Recensione recensione)
            throws SQLException {
        if (recensione == null || recensione.getCliente() == null) {
            return false;
        }

        if (recensione.getStelle() < 1
                || recensione.getStelle() > 5) {
            return false;
        }

        if (recensione.getTesto() != null
                && recensione.getTesto().length() > 250) {
            return false;
        }

        String sql = "UPDATE recensioni "
                   + "SET stelle = ?, testo = ?, "
                   + "risposta = CASE "
                   + "WHEN stelle IS DISTINCT FROM ? "
                   + "OR testo IS DISTINCT FROM ? "
                   + "THEN NULL ELSE risposta END "
                   + "WHERE cliente = ? AND ristorante = ?";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, recensione.getStelle());
            ps.setString(2, recensione.getTesto());

            ps.setInt(3, recensione.getStelle());
            ps.setString(4, recensione.getTesto());

            ps.setString(5, recensione.getCliente().toLowerCase(Locale.ROOT));
            ps.setInt(6, recensione.getIdRistorante());

            return ps.executeUpdate() > 0;
        }
    }

    /**
     * Elimina una recensione, insieme alla sua eventuale risposta.
     *
     * @param cliente lo username del cliente
     * @param idRistorante il codice del ristorante
     * @return <code>true</code> se è stata eliminata, <code>false</code> se non esiste
     * @throws SQLException se c'è un errore del database
     */
    public static boolean elimina(String cliente, int idRistorante)

            throws SQLException {
        if (cliente == null) {
            return false;
        }

        String sql = "DELETE FROM recensioni "
                   + "WHERE cliente = ? AND ristorante = ?";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, cliente.toLowerCase(Locale.ROOT));

            ps.setInt(2, idRistorante);

            return ps.executeUpdate() > 0;
        }
    }

    /**
     * Salva la risposta a una recensione. Può rispondere solo il proprietario del ristorante, e
     * solo se non ha già risposto.
     *
     * @param proprietario lo username del ristoratore
     * @param cliente lo username del cliente
     * @param idRistorante il codice del ristorante
     * @param testo il testo della risposta, da 1 a 250 caratteri
     * @return <code>true</code> se la risposta è stata salvata, <code>false</code> altrimenti
     * @throws SQLException se c'è un errore del database
     */
    public static boolean rispondi(String proprietario,
                                   String cliente,
                                   int idRistorante,
                                   String testo)
            throws SQLException {
        if (proprietario == null || cliente == null) {
            return false;
        }

        if (testo == null || testo.trim().isEmpty()
                || testo.length() > 250) {
            return false;
        }

        String sql = "UPDATE recensioni rec "
                   + "SET risposta = ? "
                   + "FROM ristorantitheknife ris "
                   + "JOIN utenti u ON ris.proprietario = u.username "
                   + "WHERE rec.ristorante = ris.id "
                   + "AND rec.cliente = ? "
                   + "AND rec.ristorante = ? "
                   + "AND ris.proprietario = ? "
                   + "AND u.ruolo = 'ristoratore' "
                   + "AND rec.risposta IS NULL";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, testo);

            ps.setString(2, cliente.toLowerCase(Locale.ROOT));

            ps.setInt(3, idRistorante);

            ps.setString(4, proprietario.toLowerCase(Locale.ROOT));

            return ps.executeUpdate() > 0;
        }
    }

    /**
     * Cambia il testo di una risposta già data dal proprietario del ristorante.
     *
     * @param proprietario lo username del ristoratore
     * @param cliente lo username del cliente
     * @param idRistorante il codice del ristorante
     * @param testo il nuovo testo della risposta, da 1 a 250 caratteri
     * @return <code>true</code> se la risposta è stata modificata, <code>false</code> altrimenti
     * @throws SQLException se c'è un errore del database
     */
    public static boolean modificaRisposta(String proprietario,
                                           String cliente,
                                           int idRistorante,
                                           String testo)
            throws SQLException {
        if (proprietario == null || cliente == null) {
            return false;
        }

        if (testo == null || testo.trim().isEmpty()
                || testo.length() > 250) {
            return false;
        }

        String sql = "UPDATE recensioni rec "
                   + "SET risposta = ? "
                   + "FROM ristorantitheknife ris "
                   + "JOIN utenti u ON ris.proprietario = u.username "
                   + "WHERE rec.ristorante = ris.id "
                   + "AND rec.cliente = ? "
                   + "AND rec.ristorante = ? "
                   + "AND ris.proprietario = ? "
                   + "AND u.ruolo = 'ristoratore' "
                   + "AND rec.risposta IS NOT NULL";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, testo);
            ps.setString(2, cliente.toLowerCase(Locale.ROOT));
            ps.setInt(3, idRistorante);
            ps.setString(4, proprietario.toLowerCase(Locale.ROOT));

            return ps.executeUpdate() > 0;
        }
    }

    /**
     * Elimina la risposta del proprietario e lascia la recensione del cliente.
     *
     * @param proprietario lo username del ristoratore
     * @param cliente lo username del cliente
     * @param idRistorante il codice del ristorante
     * @return <code>true</code> se la risposta è stata eliminata, <code>false</code> altrimenti
     * @throws SQLException se c'è un errore del database
     */
    public static boolean eliminaRisposta(String proprietario,
                                          String cliente,
                                          int idRistorante)
            throws SQLException {
        if (proprietario == null || cliente == null) {
            return false;
        }

        String sql = "UPDATE recensioni rec "
                   + "SET risposta = NULL "
                   + "FROM ristorantitheknife ris "
                   + "JOIN utenti u ON ris.proprietario = u.username "
                   + "WHERE rec.ristorante = ris.id "
                   + "AND rec.cliente = ? "
                   + "AND rec.ristorante = ? "
                   + "AND ris.proprietario = ? "
                   + "AND u.ruolo = 'ristoratore' "
                   + "AND rec.risposta IS NOT NULL";

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, cliente.toLowerCase(Locale.ROOT));

            ps.setInt(2, idRistorante);

            ps.setString(3, proprietario.toLowerCase(Locale.ROOT));

            return ps.executeUpdate() > 0;
        }
    }
}
