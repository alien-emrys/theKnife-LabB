/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife;

import java.io.Serializable;

/**
 * Recensione scritta da un cliente su un ristorante, con l'eventuale risposta del ristoratore.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class Recensione implements Serializable {
    /**
     * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Username del cliente che ha scritto la recensione.
     */
    private String cliente;

    /**
     * Codice del ristorante recensito.
     */
    private int idRistorante;

    /**
     * Nome del ristorante recensito.
     */
    private String nomeRistorante;

    /**
     * Numero di stelle, da 1 a 5.
     */
    private int stelle;

    /**
     * Testo della recensione, oppure <code>null</code> se ci sono solo le stelle.
     */
    private String testo;

    /**
     * Risposta del ristoratore, oppure <code>null</code> se non ha risposto.
     */
    private String risposta;

    /**
     * Crea una recensione vuota, da riempire con i metodi set.
     */
    public Recensione() {
    }

    /**
     * Crea una recensione con tutti i dati.
     *
     * @param cliente lo username del cliente che ha scritto la recensione
     * @param idRistorante il codice del ristorante recensito
     * @param nomeRistorante il nome del ristorante recensito
     * @param stelle il numero di stelle, da 1 a 5
     * @param testo il testo della recensione, oppure <code>null</code> se ci sono solo le stelle
     * @param risposta la risposta del ristoratore, oppure <code>null</code> se non ha risposto
     */
    public Recensione(String cliente, int idRistorante, String nomeRistorante, int stelle,
                      String testo, String risposta) {
        this.cliente = cliente;
        this.idRistorante = idRistorante;
        this.nomeRistorante = nomeRistorante;
        this.stelle = stelle;
        this.testo = testo;
        this.risposta = risposta;
    }

    /**
     * Restituisce lo username del cliente che ha scritto la recensione.
     *
     * @return lo username del cliente che ha scritto la recensione
     */
    public String getCliente() {
        return cliente;
    }

    /**
     * Cambia lo username del cliente che ha scritto la recensione.
     *
     * @param cliente lo username del cliente che ha scritto la recensione
     */
    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    /**
     * Restituisce il codice del ristorante recensito.
     *
     * @return il codice del ristorante recensito
     */
    public int getIdRistorante() {
        return idRistorante;
    }

    /**
     * Cambia il codice del ristorante recensito.
     *
     * @param idRistorante il codice del ristorante recensito
     */
    public void setIdRistorante(int idRistorante) {
        this.idRistorante = idRistorante;
    }

    /**
     * Restituisce il nome del ristorante recensito.
     *
     * @return il nome del ristorante recensito
     */
    public String getNomeRistorante() {
        return nomeRistorante;
    }

    /**
     * Cambia il nome del ristorante recensito.
     *
     * @param nomeRistorante il nome del ristorante recensito
     */
    public void setNomeRistorante(String nomeRistorante) {
        this.nomeRistorante = nomeRistorante;
    }

    /**
     * Restituisce il numero di stelle, da 1 a 5.
     *
     * @return il numero di stelle, da 1 a 5
     */
    public int getStelle() {
        return stelle;
    }

    /**
     * Cambia il numero di stelle, da 1 a 5.
     *
     * @param stelle il numero di stelle, da 1 a 5
     */
    public void setStelle(int stelle) {
        this.stelle = stelle;
    }

    /**
     * Restituisce il testo della recensione, oppure <code>null</code> se ci sono solo le stelle.
     *
     * @return il testo della recensione, oppure <code>null</code> se ci sono solo le stelle
     */
    public String getTesto() {
        return testo;
    }

    /**
     * Cambia il testo della recensione, oppure <code>null</code> se ci sono solo le stelle.
     *
     * @param testo il testo della recensione, oppure <code>null</code> se ci sono solo le stelle
     */
    public void setTesto(String testo) {
        this.testo = testo;
    }

    /**
     * Restituisce la risposta del ristoratore, oppure <code>null</code> se non ha risposto.
     *
     * @return la risposta del ristoratore, oppure <code>null</code> se non ha risposto
     */
    public String getRisposta() {
        return risposta;
    }

    /**
     * Cambia la risposta del ristoratore, oppure <code>null</code> se non ha risposto.
     *
     * @param risposta la risposta del ristoratore, oppure <code>null</code> se non ha risposto
     */
    public void setRisposta(String risposta) {
        this.risposta = risposta;
    }

    /**
     * Mette i dati della recensione in un testo.
     *
     * @return il testo con i dati della recensione
     */
    @Override
    public String toString() {
        return "Recensione [cliente=" + cliente + ", idRistorante=" + idRistorante
                + ", nomeRistorante=" + nomeRistorante + ", stelle=" + stelle
                + ", testo=" + testo + ", risposta=" + risposta + "]";
    }
}
