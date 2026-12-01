package theknife;

import java.awt.*;
import java.net.URL;
import javax.swing.*;


// Classe base di tutte le schermate: disegna l'immagine di sfondo.
// Le schermate ereditano da questa classe invece che da JPanel.
public class PannelloStile extends JPanel {

    private static final long serialVersionUID = 1L;

    // Immagine di sfondo, caricata una volta sola per tutte le schermate.
    // Se il file non c'e', resta null e la schermata ha lo sfondo normale.
    private static final URL PERCORSO = PannelloStile.class.getResource("/immagini/sfondo.png");
    private static final Image SFONDO = (PERCORSO != null) ? new ImageIcon(PERCORSO).getImage() : null;

    // Swing chiama questo metodo ogni volta che deve disegnare la schermata.
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (SFONDO != null) {
            // Disegna l'immagine allargata a tutta la larghezza e l'altezza della schermata.
            g.drawImage(SFONDO, 0, 0, getWidth(), getHeight(), this);
        }
    }

	 // Stile del titolo della schermata (per esempio "REGISTRAZIONE"):
	 // grande, in grassetto e centrato.
	 protected static void stileTitolo(JLabel titolo, Color colore) {
	     titolo.setFont(new Font("Segoe UI", Font.BOLD, 40));
	     titolo.setHorizontalAlignment(SwingConstants.CENTER);
	     titolo.setForeground(colore);
	 }
	
	 // Stile delle scritte accanto ai campi (per esempio "username").
	 protected static void stileScritta(JLabel scritta) {
	     scritta.setFont(new Font("Segoe UI", Font.BOLD, 18));
	 }
	
	 // Stile dei campi dove l'utente scrive.
	 // Va bene anche per il campo password, perché JPasswordField è un tipo di JTextField.
	 protected static void stileCampo(JTextField campo) {
	     campo.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 18));
	 }

 // I colori dei pulsanti, uguali in tutte le schermate.
    public static final Color VERDE = new Color(0x004740);
    public static final Color ARANCIONE = new Color(0xED351A);

    // Dà al pulsante lo stile di TheKnife: font, scritta bianca,
    // sfondo del colore scelto, niente bordo e colore che cambia col mouse.
    protected static void stilePulsante(JButton pulsante, Color colore) {
        pulsante.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 20));
        pulsante.setForeground(Color.WHITE);
        pulsante.setBackground(colore);
        // Prima si toglie lo sfondo disegnato da Java,
        // poi si dice di colorare il pulsante con il colore scelto.
        pulsante.setContentAreaFilled(false);
        pulsante.setOpaque(true);
        // Bordo scuro: 1 pixel sopra, a sinistra e a destra, 4 pixel sotto.
        pulsante.setBorder(BorderFactory.createMatteBorder(1, 1, 4, 1, new Color(0, 0, 0, 100)));
        pulsante.setFocusPainted(false);
        // Va chiamato per ultimo, quando il colore è già impostato.
        animaPulsante(pulsante);
    }
    
	 // Fa cambiare colore al pulsante: piu' scuro con il mouse sopra,
	 // ancora piu' scuro mentre lo si preme. Va chiamato dopo setBackground.
	 protected static void animaPulsante(JButton pulsante) {
	     // Il colore scelto per il pulsante (con setBackground).
	     Color normale = pulsante.getBackground();
	     // Sopra il pulsante il mouse diventa la manina.
	     pulsante.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	     // Ogni volta che cambia lo stato del pulsante, sceglie il colore giusto.
	     pulsante.getModel().addChangeListener(e -> {
	         ButtonModel stato = pulsante.getModel();
	         if (stato.isPressed()) {
	             // Premuto: scurito due volte.
	             pulsante.setBackground(normale.darker().darker());
	         } else if (stato.isRollover()) {
	             // Mouse sopra: scurito una volta.
	             pulsante.setBackground(normale.darker());
	         } else {
	             // Mouse fuori: torna il colore normale.
	             pulsante.setBackground(normale);
	         }
	     });    
 }
	 
	// Stile del menu a tendina, uguale ai campi di testo:
	// stesso font e sfondo bianco invece che grigio.
	// JComboBox<?> vuol dire che va bene una tendina con qualsiasi contenuto.
	protected static void stileTendina(JComboBox<?> tendina) {
	    tendina.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 18));
	    tendina.setBackground(Color.WHITE);
	}
	 
	 
	 //questo metodo apre una finestra che chiede se si è sicuri di annullare un'operazione 
	 //prende in input la finestra principale, e la schermata a cui si vuole tornare se l'utente preme "si"
	 //ho usato il termina "ANNULLA OPERAZIONE" per renderlo versatile adattabile a qualsiasi schermata di inserimento dati.
	 protected static void warningAnnulla(FinestraPrincipale finestra,JPanel schermata) {
    	 
		 int scelta = JOptionPane.showConfirmDialog(finestra, "Vuoi davvero annullare l'operazione? i tuoi dati andranno persi.",
					"ANNULLA OPERAZIONE",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
			if(scelta==JOptionPane.YES_OPTION)
				finestra.mostra(schermata);
     }
	 
	 protected static int warningCompleta(FinestraPrincipale finestra) {
		 
		 int scelta = JOptionPane.showConfirmDialog(finestra, "Vuoi davvero confermare l'operazione? i tuoi dati non saranno modificabili in seguito.",
				 "COMPLETA OPERAZIONE",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
		 return scelta; 
		 
	 }
}