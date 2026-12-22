/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.client;

import theknife.TheKnifeService;
import theknife.client.schermate.MenuIniziale;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

/**
 * Avvia il programma usato da ospiti, clienti e ristoratori.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class ClientTK {
    /**
     * Si collega al server e apre il menu iniziale. Se il server non si trova su questo computer,
     * ne chiede l'indirizzo finché il collegamento riesce o l'utente annulla.
     *
     * @param args non usati
     */
    public static void main(String[] args) {
    	UIManager.put("OptionPane.yesButtonText", "Sì");
    	UIManager.put("OptionPane.noButtonText", "No");
    	UIManager.put("OptionPane.cancelButtonText", "Annulla");

        String host = "localhost";
        TheKnifeService server = collega(host);

        while (server == null) {
            host = JOptionPane.showInputDialog(null,
                    "Server non trovato su \"" + host + "\".\nInserisci l'indirizzo del server:",
                    "TheKnife", JOptionPane.QUESTION_MESSAGE);
            if (host == null) {
                return;
            }
            host = host.trim();
            if (host.isEmpty()) {
                host = "localhost";
            }
            server = collega(host);
        }

        FinestraPrincipale finestra = new FinestraPrincipale(server);
        finestra.mostra(new MenuIniziale(finestra));
        finestra.setVisible(true);
    }

    /**
     * Cerca il server all'indirizzo indicato.
     *
     * @param host l'indirizzo del computer su cui gira il server
     * @return l'oggetto con i servizi del server, oppure <code>null</code> se il server non si
     *         trova
     */
    private static TheKnifeService collega(String host) {
        try {
            Registry registry = LocateRegistry.getRegistry(host, TheKnifeService.PORTA);
            return (TheKnifeService) registry.lookup(TheKnifeService.NOME);
        } catch (RemoteException | NotBoundException e) {
            return null;
        }
    }
}
