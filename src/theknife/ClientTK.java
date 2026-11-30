package theknife;

import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import javax.swing.JOptionPane;

public class ClientTK {

    public static void main(String[] args) {

        // 1. Chiede l'indirizzo del server con una finestrella,
        //    gia' compilata con "localhost" (server sullo stesso PC).
        String host = JOptionPane.showInputDialog(null, "Indirizzo del server:", "localhost");

        // Se l'utente preme Annulla, il programma finisce.
        if (host == null) {
            return;
        }

        // Toglie gli spazi; se la casella e' vuota usa localhost.
        host = host.trim();
        if (host.isEmpty()) {
            host = "localhost";
        }

        // 2. Si collega al registry del server e chiede lo stub
        //    registrato con il nome "TheKnife".
        TheKnifeService server;
        try {
            Registry registry = LocateRegistry.getRegistry(host, TheKnifeService.PORTA);
            server = (TheKnifeService) registry.lookup(TheKnifeService.NOME);

        } catch (RemoteException | NotBoundException e) {
            // RemoteException: server spento o indirizzo sbagliato.
            // NotBoundException: nessun oggetto registrato con quel nome.
            JOptionPane.showMessageDialog(null, "Impossibile collegarsi al server:\n" + e.getMessage(),
                    "Errore", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // 3. Crea la finestra principale e le passa lo stub.
        FinestraPrincipale finestra = new FinestraPrincipale(server);

        // 4. Mette il menu iniziale come prima schermata e mostra la finestra.
        finestra.mostra(new MenuIniziale(finestra));
        finestra.setVisible(true);
    }
}