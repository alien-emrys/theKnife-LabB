package theknife;

import java.awt.*;
import java.net.URL;
import java.rmi.RemoteException;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.*;

public class PannelloStile extends JPanel {
    private static final long serialVersionUID = 1L;

    private static final URL PERCORSO = PannelloStile.class.getResource("/immagini/sfondo.png");
    private static final Image SFONDO = (PERCORSO != null) ? new ImageIcon(PERCORSO).getImage() : null;

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (SFONDO != null) {
            g.drawImage(SFONDO, 0, 0, getWidth(), getHeight(), this);
        }
    }

	 protected static boolean controlloLunghezza(FinestraPrincipale finestra, String campo, String testo, int massimo) {
		 if (testo.length() > massimo) {
			 JOptionPane.showMessageDialog(finestra, campo + " può avere al massimo " + massimo + " caratteri.");
			 return true;
		 }
		 return false;
	 }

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

	 protected static void messaggioBenvenuto(FinestraPrincipale finestra, String titolo, String testo) {
	 	JLabel scritta = new JLabel("<html><div style='text-align:center;'>"
	 			+ testo.replace("\n", "<br>") + "</div></html>", SwingConstants.CENTER);
	 	JOptionPane.showMessageDialog(finestra, scritta, titolo, JOptionPane.PLAIN_MESSAGE);
	 }

	 protected static void stileTitolo(JLabel titolo, Color colore) {
	     titolo.setFont(new Font("Segoe UI", Font.BOLD, 40));
	     titolo.setHorizontalAlignment(SwingConstants.CENTER);
	     titolo.setForeground(colore);
	 }

	 protected static void stileScritta(JLabel scritta) {
	     scritta.setFont(new Font("Segoe UI", Font.BOLD, 18));
	 }

	 protected static void stileCampo(JTextField campo) {
	     campo.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 18));
	 }

    public static final Color VERDE = new Color(0x004740);
    public static final Color ARANCIONE = new Color(0xED351A);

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

	protected static void stileTendina(JComboBox<?> tendina) {
	    tendina.setFont(new Font("Segoe UI Semibold", Font.PLAIN, 18));
	    tendina.setBackground(Color.WHITE);
	}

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

		tabella.getTableHeader().setReorderingAllowed(false);
		tabella.getTableHeader().setBackground(VERDE);
		tabella.getTableHeader().setForeground(Color.WHITE);
		tabella.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 16));
		tabella.getTableHeader().setPreferredSize(
				new Dimension(tabella.getTableHeader().getPreferredSize().width, 38));

		scroll.setBorder(BorderFactory.createLineBorder(VERDE, 2));
	}
}
