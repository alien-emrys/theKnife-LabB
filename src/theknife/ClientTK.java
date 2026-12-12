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

    private static TheKnifeService collega(String host) {
        try {
            Registry registry = LocateRegistry.getRegistry(host, TheKnifeService.PORTA);
            return (TheKnifeService) registry.lookup(TheKnifeService.NOME);
        } catch (RemoteException | NotBoundException e) {
            return null;
        }
    }
}
