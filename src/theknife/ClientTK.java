package theknife;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import javax.swing.JOptionPane;
import javax.swing.UIManager;

public class ClientTK {

    public static void main(String[] args) {
    	
    	UIManager.put("OptionPane.yesButtonText", "Sì");
    	UIManager.put("OptionPane.noButtonText", "No");
    	UIManager.put("OptionPane.cancelButtonText", "Annulla");

        // Prova subito a collegarsi al server sullo stesso PC, senza chiedere niente.
        String host = "localhost";
        TheKnifeService server = collega(host);

        // Solo se non lo trova, chiede l'indirizzo e riprova,
        // finche' non si collega o l'utente preme Annulla.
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

        // Collegato: apre la finestra con il menu iniziale.
        FinestraPrincipale finestra = new FinestraPrincipale(server);
        finestra.mostra(new MenuIniziale(finestra));
        finestra.setVisible(true);
    }

    // Prova a collegarsi al server all'indirizzo indicato.
    // Restituisce lo stub, oppure null se il server non risponde.
    private static TheKnifeService collega(String host) {
        try {
            Registry registry = LocateRegistry.getRegistry(host, TheKnifeService.PORTA);
            return (TheKnifeService) registry.lookup(TheKnifeService.NOME);
        } catch (RemoteException | NotBoundException e) {
            return null;
        }
    }
}