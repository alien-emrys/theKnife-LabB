/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Utente registrato, cliente o ristoratore. La password non è tra i dati, quindi non viene mai
 * mandata al client.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class Utente implements Serializable {
    /**
     * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Username, unico e salvato in minuscolo.
     */
    private String username;

    /**
     * Nome dell'utente.
     */
    private String nome;

    /**
     * Cognome dell'utente.
     */
    private String cognome;

    /**
     * Data di nascita, oppure <code>null</code> se non è stata indicata.
     */
    private LocalDate dataNascita;

    /**
     * Indirizzo del domicilio.
     */
    private String indirizzo;

    /**
     * Città del domicilio.
     */
    private String citta;

    /**
     * Ruolo dell'utente: "cliente" oppure "ristoratore".
     */
    private String ruolo;

    /**
     * Nazione del domicilio.
     */
    private String nazione;

    /**
     * Crea un utente vuoto, da riempire con i metodi set.
     */
    public Utente() {
    }

    /**
     * Crea un utente con tutti i dati.
     *
     * @param username lo username, unico e salvato in minuscolo
     * @param nome il nome dell'utente
     * @param cognome il cognome dell'utente
     * @param dataNascita la data di nascita, oppure <code>null</code> se non è stata indicata
     * @param indirizzo l'indirizzo del domicilio
     * @param citta la città del domicilio
     * @param ruolo il ruolo dell'utente: "cliente" oppure "ristoratore"
     * @param nazione la nazione del domicilio
     */
    public Utente(String username, String nome, String cognome, LocalDate dataNascita,
                  String indirizzo, String citta, String ruolo,String nazione) {
        this.username = username;
        this.nome = nome;
        this.cognome = cognome;
        this.dataNascita = dataNascita;
        this.indirizzo = indirizzo;
        this.citta = citta;
        this.ruolo = ruolo;
        this.nazione = nazione;
    }

    /**
     * Restituisce lo username, unico e salvato in minuscolo.
     *
     * @return lo username, unico e salvato in minuscolo
     */
    public String getUsername() {
        return username;
    }

    /**
     * Cambia la nazione del domicilio.
     *
     * @param nazione la nazione del domicilio
     */
    public void setNazione(String nazione) {
    	this.nazione = nazione;
    }

    /**
     * Restituisce la nazione del domicilio.
     *
     * @return la nazione del domicilio
     */
    public String getNazione() {
        return nazione;
    }

    /**
     * Cambia lo username, unico e salvato in minuscolo.
     *
     * @param username lo username, unico e salvato in minuscolo
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Restituisce il nome dell'utente.
     *
     * @return il nome dell'utente
     */
    public String getNome() {
        return nome;
    }

    /**
     * Cambia il nome dell'utente.
     *
     * @param nome il nome dell'utente
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Restituisce il cognome dell'utente.
     *
     * @return il cognome dell'utente
     */
    public String getCognome() {
        return cognome;
    }

    /**
     * Cambia il cognome dell'utente.
     *
     * @param cognome il cognome dell'utente
     */
    public void setCognome(String cognome) {
        this.cognome = cognome;
    }

    /**
     * Restituisce la data di nascita, oppure <code>null</code> se non è stata indicata.
     *
     * @return la data di nascita, oppure <code>null</code> se non è stata indicata
     */
    public LocalDate getDataNascita() {
        return dataNascita;
    }

    /**
     * Cambia la data di nascita, oppure <code>null</code> se non è stata indicata.
     *
     * @param dataNascita la data di nascita, oppure <code>null</code> se non è stata indicata
     */
    public void setDataNascita(LocalDate dataNascita) {
        this.dataNascita = dataNascita;
    }

    /**
     * Restituisce l'indirizzo del domicilio.
     *
     * @return l'indirizzo del domicilio
     */
    public String getIndirizzo() {
        return indirizzo;
    }

    /**
     * Cambia l'indirizzo del domicilio.
     *
     * @param indirizzo l'indirizzo del domicilio
     */
    public void setIndirizzo(String indirizzo) {
        this.indirizzo = indirizzo;
    }

    /**
     * Restituisce la città del domicilio.
     *
     * @return la città del domicilio
     */
    public String getCitta() {
        return citta;
    }

    /**
     * Cambia la città del domicilio.
     *
     * @param citta la città del domicilio
     */
    public void setCitta(String citta) {
        this.citta = citta;
    }

    /**
     * Restituisce il ruolo dell'utente: "cliente" oppure "ristoratore".
     *
     * @return il ruolo dell'utente: "cliente" oppure "ristoratore"
     */
    public String getRuolo() {
        return ruolo;
    }

    /**
     * Cambia il ruolo dell'utente: "cliente" oppure "ristoratore".
     *
     * @param ruolo il ruolo dell'utente: "cliente" oppure "ristoratore"
     */
    public void setRuolo(String ruolo) {
        this.ruolo = ruolo;
    }

    /**
     * Mette i dati dell'utente in un testo.
     *
     * @return il testo con i dati dell'utente
     */
    @Override
    public String toString() {
        return "Utente [username=" + username + ", nome=" + nome + ", cognome=" + cognome
                + ", dataNascita=" + dataNascita + ", indirizzo=" + indirizzo
                + ", citta=" + citta + ", ruolo=" + ruolo + "]";
    }
}
