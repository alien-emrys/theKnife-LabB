/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife;

import java.io.Serializable;

import java.util.List;
import java.util.ArrayList;

/**
 * Ristorante presente sulla piattaforma, con i suoi dati, le cucine offerte e il riepilogo delle
 * recensioni.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class Ristorante implements Serializable {
    /**
     * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Codice del ristorante, generato dal database.
     */
    private int id;

    /**
     * Nome del ristorante.
     */
    private String nome;

    /**
     * Nazione in cui si trova il ristorante.
     */
    private String nazione;

    /**
     * Città in cui si trova il ristorante.
     */
    private String citta;

    /**
     * Indirizzo del ristorante.
     */
    private String indirizzo;

    /**
     * Latitudine, da -90 a 90.
     */
    private double latitudine;

    /**
     * Longitudine, da -180 a 180.
     */
    private double longitudine;

    /**
     * Fascia di prezzo, da 1 (€) a 4 (€€€€).
     */
    private int fascia;

    /**
     * <code>true</code> se il ristorante fa consegne a domicilio.
     */
    private boolean delivery;

    /**
     * <code>true</code> se si può prenotare online.
     */
    private boolean prenotazioneOnline;

    /**
     * Username del ristoratore, oppure <code>null</code> per i ristoranti caricati all'inizio.
     */
    private String proprietario;

    /**
     * Tipi di cucina offerti.
     */
    private List <String> cucine = new ArrayList<>();

    /**
     * Media delle stelle ricevute, 0 se non ci sono recensioni.
     */
    private double mediaStelle;

    /**
     * Numero di recensioni ricevute.
     */
    private int numeroRecensioni;

    /**
     * Crea un ristorante vuoto, da riempire con i metodi set.
     */
    public Ristorante() {
    }

    /**
     * Crea un ristorante con tutti i dati, senza il riepilogo delle recensioni.
     *
     * @param id il codice del ristorante, generato dal database
     * @param nome il nome del ristorante
     * @param nazione la nazione in cui si trova il ristorante
     * @param citta la città in cui si trova il ristorante
     * @param indirizzo l'indirizzo del ristorante
     * @param latitudine la latitudine, da -90 a 90
     * @param longitudine la longitudine, da -180 a 180
     * @param fascia la fascia di prezzo, da 1 (€) a 4 (€€€€)
     * @param delivery <code>true</code> se il ristorante fa consegne a domicilio
     * @param prenotazioneOnline <code>true</code> se si può prenotare online
     * @param proprietario lo username del ristoratore, oppure <code>null</code> per i ristoranti
     *         caricati all'inizio
     * @param cucine i tipi di cucina offerti
     */
    public Ristorante(int id, String nome, String nazione, String citta, String indirizzo, double latitudine, double longitudine, int fascia, boolean delivery, boolean prenotazioneOnline, String proprietario, List <String> cucine) {
        this.id = id;
        this.nome = nome;
        this.nazione = nazione;
        this.citta = citta;
        this.indirizzo = indirizzo;
        this.latitudine = latitudine;
        this.longitudine = longitudine;
        this.fascia = fascia;
        this.delivery = delivery;
        this.prenotazioneOnline = prenotazioneOnline;
        this.proprietario = proprietario;
        this.cucine = cucine;
    }

	/**
	 * Trova la fascia di prezzo che corrisponde a un importo in euro.
	 *
	 * @param prezzo il prezzo in euro
	 * @return 1 sotto i 15 euro, 2 sotto i 30, 3 sotto i 60, 4 da 60 in su
	 */
	public static int fasciaDaPrezzo(int prezzo) {
		if (prezzo < 15) {
			return 1;
		} else if (prezzo < 30) {
			return 2;
		} else if (prezzo < 60) {
			return 3;
		} else {
			return 4;
		}
	}

	/**
	 * Restituisce il codice del ristorante, generato dal database.
	 *
	 * @return il codice del ristorante, generato dal database
	 */
	public int getId() {
		return id;
	}

	/**
	 * Cambia il codice del ristorante, generato dal database.
	 *
	 * @param id il codice del ristorante, generato dal database
	 */
	public void setId(int id) {
		this.id = id;
	}

	/**
	 * Restituisce il nome del ristorante.
	 *
	 * @return il nome del ristorante
	 */
	public String getNome() {
		return nome;
	}

	/**
	 * Cambia il nome del ristorante.
	 *
	 * @param nome il nome del ristorante
	 */
	public void setNome(String nome) {
		this.nome = nome;
	}

	/**
	 * Restituisce la nazione in cui si trova il ristorante.
	 *
	 * @return la nazione in cui si trova il ristorante
	 */
	public String getNazione() {
		return nazione;
	}

	/**
	 * Cambia la nazione in cui si trova il ristorante.
	 *
	 * @param nazione la nazione in cui si trova il ristorante
	 */
	public void setNazione(String nazione) {
		this.nazione = nazione;
	}

	/**
	 * Restituisce la città in cui si trova il ristorante.
	 *
	 * @return la città in cui si trova il ristorante
	 */
	public String getCitta() {
		return citta;
	}

	/**
	 * Cambia la città in cui si trova il ristorante.
	 *
	 * @param citta la città in cui si trova il ristorante
	 */
	public void setCitta(String citta) {
		this.citta = citta;
	}

	/**
	 * Restituisce l'indirizzo del ristorante.
	 *
	 * @return l'indirizzo del ristorante
	 */
	public String getIndirizzo() {
		return indirizzo;
	}

	/**
	 * Cambia l'indirizzo del ristorante.
	 *
	 * @param indirizzo l'indirizzo del ristorante
	 */
	public void setIndirizzo(String indirizzo) {
		this.indirizzo = indirizzo;
	}

	/**
	 * Restituisce la latitudine, da -90 a 90.
	 *
	 * @return la latitudine, da -90 a 90
	 */
	public double getLatitudine() {
		return latitudine;
	}

	/**
	 * Cambia la latitudine, da -90 a 90.
	 *
	 * @param latitudine la latitudine, da -90 a 90
	 */
	public void setLatitudine(double latitudine) {
		this.latitudine = latitudine;
	}

	/**
	 * Restituisce la longitudine, da -180 a 180.
	 *
	 * @return la longitudine, da -180 a 180
	 */
	public double getLongitudine() {
		return longitudine;
	}

	/**
	 * Cambia la longitudine, da -180 a 180.
	 *
	 * @param longitudine la longitudine, da -180 a 180
	 */
	public void setLongitudine(double longitudine) {
		this.longitudine = longitudine;
	}

	/**
	 * Restituisce la fascia di prezzo, da 1 (€) a 4 (€€€€).
	 *
	 * @return la fascia di prezzo, da 1 (€) a 4 (€€€€)
	 */
	public int getFascia() {
		return fascia;
	}

	/**
	 * Cambia la fascia di prezzo, da 1 (€) a 4 (€€€€).
	 *
	 * @param fascia la fascia di prezzo, da 1 (€) a 4 (€€€€)
	 */
	public void setFascia(int fascia) {
		this.fascia = fascia;
	}

	/**
	 * Indica se il ristorante fa consegne a domicilio.
	 *
	 * @return <code>true</code> se il ristorante fa consegne a domicilio
	 */
	public boolean isDelivery() {
		return delivery;
	}

	/**
	 * Imposta il valore di <code>delivery</code>.
	 *
	 * @param delivery <code>true</code> se il ristorante fa consegne a domicilio
	 */
	public void setDelivery(boolean delivery) {
		this.delivery = delivery;
	}

	/**
	 * Indica se si può prenotare online.
	 *
	 * @return <code>true</code> se si può prenotare online
	 */
	public boolean isPrenotazioneOnline() {
		return prenotazioneOnline;
	}

	/**
	 * Imposta il valore di <code>prenotazioneOnline</code>.
	 *
	 * @param prenotazioneOnline <code>true</code> se si può prenotare online
	 */
	public void setPrenotazioneOnline(boolean prenotazioneOnline) {
		this.prenotazioneOnline = prenotazioneOnline;
	}

	/**
	 * Restituisce lo username del ristoratore, oppure <code>null</code> per i ristoranti caricati
	 * all'inizio.
	 *
	 * @return lo username del ristoratore, oppure <code>null</code> per i ristoranti caricati
	 *         all'inizio
	 */
	public String getProprietario() {
		return proprietario;
	}

	/**
	 * Cambia lo username del ristoratore, oppure <code>null</code> per i ristoranti caricati
	 * all'inizio.
	 *
	 * @param proprietario lo username del ristoratore, oppure <code>null</code> per i ristoranti
	 *         caricati all'inizio
	 */
	public void setProprietario(String proprietario) {
		this.proprietario = proprietario;
	}

	/**
	 * Restituisce i tipi di cucina offerti.
	 *
	 * @return i tipi di cucina offerti
	 */
	public List<String> getCucine() {
		return cucine;
	}

	/**
	 * Cambia i tipi di cucina offerti.
	 *
	 * @param cucine i tipi di cucina offerti
	 */
	public void setCucine(List<String> cucine) {
		this.cucine = cucine;
	}

	/**
	 * Restituisce la media delle stelle ricevute, 0 se non ci sono recensioni.
	 *
	 * @return la media delle stelle ricevute, 0 se non ci sono recensioni
	 */
	public double getMediaStelle() {
		return mediaStelle;
	}

	/**
	 * Cambia la media delle stelle ricevute, 0 se non ci sono recensioni.
	 *
	 * @param mediaStelle la media delle stelle ricevute, 0 se non ci sono recensioni
	 */
	public void setMediaStelle(double mediaStelle) {
		this.mediaStelle = mediaStelle;
	}

	/**
	 * Restituisce il numero di recensioni ricevute.
	 *
	 * @return il numero di recensioni ricevute
	 */
	public int getNumeroRecensioni() {
		return numeroRecensioni;
	}

	/**
	 * Cambia il numero di recensioni ricevute.
	 *
	 * @param numeroRecensioni il numero di recensioni ricevute
	 */
	public void setNumeroRecensioni(int numeroRecensioni) {
		this.numeroRecensioni = numeroRecensioni;
	}

	/**
	 * Mette i dati del ristorante in un testo.
	 *
	 * @return il testo con i dati del ristorante
	 */
	@Override
	public String toString() {
		return "Ristorante [id=" + id + ", nome=" + nome + ", nazione=" + nazione + ", citta=" + citta + ", indirizzo="
				+ indirizzo + ", latitudine=" + latitudine + ", longitudine=" + longitudine + ", fascia=" + fascia
				+ ", delivery=" + delivery + ", prenotazioneOnline=" + prenotazioneOnline + ", proprietario="
				+ proprietario + ", cucine=" + cucine + ", mediaStelle=" + mediaStelle + ", numeroRecensioni="
				+ numeroRecensioni + "]";
	}
}
