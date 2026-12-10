package theknife;

import java.awt.*;
import java.net.URL;
import java.rmi.RemoteException;
import javax.swing.table.DefaultTableCellRenderer;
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
    
	 // Controlla che un testo non superi la lunghezza massima della sua colonna nel database.
	 // Se la supera avvisa l'utente (es. "Lo username può avere al massimo 30 caratteri.")
	 // e restituisce true; altrimenti restituisce false.
	 protected static boolean controlloLunghezza(FinestraPrincipale finestra, String campo, String testo, int massimo) {
		 if (testo.length() > massimo) {
			 JOptionPane.showMessageDialog(finestra, campo + " può avere al massimo " + massimo + " caratteri.");
			 return true;
		 }
		 return false;
	 }

	 // Controlla che un testo contenga solo lettere (anche accentate), spazi, apostrofi e trattini,
	 // per esempio "D'Angelo" o "Maria-Luisa". Con puntoAmmesso a true va bene anche il punto,
	 // che serve per città e nazioni come "St. Moritz".
	 // Se il testo contiene altro (numeri, simboli) avvisa l'utente e restituisce true.
	 protected static boolean controlloSintassi(FinestraPrincipale finestra, String campo, String testo, boolean puntoAmmesso) {
		 // \p{L} vuol dire "qualsiasi lettera"; il + vuol dire "uno o più di questi caratteri".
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

	 // Mostra un pop-up con il testo centrato e senza icona.
	 // Per andare a capo si scrive \n come al solito.
	 protected static void messaggioBenvenuto(FinestraPrincipale finestra, String titolo, String testo) {
	 	// Java sa centrare più righe solo se il testo è scritto in HTML:
	 	// <div style='text-align:center;'> centra le righe, <br> va a capo al posto di \n.
	 	JLabel scritta = new JLabel("<html><div style='text-align:center;'>"
	 			+ testo.replace("\n", "<br>") + "</div></html>", SwingConstants.CENTER);
	 	JOptionPane.showMessageDialog(finestra, scritta, titolo, JOptionPane.PLAIN_MESSAGE);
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
	 protected static void warningAnnulla(FinestraPrincipale finestra,JPanel schermata,String personalizza) {
    	 
		 int scelta = JOptionPane.showConfirmDialog(finestra, "Vuoi davvero annullare l'operazione? "+personalizza,
					"ANNULLA OPERAZIONE",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
			if(scelta==JOptionPane.YES_OPTION)
				finestra.mostra(schermata);
     }
	 
	 protected static int warningConferma(FinestraPrincipale finestra,String personalizza) {
		 
		 int scelta = JOptionPane.showConfirmDialog(finestra, "Vuoi davvero confermare l'operazione? "+personalizza,
				 "CONFERMA OPERAZIONE",JOptionPane.YES_NO_OPTION,JOptionPane.WARNING_MESSAGE);
		 return scelta; 
		 
	 }
	 
	// Chiede di confermare l'eliminazione dell'account reinserendo la password.
	// Se la password è giusta elimina l'account e torna al menu iniziale.
	protected static void warningEliminaAccount(FinestraPrincipale finestra) {

		// Il testo del pop-up. Al ristoratore ricorda che, insieme all'account,
		// spariscono anche i suoi ristoranti con le loro recensioni.
		String messaggio = "Vuoi davvero eliminare il tuo account?\nL'operazione non si può annullare.";
		if ("ristoratore".equals(finestra.getUtente().getRuolo())) {
			messaggio += "\nVerranno eliminati anche i tuoi ristoranti e tutte le loro recensioni.";
		}
		messaggio += "\n\nPer confermare, reinserisci la password:";

		// Il pop-up contiene la scritta e, sotto, una casella per la password.
		JPasswordField campoPassword = new JPasswordField();
		Object[] contenuto = { messaggio, campoPassword };
		int scelta = JOptionPane.showConfirmDialog(finestra, contenuto, "ELIMINA ACCOUNT",
				JOptionPane.OK_CANCEL_OPTION, JOptionPane.WARNING_MESSAGE);

		// Se l'utente ha premuto Annulla o ha chiuso il pop-up, non succede niente.
		if (scelta != JOptionPane.OK_OPTION) {
			return;
		}

		String password = new String(campoPassword.getPassword());
		String username = finestra.getUtente().getUsername();

		try {
			// Per controllare la password si usa il login:
			// restituisce null se username e password non corrispondono.
			if (finestra.getServer().login(username, password) == null) {
				JOptionPane.showMessageDialog(finestra, "Password errata: l'account non è stato eliminato.",
						"ELIMINA ACCOUNT", JOptionPane.ERROR_MESSAGE);
				return;
			}

			// Password giusta: elimina l'account, scollega l'utente e torna al menu iniziale.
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
	
	// Stile di tutte le tabelle (ristoranti, recensioni, preferiti...).
	// Va chiamato dopo aver creato lo JScrollPane che contiene la tabella.
	protected static void stileTabella(JTable tabella, JScrollPane scroll) {

		// Righe: scritta verde, alte 35 come i campi e i pulsanti.
		tabella.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 16));
		tabella.setForeground(VERDE);
		tabella.setRowHeight(35);

		// Si seleziona una riga alla volta; la riga selezionata diventa verde chiaro.
		tabella.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		tabella.setSelectionBackground(new Color(0xCFE3DE));
		tabella.setSelectionForeground(VERDE);

		// Solo le linee orizzontali, grigio-verde chiaro, tra una riga e l'altra.
		tabella.setShowVerticalLines(false);
		tabella.setGridColor(new Color(0xD5E0DD));
		// Niente spazio bianco tra una colonna e l'altra (si vedrebbe nella riga selezionata).
		tabella.setIntercellSpacing(new Dimension(0, 1));

		// La parte vuota sotto le righe resta bianca invece che grigia.
		tabella.setFillsViewportHeight(true);

		// Disegna ogni cella con 10 pixel di spazio a sinistra e a destra del testo.
		tabella.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
			private static final long serialVersionUID = 1L;

			@Override
			public Component getTableCellRendererComponent(JTable tabella, Object valore,
					boolean selezionata, boolean focus, int riga, int colonna) {
				super.getTableCellRendererComponent(tabella, valore, selezionata, false, riga, colonna);
				setBorder(BorderFactory.createEmptyBorder(0, 10, 0, 10));
				return this;
			}
		});

		// Intestazione: verde con la scritta bianca in grassetto, alta 38.
		// Le colonne non si possono spostare trascinandole.
		tabella.getTableHeader().setReorderingAllowed(false);
		tabella.getTableHeader().setBackground(VERDE);
		tabella.getTableHeader().setForeground(Color.WHITE);
		tabella.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
		tabella.getTableHeader().setPreferredSize(
				new Dimension(tabella.getTableHeader().getPreferredSize().width, 38));

		// Bordo verde intorno alla tabella.
		scroll.setBorder(BorderFactory.createLineBorder(VERDE, 2));
	}
}