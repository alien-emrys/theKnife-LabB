/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

/**
 * Contiene il programma server di TheKnife.
 * <p>
 * {@link theknife.server.ServerTK} si collega al database e pubblica il servizio remoto,
 * implementato da {@link theknife.server.TheKnifeServiceImpl}. Le altre classi gestiscono la
 * connessione al database e la cifratura delle password; l'accesso alle tabelle è nel package
 * {@link theknife.server.dao}.
 *
 * @see theknife.server.ServerTK
 * @see theknife.server.TheKnifeServiceImpl
 * @see theknife.server.DatabaseConnection
 * @see theknife.server.CifraPassword
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
package theknife.server;
