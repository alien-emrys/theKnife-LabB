/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.client;

import theknife.TheKnifeService;
import theknife.Utente;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;

/**
 * La finestra del client. Mostra una schermata alla volta e conserva le informazioni che servono a
 * tutte: il collegamento con il server e l'utente che ha fatto l'accesso.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class FinestraPrincipale extends JFrame {
    /**
     * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Il server a cui le schermate chiedono i servizi.
     */
    private final TheKnifeService server;

    /**
     * Utente che ha fatto l'accesso, oppure <code>null</code> per l'ospite.
     */
    private Utente utente;

    /**
     * Prepara la finestra: titolo, icona e dimensioni fisse.
     *
     * @param server il server a cui è collegato il client
     */
    public FinestraPrincipale(TheKnifeService server) {
        super("TheKnife");

        this.server = server;

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setSize(1200, 800);

        setLocationRelativeTo(null);
        setResizable(false);

	     URL percorsoLogo = FinestraPrincipale.class.getResource("/immagini/logo.png");
	     if (percorsoLogo != null) {
	         setIconImage(new ImageIcon(percorsoLogo).getImage());
	     }
    }

    /**
     * Restituisce il server a cui è collegato il client.
     *
     * @return l'oggetto con i servizi del server
     */
    public TheKnifeService getServer() {
        return server;
    }

    /**
     * Restituisce l'utente che ha fatto l'accesso, oppure <code>null</code> per l'ospite.
     *
     * @return l'utente che ha fatto l'accesso, oppure <code>null</code> per l'ospite
     */
    public Utente getUtente() {
        return utente;
    }

    /**
     * Cambia l'utente che ha fatto l'accesso, oppure <code>null</code> per l'ospite.
     *
     * @param utente l'utente che ha fatto l'accesso, oppure <code>null</code> per l'ospite
     */
    public void setUtente(Utente utente) {
        this.utente = utente;
    }

    /**
     * Cambia la schermata visualizzata nella finestra.
     *
     * @param schermata la schermata da mostrare
     */
    public void mostra(JPanel schermata) {
        setContentPane(schermata);

        revalidate();

        repaint();
    }
}
