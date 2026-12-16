/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

/**
 * Elenco dei servizi che il server offre ai client. I metodi si chiamano a distanza tramite RMI,
 * quindi possono tutti lanciare una <code>RemoteException</code>.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public interface TheKnifeService extends Remote {
    /**
     * Porta usata dal registro RMI.
     */
    int PORTA = 1099;

    /**
     * Nome con cui il server è registrato.
     */
    String NOME = "TheKnife";

    /**
     * Registra un nuovo utente.
     *
     * @param utente i dati dell'utente
     * @param password la password scelta, non ancora cifrata
     * @return <code>true</code> se l'utente è stato registrato, <code>false</code> se lo username
     *         esiste già o la password è troppo lunga
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    boolean registrazione(Utente utente, String password) throws RemoteException;

    /**
     * Controlla username e password di un utente.
     *
     * @param username lo username dell'utente
     * @param password la password, non ancora cifrata
     * @return i dati dell'utente, oppure <code>null</code> se username o password sono sbagliati
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    Utente login(String username, String password) throws RemoteException;

    /**
     * Elimina un utente e tutti i dati collegati a lui.
     *
     * @param username lo username dell'utente
     * @return <code>true</code> se l'utente è stato eliminato, <code>false</code> se non esiste
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    boolean eliminaAccount(String username) throws RemoteException;

    /**
     * Restituisce le recensioni di un ristorante.
     *
     * @param idRistorante il codice del ristorante
     * @return la lista delle recensioni, vuota se non ce ne sono
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    List<Recensione> visualizzaRecensioni(int idRistorante) throws RemoteException;

    /**
     * Restituisce le recensioni scritte da un cliente.
     *
     * @param cliente lo username del cliente
     * @return la lista delle recensioni, vuota se non ce ne sono
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    List<Recensione> recensioniCliente(String cliente) throws RemoteException;

    /**
     * Salva una nuova recensione.
     *
     * @param recensione la recensione da salvare
     * @return <code>true</code> se è stata salvata, <code>false</code> se i dati non vanno bene o
     *         se esiste già
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    boolean aggiungiRecensione(Recensione recensione) throws RemoteException;

    /**
     * Cambia le stelle e il testo di una recensione.
     *
     * @param recensione la recensione con i nuovi dati
     * @return <code>true</code> se è stata modificata, <code>false</code> se i dati non vanno bene
     *         o se non esiste
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    boolean modificaRecensione(Recensione recensione) throws RemoteException;

    /**
     * Elimina una recensione e la sua eventuale risposta.
     *
     * @param cliente lo username del cliente
     * @param idRistorante il codice del ristorante
     * @return <code>true</code> se è stata eliminata, <code>false</code> se non esiste
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    boolean eliminaRecensione(String cliente, int idRistorante) throws RemoteException;

    /**
     * Aggiunge un ristorante ai preferiti di un cliente.
     *
     * @param cliente lo username del cliente
     * @param idRistorante il codice del ristorante
     * @return <code>true</code> se è stato aggiunto, <code>false</code> se c'era già o se il
     *         ristorante non esiste
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    boolean aggiungiPreferito(String cliente, int idRistorante) throws RemoteException;

    /**
     * Toglie un ristorante dai preferiti di un cliente.
     *
     * @param cliente lo username del cliente
     * @param idRistorante il codice del ristorante
     * @return <code>true</code> se è stato tolto, <code>false</code> se non era tra i preferiti
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    boolean rimuoviPreferito(String cliente, int idRistorante) throws RemoteException;

    /**
     * Restituisce i ristoranti preferiti di un cliente.
     *
     * @param cliente lo username del cliente
     * @return la lista dei preferiti, vuota se non ce ne sono
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    List<Ristorante> visualizzaPreferiti(String cliente) throws RemoteException;

    /**
     * Cerca i ristoranti che rispettano i filtri scelti.
     *
     * @param criteri i filtri della ricerca
     * @return la lista dei ristoranti trovati
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    List<Ristorante> cercaRistorante(CriteriRicerca criteri) throws RemoteException;

    /**
     * Cerca i ristoranti che si trovano in una città.
     *
     * @param nazione la nazione in cui cercare
     * @param citta la città in cui cercare
     * @return la lista dei ristoranti trovati
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    List<Ristorante> ristorantiVicini(String nazione, String citta) throws RemoteException;

    /**
     * Restituisce tutti i dati di un ristorante, con le cucine e il riepilogo delle recensioni.
     *
     * @param id il codice del ristorante
     * @return il ristorante, oppure <code>null</code> se non esiste
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    Ristorante visualizzaRistorante(int id) throws RemoteException;

    /**
     * Salva un nuovo ristorante.
     *
     * @param ristorante il ristorante da salvare
     * @return <code>true</code> se è stato salvato, <code>false</code> se esiste già
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    boolean aggiungiRistorante(Ristorante ristorante) throws RemoteException;

    /**
     * Restituisce tutti i tipi di cucina presenti nel database.
     *
     * @return i tipi di cucina in ordine alfabetico
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    List<String> getCucine() throws RemoteException;

    /**
     * Elimina un ristorante del ristoratore indicato.
     *
     * @param id il codice del ristorante
     * @param proprietario lo username del ristoratore
     * @return <code>true</code> se è stato eliminato, <code>false</code> se non esiste o è di un
     *         altro ristoratore
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    boolean eliminaRistorante(int id, String proprietario) throws RemoteException;

    /**
     * Restituisce i ristoranti di un ristoratore, con la media delle stelle e il numero di
     * recensioni.
     *
     * @param proprietario lo username del ristoratore
     * @return la lista dei ristoranti, vuota se non ce ne sono
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    List<Ristorante> visualizzaRiepilogo(String proprietario) throws RemoteException;

    /**
     * Salva la risposta del proprietario a una recensione.
     *
     * @param proprietario lo username del ristoratore
     * @param cliente lo username del cliente
     * @param idRistorante il codice del ristorante
     * @param testo il testo della risposta, da 1 a 250 caratteri
     * @return <code>true</code> se la risposta è stata salvata, <code>false</code> altrimenti
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    boolean rispostaRecensioni(String proprietario, String cliente, int idRistorante, String testo)
            throws RemoteException;

    /**
     * Cambia la risposta già data a una recensione.
     *
     * @param proprietario lo username del ristoratore
     * @param cliente lo username del cliente
     * @param idRistorante il codice del ristorante
     * @param testo il nuovo testo della risposta, da 1 a 250 caratteri
     * @return <code>true</code> se la risposta è stata modificata, <code>false</code> altrimenti
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    boolean modificaRisposta(String proprietario, String cliente, int idRistorante, String testo)
            throws RemoteException;

    /**
     * Elimina la risposta a una recensione.
     *
     * @param proprietario lo username del ristoratore
     * @param cliente lo username del cliente
     * @param idRistorante il codice del ristorante
     * @return <code>true</code> se la risposta è stata eliminata, <code>false</code> altrimenti
     * @throws RemoteException se c'è un errore del database o di comunicazione
     */
    boolean eliminaRisposta(String proprietario, String cliente, int idRistorante) throws RemoteException;
}
