package theknife;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface TheKnifeService extends Remote {
    int PORTA = 1099;
    String NOME = "TheKnife";

    boolean registrazione(Utente utente, String password) throws RemoteException;

    Utente login(String username, String password) throws RemoteException;

    boolean eliminaAccount(String username) throws RemoteException;

    List<Recensione> visualizzaRecensioni(int idRistorante) throws RemoteException;

    List<Recensione> recensioniCliente(String cliente) throws RemoteException;

    boolean aggiungiRecensione(Recensione recensione) throws RemoteException;

    boolean modificaRecensione(Recensione recensione) throws RemoteException;

    boolean eliminaRecensione(String cliente, int idRistorante) throws RemoteException;

    boolean aggiungiPreferito(String cliente, int idRistorante) throws RemoteException;

    boolean rimuoviPreferito(String cliente, int idRistorante) throws RemoteException;

    List<Ristorante> visualizzaPreferiti(String cliente) throws RemoteException;

    List<Ristorante> cercaRistorante(CriteriRicerca criteri) throws RemoteException;

    List<Ristorante> ristorantiVicini(String nazione, String citta) throws RemoteException;

    Ristorante visualizzaRistorante(int id) throws RemoteException;

    boolean aggiungiRistorante(Ristorante ristorante) throws RemoteException;

    List<String> getCucine() throws RemoteException;

    boolean eliminaRistorante(int id, String proprietario) throws RemoteException;

    List<Ristorante> visualizzaRiepilogo(String proprietario) throws RemoteException;

    boolean rispostaRecensioni(String proprietario, String cliente, int idRistorante, String testo)
            throws RemoteException;

    boolean modificaRisposta(String proprietario, String cliente, int idRistorante, String testo)
            throws RemoteException;

    boolean eliminaRisposta(String proprietario, String cliente, int idRistorante) throws RemoteException;
}
