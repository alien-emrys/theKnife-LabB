/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Contiene i filtri scelti per la ricerca dei ristoranti. Nazione e città sono obbligatorie, gli
 * altri filtri valgono <code>null</code>, vuoto o <code>false</code> quando non vengono usati.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class CriteriRicerca implements Serializable {
    /**
     * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Nazione in cui cercare.
     */
    private String nazione;

    /**
     * Città in cui cercare.
     */
    private String citta;

    /**
     * Tipi di cucina scelti: basta che il ristorante ne offra uno.
     */
    private List <String> cucine = new ArrayList<>();

    /**
     * Prezzo minimo in euro, oppure <code>null</code>.
     */
    private Integer prezzoMin;

    /**
     * Prezzo massimo in euro, oppure <code>null</code>.
     */
    private Integer prezzoMax;

    /**
     * <code>true</code> per avere solo i ristoranti con la consegna a domicilio.
     */
    private boolean soloDelivery;

    /**
     * <code>true</code> per avere solo i ristoranti con la prenotazione online.
     */
    private boolean soloPrenotazione;

    /**
     * Media minima delle stelle, da 1 a 5, oppure <code>null</code>.
     */
    private Integer stelleMin;

    /**
     * Crea dei criteri vuoti, da riempire con i metodi set.
     */
    public CriteriRicerca() {
    }

    /**
     * Crea i criteri con tutti i filtri.
     *
     * @param nazione la nazione in cui cercare
     * @param citta la città in cui cercare
     * @param cucine i tipi di cucina scelti: basta che il ristorante ne offra uno
     * @param prezzoMin il prezzo minimo in euro, oppure <code>null</code>
     * @param prezzoMax il prezzo massimo in euro, oppure <code>null</code>
     * @param soloDelivery <code>true</code> per avere solo i ristoranti con la consegna a domicilio
     * @param soloPrenotazione <code>true</code> per avere solo i ristoranti con la prenotazione
     *         online
     * @param stelleMin la media minima delle stelle, da 1 a 5, oppure <code>null</code>
     */
    public CriteriRicerca(String nazione, String citta, List <String> cucine, Integer prezzoMin, Integer prezzoMax, boolean soloDelivery, boolean soloPrenotazione, Integer stelleMin) {
        this.nazione = nazione;
    	this.citta = citta;
        this.cucine = cucine;
        this.prezzoMin = prezzoMin;
        this.prezzoMax = prezzoMax;
        this.soloDelivery = soloDelivery;
        this.soloPrenotazione = soloPrenotazione;
        this.stelleMin = stelleMin;
    }

    /**
     * Restituisce la nazione in cui cercare.
     *
     * @return la nazione in cui cercare
     */
    public String getNazione() {
    	return nazione;
    }

    /**
     * Cambia la nazione in cui cercare.
     *
     * @param nazione la nazione in cui cercare
     */
    public void setNazione(String nazione) {
    	this.nazione = nazione;
    }

	/**
	 * Restituisce la città in cui cercare.
	 *
	 * @return la città in cui cercare
	 */
	public String getCitta() {
		return citta;
	}

	/**
	 * Cambia la città in cui cercare.
	 *
	 * @param citta la città in cui cercare
	 */
	public void setCitta(String citta) {
		this.citta = citta;
	}

	/**
	 * Restituisce i tipi di cucina scelti: basta che il ristorante ne offra uno.
	 *
	 * @return i tipi di cucina scelti: basta che il ristorante ne offra uno
	 */
	public List<String> getCucine() {
		return cucine;
	}

	/**
	 * Cambia i tipi di cucina scelti: basta che il ristorante ne offra uno.
	 *
	 * @param cucine i tipi di cucina scelti: basta che il ristorante ne offra uno
	 */
	public void setCucine(List<String> cucine) {
		this.cucine = cucine;
	}

	/**
	 * Restituisce il prezzo minimo in euro, oppure <code>null</code>.
	 *
	 * @return il prezzo minimo in euro, oppure <code>null</code>
	 */
	public Integer getPrezzoMin() {
		return prezzoMin;
	}

	/**
	 * Cambia il prezzo minimo in euro, oppure <code>null</code>.
	 *
	 * @param prezzoMin il prezzo minimo in euro, oppure <code>null</code>
	 */
	public void setPrezzoMin(Integer prezzoMin) {
		this.prezzoMin = prezzoMin;
	}

	/**
	 * Restituisce il prezzo massimo in euro, oppure <code>null</code>.
	 *
	 * @return il prezzo massimo in euro, oppure <code>null</code>
	 */
	public Integer getPrezzoMax() {
		return prezzoMax;
	}

	/**
	 * Cambia il prezzo massimo in euro, oppure <code>null</code>.
	 *
	 * @param prezzoMax il prezzo massimo in euro, oppure <code>null</code>
	 */
	public void setPrezzoMax(Integer prezzoMax) {
		this.prezzoMax = prezzoMax;
	}

	/**
	 * Indica se si vogliono solo i ristoranti con la consegna a domicilio.
	 *
	 * @return <code>true</code> per avere solo i ristoranti con la consegna a domicilio
	 */
	public boolean isSoloDelivery() {
		return soloDelivery;
	}

	/**
	 * Imposta il valore di <code>soloDelivery</code>.
	 *
	 * @param soloDelivery <code>true</code> per avere solo i ristoranti con la consegna a domicilio
	 */
	public void setSoloDelivery(boolean soloDelivery) {
		this.soloDelivery = soloDelivery;
	}

	/**
	 * Indica se si vogliono solo i ristoranti con la prenotazione online.
	 *
	 * @return <code>true</code> per avere solo i ristoranti con la prenotazione online
	 */
	public boolean isSoloPrenotazione() {
		return soloPrenotazione;
	}

	/**
	 * Imposta il valore di <code>soloPrenotazione</code>.
	 *
	 * @param soloPrenotazione <code>true</code> per avere solo i ristoranti con la prenotazione
	 *         online
	 */
	public void setSoloPrenotazione(boolean soloPrenotazione) {
		this.soloPrenotazione = soloPrenotazione;
	}

	/**
	 * Restituisce la media minima delle stelle, da 1 a 5, oppure <code>null</code>.
	 *
	 * @return la media minima delle stelle, da 1 a 5, oppure <code>null</code>
	 */
	public Integer getStelleMin() {
		return stelleMin;
	}

	/**
	 * Cambia la media minima delle stelle, da 1 a 5, oppure <code>null</code>.
	 *
	 * @param stelleMin la media minima delle stelle, da 1 a 5, oppure <code>null</code>
	 */
	public void setStelleMin(Integer stelleMin) {
		this.stelleMin = stelleMin;
	}

	/**
	 * Mette tutti i filtri in un testo.
	 *
	 * @return il testo con i valori dei filtri
	 */
	@Override
	public String toString() {
		return "CriteriRicerca [nazione= " + nazione + ", citta=" + citta + ", cucine=" + cucine + ", prezzoMin=" + prezzoMin
				+ ", prezzoMax=" + prezzoMax + ", soloDelivery=" + soloDelivery + ", soloPrenotazione="
				+ soloPrenotazione + ", stelleMin=" + stelleMin + "]";
	}

}
