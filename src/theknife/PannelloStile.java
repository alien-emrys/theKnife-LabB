package theknife;

import java.awt.Graphics;
import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;
import javax.swing.JPanel;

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
}