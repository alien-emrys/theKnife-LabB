package theknife;

import javax.swing.*;
import java.awt.Dimension;
import java.awt.event.*;

/** Finestra che mostra tutti i dettagli di un ristorante, nello stile dell'applicazione. */
public class DialogDettagliRistorante extends PannelloStile {

	private static final long serialVersionUID = 1L;

	private int y = 90;   // posizione verticale della prossima riga

	public DialogDettagliRistorante(Ristorante r, JDialog dialog) {
		setLayout(null);
		// 900x600 = rapporto 3:2, simile alla finestra principale: lo sfondo non si deforma.
		setPreferredSize(new Dimension(900, 600));

		JLabel titolo = new JLabel("DETTAGLI RISTORANTE");
		titolo.setHorizontalAlignment(SwingConstants.CENTER);
		titolo.setBounds(150, 20, 600, 52);
		stileTitolo(titolo, ARANCIONE);
		add(titolo);

		riga("nome", r.getNome(), 28);
		riga("nazione", r.getNazione(), 28);
		riga("città", r.getCitta(), 28);
		riga("indirizzo", r.getIndirizzo(), 56);      // può andare a capo
		// Latitudine e longitudine su una riga sola, per fare posto alle recensioni.
		riga("coordinate", r.getLatitudine() + ", " + r.getLongitudine(), 28);
		riga("fascia di prezzo", "€".repeat(r.getFascia()), 28);
		riga("delivery", r.isDelivery() ? "sì" : "no", 28);
		riga("prenotazione online", r.isPrenotazioneOnline() ? "sì" : "no", 28);
		riga("cucine", String.join(", ", r.getCucine()), 56);

		// Numero di recensioni e media delle stelle (se non ci sono recensioni, la media non c'è).
		riga("numero recensioni", String.valueOf(r.getNumeroRecensioni()), 28);
		String media = (r.getNumeroRecensioni() == 0)
				? "nessuna recensione"
				: String.format("%.1f", r.getMediaStelle()) + " su 5";
		riga("media stelle", media, 28);

		JButton btnChiudi = new JButton("CHIUDI");
		btnChiudi.setBounds(357, 530, 185, 43);
		stilePulsante(btnChiudi, VERDE);
		btnChiudi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				dialog.dispose();   // chiude solo questa finestra
			}
		});
		add(btnChiudi);
	}

	/** Aggiunge "etichetta: valore" e sposta in basso la riga successiva. */
	private void riga(String etichetta, String valore, int altezza) {
		JLabel lblEtichetta = new JLabel(etichetta);
		lblEtichetta.setBounds(60, y, 220, 28);
		stileScritta(lblEtichetta);
		add(lblEtichetta);

		// L'HTML fa andare a capo il testo lungo dentro la larghezza data.
		JLabel lblValore = new JLabel("<html>" + valore + "</html>");
		lblValore.setVerticalAlignment(SwingConstants.TOP);
		lblValore.setBounds(290, y, 560, altezza);
		stileScritta(lblValore);
		add(lblValore);

		y += altezza + 6;
	}

	/** Costruisce la finestra e la mostra. Da chiamare dalla lista dei ristoranti. */
	public static void mostra(FinestraPrincipale finestra, Ristorante r) {
		JDialog dialog = new JDialog(finestra, "Dettagli del ristorante", true);
		dialog.setContentPane(new DialogDettagliRistorante(r, dialog));
		dialog.pack();                           // dimensione = quella preferita del pannello
		dialog.setResizable(false);
		dialog.setLocationRelativeTo(finestra);  // centrata sulla finestra principale
		dialog.setVisible(true);                 // modale: il codice si ferma qui finché non si chiude
	}
}
