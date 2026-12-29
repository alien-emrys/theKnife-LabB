/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.client;

import theknife.client.schermate.MenuIniziale;
import java.awt.*;
import java.net.URL;
import java.rmi.RemoteException;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.*;

/**
 * Base di tutte le schermate. Disegna lo sfondo e raccoglie i metodi comuni per l'aspetto dei
 * componenti, i controlli sui dati scritti dall'utente e i messaggi.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class PannelloStile extends JPanel {
    /**
     * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Posizione dell'immagine di sfondo.
     */
    private static final URL PERCORSO = PannelloStile.class.getResource("/immagini/sfondo.png");

    /**
     * Immagine di sfondo, oppure <code>null</code> se il file non c'è.
     */
    private static final Image SFONDO = (PERCORSO != null) ? new ImageIcon(PERCORSO).getImage() : null;

    /**
     * Disegna l'immagine di sfondo, adattata alle dimensioni del pannello.
     *
     * @param g l'oggetto usato per disegnare
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (SFONDO != null) {
            g.drawImage(SFONDO, 0, 0, getWidth(), getHeight(), this);
        }
    }

	 /**
	  * Controlla che un testo non superi la lunghezza massima. Se la supera mostra un avviso.
	  *
	  * @param finestra la finestra principale del programma
	  * @param campo il nome del campo, da scrivere nell'avviso
	  * @param testo il testo da controllare
	  * @param massimo il numero massimo di caratteri
	  * @return <code>true</code> se il testo è troppo lungo, <code>false</code> se va bene
	  */
	 protected static boolean controlloLunghezza(FinestraPrincipale finestra, String campo, String testo, int massimo) {
		 if (testo.length() > massimo) {
			 JOptionPane.showMessageDialog(finestra, campo + " può avere al massimo " + massimo + " caratteri.");
			 return true;
		 }
		 return false;
	 }

	 /**
	  * Controlla che un testo contenga solo lettere, spazi, apostrofi e trattini. Se c'è altro
	  * mostra un avviso.
	  *
	  * @param finestra la finestra principale del programma
	  * @param campo il nome del campo, da scrivere nell'avviso
	  * @param testo il testo da controllare
	  * @param puntoAmmesso <code>true</code> se è permesso anche il punto, come per le città e le
	  *         nazioni
	  * @return <code>true</code> se il testo contiene caratteri non ammessi, <code>false</code> se
	  *         va bene
	  */
	 protected static boolean controlloSintassi(FinestraPrincipale finestra, String campo, String testo, boolean puntoAmmesso) {
		 String regola = puntoAmmesso ? "[\\p{L} '’\\-.]+" : "[\\p{L} '’\\-]+";
		 if (!testo.matches(regola)) {
			 String ammessi = puntoAmmesso
					 ? "lettere, spazi, apostrofi, trattini e punti"
					 : "lettere, spazi, apostrofi e trattini";
			 JOptionPane.showMessageDialog(finestra, campo + " può contenere solo " + ammessi + ".");
			 return true;
		 }
		 return false;
	 }

	 /**
	  * Mostra un messaggio con il testo centrato.
	  *
	  * @param finestra la finestra principale del programma
	  * @param titolo il titolo della finestra del messaggio
	  * @param testo il testo da mostrare
	  */
	 protected static void messaggioBenvenuto(FinestraPrincipale finestra, String titolo, String testo) {
	 	JLabel scritta = new JLabel("<html><div style='text-align:center;'>"
	 			+ testo.replace("\n", "<br>") + "</div></html>", SwingConstants.CENTER);
	 	JOptionPane.showMessageDialog(finestra, scritta, titolo, JOptionPane.PLAIN_MESSAGE);
	 }

	 /**
	  * Dà a una scritta l'aspetto dei titoli.
	  *
	  * @param titolo la scritta da modificare
	  * @param colore il colore del testo
	  */
	 protected static void stileTitolo(JLabel titolo, Color colore) {
	     titolo.setFont(new Font("Segoe UI", Font.BOLD, 40));
	     titolo.setHorizontalAlignment(SwingConstants.CENTER);
	     titolo.setForeground(colore);
	 }

	 /**
	  * Dà a una scritta l'aspetto usato in tutte le schermate.
	  *
	  * @param scritta la scritta da modificare
	  */
	 protected static void stileScritta(JLabel scritta) {
	     scritta.setFont(new Font("Segoe UI", Font.BOLD, 18));
	 }

	 /**
	  * Dà a un campo di testo l'aspetto usato in tutte le schermate.
	  *
	  * @param campo il campo da modificare
	  */
	 protected static void stileCampo(JTextField campo) {
	     campo.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 18));
	 }

    /**
     * Verde usato per i pulsanti, i testi e le tabelle.
     */
    public static final Color VERDE = new Color(0x004740);

    /**
     * Arancione usato per i titoli e per i pulsanti più importanti.
     */
    public static final Color ARANCIONE = new Color(0xED351A);

    /**
     * Dà a un pulsante l'aspetto usato in tutte le schermate.
     *
     * @param pulsante il pulsante da modificare
     * @param colore il colore di sfondo
     */
    protected static void stilePulsante(JButton pulsante, Color colore) {
        pulsante.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 20));
        pulsante.setForeground(Color.WHITE);
        pulsante.setBackground(colore);
        pulsante.setContentAreaFilled(false);
        pulsante.setOpaque(true);
        pulsante.setBorder(BorderFactory.createMatteBorder(1, 1, 4, 1, new Color(0, 0, 0, 100)));
        pulsante.setFocusPainted(false);
        animaPulsante(pulsante);
    }

	 /**
	  * Scurisce il pulsante quando ci si passa sopra con il mouse e quando viene premuto.
	  *
	  * @param pulsante il pulsante da animare
	  */
	 protected static void animaPulsante(JButton pulsante) {
	     Color normale = pulsante.getBackground();
	     pulsante.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
	     pulsante.getModel().addChangeListener(e -> {
	         ButtonModel stato = pulsante.getModel();
	         if (stato.isPressed()) {
	             pulsante.setBackground(normale.darker().darker());
	         } else if (stato.isRollover()) {
	             pulsante.setBackground(normale.darker());
	         } else {
	             pulsante.setBackground(normale);
	         }
	     });
 }

	/**
	 * Dà a un menu a tendina l'aspetto usato in tutte le schermate.
	 *
	 * @param tendina il menu a tendina da modificare
	 */
	protected static void stileTendina(JComboBox<?> tendina) {
	    tendina.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 18));
	    tendina.setBackground(Color.WHITE);
	}

	 /**
	  * Chiede se si vuole davvero annullare e, in caso di risposta positiva, passa a un'altra
	  * schermata.
	  *
	  * @param finestra la finestra principale del programma
	  * @param schermata la schermata da mostrare se si annulla
	  * @param personalizza la frase da aggiungere alla domanda
	  */
	 protected static void warningAnnulla(FinestraPrincipale finestra,JPanel schermata,String personalizza) {
		 int scelta = JOptionPane.showConfirmDialog(finestra, "Vuoi davvero annullare l'operazione? "+personalizza,
					"ANNULLA OPERAZIONE",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
			if(scelta==JOptionPane.YES_OPTION)
				finestra.mostra(schermata);
     }

	 /**
	  * Chiede di confermare un'operazione.
	  *
	  * @param finestra la finestra principale del programma
	  * @param personalizza la frase da aggiungere alla domanda
	  * @return la risposta dell'utente, come costante di <code>JOptionPane</code>
	  */
	 protected static int warningConferma(FinestraPrincipale finestra,String personalizza) {
		 int scelta = JOptionPane.showConfirmDialog(finestra, "Vuoi davvero confermare l'operazione? "+personalizza,
				 "CONFERMA OPERAZIONE",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
		 return scelta;
	 }

	/**
	 * Chiede la password e, se è giusta, elimina l'account e torna al menu iniziale.
	 *
	 * @param finestra la finestra principale del programma
	 */
	protected static void warningEliminaAccount(FinestraPrincipale finestra) {
		String messaggio = "Vuoi davvero eliminare il tuo account?\nL'operazione non si può annullare.";
		if ("ristoratore".equals(finestra.getUtente().getRuolo())) {
			messaggio += "\nVerranno eliminati anche i tuoi ristoranti e tutte le loro recensioni.";
		}
		messaggio += "\n\nPer confermare, reinserisci la password:";

		JPasswordField campoPassword = new JPasswordField();
		Object[] contenuto = { messaggio, campoPassword };
		int scelta = JOptionPane.showConfirmDialog(finestra, contenuto, "ELIMINA ACCOUNT",
				JOptionPane.OK_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE);

		if (scelta != JOptionPane.OK_OPTION) {
			return;
		}

		String password = new String(campoPassword.getPassword());
		String username = finestra.getUtente().getUsername();

		try {
			if (finestra.getServer().login(username, password) == null) {
				JOptionPane.showMessageDialog(finestra, "Password errata: l'account non è stato eliminato.",
						"ELIMINA ACCOUNT", JOptionPane.ERROR_MESSAGE);
				return;
			}

			if (finestra.getServer().eliminaAccount(username)) {
				JOptionPane.showMessageDialog(finestra, "Il tuo account è stato eliminato.");
				finestra.setUtente(null);
				finestra.mostra(new MenuIniziale(finestra));
			} else {
				JOptionPane.showMessageDialog(finestra, "Non è stato possibile eliminare l'account.",
						"ELIMINA ACCOUNT", JOptionPane.ERROR_MESSAGE);
			}
		} catch (RemoteException e) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
		}
	}

	/**
	 * Dà a una tabella l'aspetto usato in tutte le schermate.
	 * Se il testo di una cella è lungo, tenendo fermo il mouse sulla cella
	 * compare un riquadro che lo mostra per intero.
	 *
	 * @param tabella la tabella da modificare
	 * @param scroll il pannello con la barra di scorrimento che contiene la tabella
	 */
	protected static void stileTabella(JTable tabella, JScrollPane scroll) {
		tabella.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
		tabella.setForeground(VERDE);
		tabella.setRowHeight(35);

		tabella.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tabella.setSelectionBackground(new Color(0xCFE3DE));
		tabella.setSelectionForeground(VERDE);

		tabella.setShowVerticalLines(false);
		tabella.setGridColor(new Color(0xD5E0DD));
		tabella.setIntercellSpacing(new Dimension(0, 1));

		tabella.setFillsViewportHeight(true);
		ToolTipManager.sharedInstance().setDismissDelay(20000);

		tabella.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
			private static final long serialVersionUID = 1L;

			@Override
			public Component getTableCellRendererComponent(JTable tabella, Object valore,
					boolean selezionata, boolean focus, int riga, int colonna) {
				super.getTableCellRendererComponent(tabella, valore, selezionata, false, riga, colonna);
				setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
				String testo = String.valueOf(valore);
				if (testo.length() > 30) {
					setToolTipText("<html><p width='350'>" + testo + "</p></html>");
				} else {
					setToolTipText(null);
				}
				return this;
			}
		});

		tabella.getTableHeader().setReorderingAllowed(false);
		tabella.getTableHeader().setBackground(VERDE);
		tabella.getTableHeader().setForeground(Color.WHITE);
		tabella.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
		tabella.getTableHeader().setPreferredSize(
				new Dimension(tabella.getTableHeader().getPreferredSize().width, 38));

		scroll.setBorder(BorderFactory.createLineBorder(VERDE, 2));
	}
}
