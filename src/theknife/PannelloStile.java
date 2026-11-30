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
}