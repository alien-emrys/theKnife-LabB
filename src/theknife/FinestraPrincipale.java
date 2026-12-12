package theknife;

import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;

public class FinestraPrincipale extends JFrame {
    private static final long serialVersionUID = 1L;

    private final TheKnifeService server;

    private Utente utente;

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

    public TheKnifeService getServer() {
        return server;
    }

    public Utente getUtente() {
        return utente;
    }

    public void setUtente(Utente utente) {
        this.utente = utente;
    }

    public void mostra(JPanel schermata) {
        setContentPane(schermata);

        revalidate();

        repaint();
    }
}
