/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.server;

import theknife.CriteriRicerca;
import theknife.Recensione;
import theknife.Ristorante;
import theknife.TheKnifeService;
import theknife.Utente;
import theknife.server.dao.PreferitiDAO;
import theknife.server.dao.RecensioniDAO;
import theknife.server.dao.RistorantiDAO;
import theknife.server.dao.UtentiDAO;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.SQLException;
import java.util.List;

/**
 * Realizza i servizi del server. Ogni metodo passa la richiesta alla classe DAO che se ne occupa e
 * trasforma gli errori del database in <code>RemoteException</code>.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class TheKnifeServiceImpl extends UnicastRemoteObject implements TheKnifeService {
	/**
	 * Crea l'oggetto e lo rende raggiungibile dai client.
	 *
	 * @throws RemoteException se non si riesce a renderlo raggiungibile
	 */
	public TheKnifeServiceImpl() throws RemoteException {
		super();
	}

	/**
	 * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Registra un nuovo utente. Usa {@link UtentiDAO}.
	 *
	 * @param utente i dati dell'utente
	 * @param password la password scelta, non ancora cifrata
	 * @return <code>true</code> se l'utente è stato registrato, <code>false</code> se lo username
	 *         esiste già o la password è troppo lunga
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public boolean registrazione(Utente utente, String password) throws RemoteException {
		try {
			return UtentiDAO.registrazione(utente.getUsername(), utente.getNome(),utente.getCognome(), password, utente.getDataNascita(), utente.getIndirizzo(), utente.getCitta(), utente.getRuolo(),utente.getNazione());
		}catch (SQLException e) {
	        throw new RemoteException("Errore del database: " + e.getMessage());
	    }
	}

	/**
	 * Controlla username e password di un utente. Usa {@link UtentiDAO}.
	 *
	 * @param username lo username dell'utente
	 * @param password la password, non ancora cifrata
	 * @return i dati dell'utente, oppure <code>null</code> se username o password sono sbagliati
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public Utente login(String username, String password) throws RemoteException {
		try {
			return UtentiDAO.login(username, password);
		}catch (SQLException e) {
	        throw new RemoteException("Errore del database: " + e.getMessage());
	    }
	}

	/**
	 * Elimina un utente e tutti i dati collegati a lui. Usa {@link UtentiDAO}.
	 *
	 * @param username lo username dell'utente
	 * @return <code>true</code> se l'utente è stato eliminato, <code>false</code> se non esiste
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public boolean eliminaAccount(String username) throws RemoteException {
		try {
			return UtentiDAO.eliminaAccount(username);
		}catch (SQLException e) {
	        throw new RemoteException("Errore del database: " + e.getMessage());
	    }
	}

	/**
	 * Restituisce le recensioni di un ristorante. Usa {@link RecensioniDAO}.
	 *
	 * @param idRistorante il codice del ristorante
	 * @return la lista delle recensioni, vuota se non ce ne sono
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public List<Recensione> visualizzaRecensioni(int idRistorante) throws RemoteException {
		    try {
		        return RecensioniDAO.perRistorante(idRistorante);
		    } catch (SQLException e) {
		        throw new RemoteException(
		                "Errore nella visualizzazione delle recensioni", e);
		    }
	}

	/**
	 * Restituisce le recensioni scritte da un cliente. Usa {@link RecensioniDAO}.
	 *
	 * @param cliente lo username del cliente
	 * @return la lista delle recensioni, vuota se non ce ne sono
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public List<Recensione> recensioniCliente(String cliente) throws RemoteException {
		try {
	        return RecensioniDAO.perCliente(cliente);
	    } catch (SQLException e) {
	        throw new RemoteException(
	                "Errore nel recupero delle recensioni del cliente", e);
	    }
	}

	/**
	 * Salva una nuova recensione. Usa {@link RecensioniDAO}.
	 *
	 * @param recensione la recensione da salvare
	 * @return <code>true</code> se è stata salvata, <code>false</code> se i dati non vanno bene o
	 *         se esiste già
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public boolean aggiungiRecensione(Recensione recensione) throws RemoteException {
		try {
	        return RecensioniDAO.aggiungi(recensione);
	    } catch (SQLException e) {
	        throw new RemoteException(
	                "Errore nell'inserimento della recensione", e);
	    }
	}

	/**
	 * Cambia le stelle e il testo di una recensione. Usa {@link RecensioniDAO}.
	 *
	 * @param recensione la recensione con i nuovi dati
	 * @return <code>true</code> se è stata modificata, <code>false</code> se i dati non vanno bene
	 *         o se non esiste
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public boolean modificaRecensione(Recensione recensione) throws RemoteException {
		try {
			return RecensioniDAO.modifica(recensione);
		} catch (SQLException e) {
			throw new RemoteException("Errore del database: " + e.getMessage());
		}
	}

	/**
	 * Elimina una recensione e la sua eventuale risposta. Usa {@link RecensioniDAO}.
	 *
	 * @param cliente lo username del cliente
	 * @param idRistorante il codice del ristorante
	 * @return <code>true</code> se è stata eliminata, <code>false</code> se non esiste
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public boolean eliminaRecensione(String cliente, int idRistorante) throws RemoteException {
		try {
	        return RecensioniDAO.elimina(cliente, idRistorante);
	    } catch (SQLException e) {
	        throw new RemoteException(
	                "Errore nell'eliminazione della recensione", e);
	    }
	}

	/**
	 * Aggiunge un ristorante ai preferiti di un cliente. Usa {@link PreferitiDAO}.
	 *
	 * @param cliente lo username del cliente
	 * @param idRistorante il codice del ristorante
	 * @return <code>true</code> se è stato aggiunto, <code>false</code> se c'era già o se il
	 *         ristorante non esiste
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public boolean aggiungiPreferito(String cliente, int idRistorante) throws RemoteException {
		try {
			return PreferitiDAO.aggiungi(cliente, idRistorante);
		}catch (SQLException e) {
	        throw new RemoteException("Errore del database: " + e.getMessage());
	    }
	}

	/**
	 * Toglie un ristorante dai preferiti di un cliente. Usa {@link PreferitiDAO}.
	 *
	 * @param cliente lo username del cliente
	 * @param idRistorante il codice del ristorante
	 * @return <code>true</code> se è stato tolto, <code>false</code> se non era tra i preferiti
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public boolean rimuoviPreferito(String cliente, int idRistorante) throws RemoteException {
		try {
			return PreferitiDAO.rimuovi(cliente, idRistorante);
		}catch (SQLException e) {
	        throw new RemoteException("Errore del database: " + e.getMessage());
	    }
	}

	/**
	 * Restituisce i ristoranti preferiti di un cliente. Usa {@link PreferitiDAO}.
	 *
	 * @param cliente lo username del cliente
	 * @return la lista dei preferiti, vuota se non ce ne sono
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public List<Ristorante> visualizzaPreferiti(String cliente) throws RemoteException {
		try {
			return PreferitiDAO.visualizza(cliente);
		}catch (SQLException e) {
	        throw new RemoteException("Errore del database: " + e.getMessage());
	    }
	}

	/**
	 * Cerca i ristoranti che rispettano i filtri scelti. Usa {@link RistorantiDAO}.
	 *
	 * @param criteri i filtri della ricerca
	 * @return la lista dei ristoranti trovati
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public List<Ristorante> cercaRistorante(CriteriRicerca criteri) throws RemoteException {
		try {
			return RistorantiDAO.cercaRistorante(criteri);
		} catch (SQLException e) {
	        throw new RemoteException("Errore del database: " + e.getMessage());
	    }
	}

	/**
	 * Cerca i ristoranti che si trovano in una città. Usa {@link RistorantiDAO}.
	 *
	 * @param nazione la nazione in cui cercare
	 * @param citta la città in cui cercare
	 * @return la lista dei ristoranti trovati
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public List<Ristorante> ristorantiVicini(String nazione, String citta) throws RemoteException {
		try {
			return RistorantiDAO.cercaVicini(nazione, citta);
		} catch (SQLException e) {
			throw new RemoteException("Errore nel database: " + e.getMessage());
		}
	}

	/**
	 * Restituisce tutti i dati di un ristorante, con le cucine e il riepilogo delle recensioni. Usa
	 * {@link RistorantiDAO}.
	 *
	 * @param id il codice del ristorante
	 * @return il ristorante, oppure <code>null</code> se non esiste
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public Ristorante visualizzaRistorante(int id) throws RemoteException {
		try {
			return RistorantiDAO.visualizzaRistorante(id);
		} catch (SQLException e) {
			throw new RemoteException("Errore nel database: " + e.getMessage());
		}
	}

	/**
	 * Salva un nuovo ristorante. Usa {@link RistorantiDAO}.
	 *
	 * @param ristorante il ristorante da salvare
	 * @return <code>true</code> se è stato salvato, <code>false</code> se esiste già
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public boolean aggiungiRistorante(Ristorante ristorante) throws RemoteException {
		try {
			return RistorantiDAO.aggiungiRistorante(ristorante);
		} catch (SQLException e) {
			throw new RemoteException("Errore nel database: " + e.getMessage());
		}
	}

	/**
	 * Restituisce tutti i tipi di cucina presenti nel database. Usa {@link RistorantiDAO}.
	 *
	 * @return i tipi di cucina in ordine alfabetico
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public List<String> getCucine() throws RemoteException {
	    try {
	        return RistorantiDAO.getCucine();
	    } catch (SQLException e) {
	        throw new RemoteException("Errore nel database: " + e.getMessage());
	    }
	}

	/**
	 * Elimina un ristorante del ristoratore indicato. Usa {@link RistorantiDAO}.
	 *
	 * @param id il codice del ristorante
	 * @param proprietario lo username del ristoratore
	 * @return <code>true</code> se è stato eliminato, <code>false</code> se non esiste o è di un
	 *         altro ristoratore
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public boolean eliminaRistorante(int id, String proprietario) throws RemoteException {
		try {
			return RistorantiDAO.eliminaRistorante(id, proprietario);
		} catch (SQLException e) {
			throw new RemoteException("Errore nel database: " + e.getMessage());
		}
	}

	/**
	 * Restituisce i ristoranti di un ristoratore, con la media delle stelle e il numero di
	 * recensioni. Usa {@link RistorantiDAO}.
	 *
	 * @param proprietario lo username del ristoratore
	 * @return la lista dei ristoranti, vuota se non ce ne sono
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public List<Ristorante> visualizzaRiepilogo(String proprietario) throws RemoteException {
		try {
			return RistorantiDAO.listaRistoranti(proprietario);
		} catch (SQLException e) {
			throw new RemoteException("Errore nel database: " + e.getMessage());
		}
	}

	/**
	 * Salva la risposta del proprietario a una recensione. Usa {@link RecensioniDAO}.
	 *
	 * @param proprietario lo username del ristoratore
	 * @param cliente lo username del cliente
	 * @param idRistorante il codice del ristorante
	 * @param testo il testo della risposta, da 1 a 250 caratteri
	 * @return <code>true</code> se la risposta è stata salvata, <code>false</code> altrimenti
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public boolean rispostaRecensioni(String proprietario, String cliente, int idRistorante, String testo)
			throws RemoteException {
		try {
	        return RecensioniDAO.rispondi(
	                proprietario, cliente, idRistorante, testo);
	    } catch (SQLException e) {
	        throw new RemoteException(
	                "Errore nell'inserimento della risposta", e);
	    }
	}

	/**
	 * Cambia la risposta già data a una recensione. Usa {@link RecensioniDAO}.
	 *
	 * @param proprietario lo username del ristoratore
	 * @param cliente lo username del cliente
	 * @param idRistorante il codice del ristorante
	 * @param testo il nuovo testo della risposta, da 1 a 250 caratteri
	 * @return <code>true</code> se la risposta è stata modificata, <code>false</code> altrimenti
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public boolean modificaRisposta(String proprietario, String cliente, int idRistorante, String testo)
			throws RemoteException {
		try {
	        return RecensioniDAO.modificaRisposta(
	                proprietario, cliente, idRistorante, testo);
	    } catch (SQLException e) {
	        throw new RemoteException(
	                "Errore nella modifica della risposta", e);
	    }
	}

	/**
	 * Elimina la risposta a una recensione. Usa {@link RecensioniDAO}.
	 *
	 * @param proprietario lo username del ristoratore
	 * @param cliente lo username del cliente
	 * @param idRistorante il codice del ristorante
	 * @return <code>true</code> se la risposta è stata eliminata, <code>false</code> altrimenti
	 * @throws RemoteException se c'è un errore del database o di comunicazione
	 */
	@Override
	public boolean eliminaRisposta(String proprietario, String cliente, int idRistorante) throws RemoteException {
		try {
	        return RecensioniDAO.eliminaRisposta(
	                proprietario, cliente, idRistorante);
	    } catch (SQLException e) {
	        throw new RemoteException(
	                "Errore nell'eliminazione della risposta", e);
	    }
	}
}
