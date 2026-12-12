package theknife;

import java.sql.Connection;  //Importa la classe di interfaccia Connection

import java.sql.PreparedStatement;
//permette di preparare ed eseguire istruzioni SQL contenenti parametri variabili, rappresentati dal simbolo ?

import java.sql.ResultSet;  //rappresenta il risultato di una query SELECT

import java.sql.SQLException;  //eccezione che viene generata quando si verifica un errore durante un'operazione SQL

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Classe DAO per la gestione delle recensioni e delle
 * risposte dei ristoratori nel database PostgreSQL.
 */
public class RecensioniDAO {

    /**
     * Costruttore privato, i metodi sono statici,
     * questo impedisce di creare oggetti di tipo RecensioniDAO dall'esterno
     * così possiamo quindi richiamarli direttamente attraverso il nome della classe
     */
    private RecensioniDAO() {
    }


    /**
     * Restituisce le recensioni di un determinato ristorante.
     *
     * @param idRistorante identificativo del ristorante
     * @return lista delle recensioni del ristorante
     * @throws SQLException in caso di errore del database
     */
    public static List<Recensione> perRistorante(int idRistorante)
            //Eventuali errori SQL vengono propagati al chiamante
            throws SQLException {

        List<Recensione> recensioni = new ArrayList<>();   //lista per le recensioni

        String sql = "SELECT cliente, ristorante, stelle, testo, risposta "   //recuperiamo queste colonne
                   + "FROM recensioni "   //tabella recensioni
                   + "WHERE ristorante = ?";   //Filtra le recensioni, selezionando solamente quelle relative al ristorante richiesto

        //Richiamiamo il metodo getConnection(), utilizza DriverManager.getConnection() per aprire una connessione con PostgreSQL
        // la variabile c rappresenta la connessione appena aperta

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            //utilizziamo la connessione c per preparare la query SQL definita precedentemente
            //la variabile ps rappresenta la query parametrizzata pronta per essere utilizzata

            ps.setInt(1, idRistorante);

            //sostituisce il primo parametro ? della query con il valore di idRistorante, associandolo come dato di tipo intero

            //esecuzione della query
            //executeQuery() esegue la query SELECT sul database, memorizzando il risultato in rs

            try (ResultSet rs = ps.executeQuery()) {

                //next() sposta il cursore sulla riga successiva e restituisce true se esiste una riga da leggere,
                //false se non ci sono altre righe

                while (rs.next()) {

                    //Per ogni riga recuperata creiamo un nuovo oggetto della classe Recensione

                    Recensione recensione = new Recensione(
                            rs.getString("cliente"),     //String cliente
                            rs.getInt("ristorante"),     //int idRistorante, leggiamo l’ID dal database
                            null,                       //String nomeRistorante
                            rs.getInt("stelle"),         //int stelle
                            rs.getString("testo"),       //String testo
                            rs.getString("risposta")     //String risposta
                    );

                    recensioni.add(recensione);

                    //aggiunge l'oggetto appena creato alla lista
                }
            }
        }

        return recensioni;
    }


    /**
     * Restituisce tutte le recensioni scritte da un cliente,
     * includendo il nome del ristorante recensito.
     *
     * Il metodo restituisce una lista di recensioni e riceve come parametro lo username del cliente
     */
    public static List<Recensione> perCliente(String cliente)
            throws SQLException {

        List<Recensione> recensioni = new ArrayList<>();  //creiamo la lista vuota che conterrà i risultati

        if (cliente == null) {
            return recensioni;
        }

        String sql = "SELECT rec.cliente, rec.ristorante, "  //selezioniamo le colonne cliente e ristorante dalla tabella delle recensioni
                   + "ris.nome AS nome_ristorante, "        //selezioniamo la colonna nome dalla tabella dei ristoranti
                   + "rec.stelle, rec.testo, rec.risposta "
                   + "FROM recensioni rec "
                   + "JOIN ristorantitheknife ris "        //colleghiamo la tabella recensioni alla tabella ristorantitheknife
                   + "ON rec.ristorante = ris.id "
                   + "WHERE rec.cliente = ?";              //filtriamo il risultato, mantenendo solamente le recensioni del cliente richiesto

        //apriamo la connessione e prepariamo la query

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, cliente.toLowerCase(Locale.ROOT));

            //assegniamo al primo parametro ? lo username del cliente

            //eseguiamo la query SELECT e otteniamo il risultato

            try (ResultSet rs = ps.executeQuery()) {

                //scorriamo tutte le recensioni trovate

                while (rs.next()) {

                    //creiamo un oggetto Recensione valorizzando tutti e sei gli attributi

                    Recensione recensione = new Recensione(
                            rs.getString("cliente"),
                            rs.getInt("ristorante"),
                            rs.getString("nome_ristorante"),
                            rs.getInt("stelle"),
                            rs.getString("testo"),
                            rs.getString("risposta")
                    );

                    recensioni.add(recensione);

                    //aggiungiamo l'oggetto alla lista
                }
            }
        }

        return recensioni;
    }


    /**
     * Inserisce una recensione nel database.
     * Se il cliente ha gia recensito il ristorante,
     * l'inserimento viene rifiutato.
     */

    //il metodo riceve un oggetto Recensione contenente i dati da salvare

    public static boolean aggiungi(Recensione recensione)
            throws SQLException {

        //controlliamo che l'oggetto ricevuto esista

        if (recensione == null || recensione.getCliente() == null) {
            return false;
        }

        //recupera il numero di stelle, e controllo

        if (recensione.getStelle() < 1
                || recensione.getStelle() > 5) {
            return false;
        }

        //controlliamo che, se il testo non è null, non superi i 250 caratteri

        if (recensione.getTesto() != null
                && recensione.getTesto().length() > 250) {
            return false;
        }

        String sql = "INSERT INTO recensioni "             //vogliamo inserire una riga nella tabella recensioni
                   + "(cliente, ristorante, stelle, testo) "  //indichiamo le colonne nelle quali inserire i dati
                   + "SELECT username, ?, ?, ? "           // ? = ristorante, ? = stelle, ? = testo
                   + "FROM utenti "                       //recuperiamo lo username dalla tabella utenti
                   + "WHERE username = ? AND ruolo = 'cliente' "

                   //selezioniamo l'utente che possiede lo username richiesto e il ruolo cliente

                   + "ON CONFLICT (cliente, ristorante) DO NOTHING";

                   //non possono esistere due recensioni con la stessa combinazione di cliente e ristorante

        //apriamo la connessione e prepariamo l'istruzione SQL

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, recensione.getIdRistorante());    //impostiamo il primo parametro con l'ID del ristorante

            ps.setInt(2, recensione.getStelle());          //impostiamo il secondo parametro con il numero di stelle

            ps.setString(3, recensione.getTesto());        //impostiamo il terzo parametro con il testo della recensione

            ps.setString(4, recensione.getCliente().toLowerCase(Locale.ROOT));  //impostiamo il quarto parametro con lo username del cliente

            return ps.executeUpdate() > 0;

            //se viene inserita una recensione, executeUpdate() restituisce 1
            //se non viene interessata alcuna riga, restituisce 0

        } catch (SQLException e) {

            if ("23503".equals(e.getSQLState())) {
                return false;
            }

            throw e;
        }
    }
    
    
    
    /**
     * Modifica il testo e il numero di stelle di una recensione già esistente
     * Se il contenuto della recensione viene modificato,
     * l'eventuale risposta del ristoratore viene eliminata.
     */
    public static boolean modifica(Recensione recensione)
            throws SQLException {

        //controlliamo che l'oggetto ricevuto esista
        if (recensione == null || recensione.getCliente() == null) {
            return false;
        }

        //controlliamo che il numero di stelle sia compreso tra 1 e 5
        if (recensione.getStelle() < 1
                || recensione.getStelle() > 5) {
            return false;
        }

        //controlliamo che il testo non è null, non superi i 250 caratteri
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

        //apriamo la connessione e prepariamo la query
        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, recensione.getStelle());
            ps.setString(2, recensione.getTesto());

            //confrontiamo i nuovi valori con quelli già presenti nel database
            ps.setInt(3, recensione.getStelle());
            ps.setString(4, recensione.getTesto());

            ps.setString(5, recensione.getCliente().toLowerCase(Locale.ROOT));
            ps.setInt(6, recensione.getIdRistorante());

            return ps.executeUpdate() > 0;
            //se la recensione esiste, viene aggiornata e restituiamo true
            //se non esiste, nessuna riga viene aggiornata e restituiamo false
        }
    }


    /**
     * Elimina la recensione di un cliente relativa
     * a un determinato ristorante.
     */
    public static boolean elimina(String cliente, int idRistorante)

            //cliente identifica l'autore della recensione, mentre idRistorante identifica il ristorante recensito

            throws SQLException {

        if (cliente == null) {
            return false;
        }

        String sql = "DELETE FROM recensioni "             //vogliamo eliminare righe dalla tabella recensioni
                   + "WHERE cliente = ? AND ristorante = ?";  //specifica esattamente quale recensione eliminare

        //apriamo la connessione e prepariamo la query

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, cliente.toLowerCase(Locale.ROOT));  //assegniamo al primo parametro lo username del cliente

            ps.setInt(2, idRistorante);  //assegniamo al secondo parametro l'ID del ristorante

            return ps.executeUpdate() > 0;

            //se la recensione esiste, viene eliminata e il metodo restituisce true
            //se non esiste, nessuna riga viene eliminata e il metodo restituisce false
        }
    }


    /**
     * Inserisce la risposta del ristoratore a una recensione.
     * Verifica che il ristorante appartenga al ristoratore
     * e che non sia gia presente una risposta.
     */
    public static boolean rispondi(String proprietario,
                                   String cliente,
                                   int idRistorante,
                                   String testo)
            throws SQLException {

        if (proprietario == null || cliente == null) {
            return false;
        }

        //controlliamo che il testo non sia assente
        //trim() rimuove gli spazi e alcuni caratteri di controllo all'inizio e alla fine della stringa,
        //isEmpty() verifica se la stringa risultante è vuota
        //verifica che il testo non superi il limite previsto dalla colonna risposta

        if (testo == null || testo.trim().isEmpty()
                || testo.length() > 250) {
            return false;
        }

        String sql = "UPDATE recensioni rec "               //vogliamo modificare una riga già esistente nella tabella recensioni
                   + "SET risposta = ? "                   //vogliamo modificare solamente la colonna risposta
                   + "FROM ristorantitheknife ris "
                   + "JOIN utenti u ON ris.proprietario = u.username "  //colleghiamo la tabella dei ristoranti alla tabella degli utenti
                   + "WHERE rec.ristorante = ris.id "      //colleghiamo la recensione al ristorante a cui appartiene
                   + "AND rec.cliente = ? "                //selezioniamo la recensione scritta dal cliente indicato
                   + "AND rec.ristorante = ? "             //selezioniamo il ristorante specificato
                   + "AND ris.proprietario = ? "
                   + "AND u.ruolo = 'ristoratore' "
                   + "AND rec.risposta IS NULL";

        //apriamo la connessione e prepariamo la query parametrizzata

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, testo);  //assegniamo il testo della risposta al primo punto interrogativo

            ps.setString(2, cliente.toLowerCase(Locale.ROOT));  //assegniamo lo username dell'autore della recensione

            ps.setInt(3, idRistorante);  //assegniamo l'ID del ristorante

            ps.setString(4, proprietario.toLowerCase(Locale.ROOT));  //assegniamo lo username del ristoratore che vuole rispondere

            return ps.executeUpdate() > 0;

            //se tutte le condizioni sono soddisfatte, viene aggiornata una riga e il metodo restituisce true
            //se anche una sola condizione non è soddisfatta, non viene aggiornata alcuna riga e restituiamo false
        }
    }


    /**
     * Modifica il testo di una risposta già data dal ristoratore.
     * Verifica che il ristorante appartenga al ristoratore
     * e che la risposta esista già.
     */
    public static boolean modificaRisposta(String proprietario,
                                           String cliente,
                                           int idRistorante,
                                           String testo)
            throws SQLException {

        if (proprietario == null || cliente == null) {
            return false;
        }

        //il testo della risposta è obbligatorio e ha al massimo 250 caratteri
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
                   + "AND rec.risposta IS NOT NULL";   //si modifica solo una risposta che esiste già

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
     * Elimina la risposta del ristoratore senza eliminare la recensione del cliente.
     * Verifica che il ristorante appartenga al ristoratore.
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
                   + "JOIN utenti u ON ris.proprietario = u.username "  //colleghiamo il proprietario al corrispondente utente
                   + "WHERE rec.ristorante = ris.id "
                   + "AND rec.cliente = ? "
                   + "AND rec.ristorante = ? "
                   + "AND ris.proprietario = ? "
                   + "AND u.ruolo = 'ristoratore' "
                   + "AND rec.risposta IS NOT NULL";

        //apriamo la connessione e prepariamo la query

        try (Connection c = DatabaseConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, cliente.toLowerCase(Locale.ROOT));  //impostiamo lo username del cliente

            ps.setInt(2, idRistorante);  //impostiamo l'ID del ristorante

            ps.setString(3, proprietario.toLowerCase(Locale.ROOT));  //impostiamo lo username del proprietario

            return ps.executeUpdate() > 0;

            //eseguiamo l'aggiornamento e restituiamo true se la risposta è stata eliminata
        }
    }
}