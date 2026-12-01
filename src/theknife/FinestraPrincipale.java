package theknife;

import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JFrame;
import javax.swing.JPanel;

// La classe e' una finestra: "extends JFrame" le da' tutto quello
// che ha gia' una finestra di Swing (titolo, dimensioni, chiusura...).
public class FinestraPrincipale extends JFrame {
	
	// Il luogo indicato dall'ospite: si usa solo quando nessuno è collegato.
	private String nazioneOspite;
	private String cittaOspite;

    // JFrame e' Serializable, quindi lo diventa anche questa classe:
    private static final long serialVersionUID = 1L;

    // Lo stub del server, ottenuto da ClientTK con il lookup.
    // E' "final" perche' viene dato una volta sola nel costruttore
    // e poi non cambia mai.
    private final TheKnifeService server;

    // L'utente che ha fatto il login.
    // Vale null quando nessuno e' collegato, cioe' per l'ospite.
    // Non e' "final" perche' cambia a ogni login e logout.
    private Utente utente;

    // Costruttore: lo chiama ClientTK passando lo stub del server.
    public FinestraPrincipale(TheKnifeService server) {

        // Chiama il costruttore di JFrame e mette il titolo della finestra.
        super("TheKnife");

        // Salva lo stub nell'attributo.
        this.server = server;

        // Quando l'utente chiude la finestra, il programma client termina.
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Larghezza e altezza della finestra, in pixel.
        setSize(1200, 800);

        // Mette la finestra al centro dello schermo.
        setLocationRelativeTo(null);
        setResizable(false);
        
	     // Icona della finestra (in alto a sinistra e nella barra di Windows).
	     // Se il file non c'e', resta l'icona normale di Java.
	     URL percorsoLogo = FinestraPrincipale.class.getResource("/immagini/logo.png");
	     if (percorsoLogo != null) {
	         setIconImage(new ImageIcon(percorsoLogo).getImage());
	     }
    }

    // Restituisce lo stub: le schermate lo usano per chiamare il server,
    // per esempio finestra.getServer().login(username, password).
    public TheKnifeService getServer() {
        return server;
    }

    // Restituisce l'utente collegato, oppure null se e' un ospite.
    public Utente getUtente() {
        return utente;
    }

    // La schermata di login lo chiama con l'utente restituito dal server.
    // Il logout lo chiama con null.
    public void setUtente(Utente utente) {
        this.utente = utente;
    }

    // Cambia la schermata mostrata nella finestra.
    // Si usa cosi': finestra.mostra(new SchermataLogin(finestra));
    public void mostra(JPanel schermata) {

        // Toglie la schermata attuale e mette al suo posto quella nuova.
        setContentPane(schermata);

        // Ricalcola posizione e dimensione dei componenti della nuova schermata.
        revalidate();

        // Ridisegna la finestra, cosi' la nuova schermata si vede subito.
        repaint();
    }

	public String getNazioneOspite() {
		return nazioneOspite;
	}

	public String getCittaOspite() {
		return cittaOspite;
	}
	
	// Lo chiama il pop-up di "Continua come ospite" con i dati inseriti.
	public void setLuogoOspite(String nazione, String citta) {
	    this.nazioneOspite = nazione;
	    this.cittaOspite = citta;
	}

	
}