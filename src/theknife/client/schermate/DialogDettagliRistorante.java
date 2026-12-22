/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.client.schermate;

import theknife.Ristorante;
import theknife.client.FinestraPrincipale;
import theknife.client.PannelloStile;
import javax.swing.*;
import java.awt.Dimension;
import java.awt.event.*;

/**
 * Finestra che mostra tutti i dettagli di un ristorante, con il numero di recensioni e la media
 * delle stelle.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class DialogDettagliRistorante extends PannelloStile {
	/**
	 * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Posizione verticale della prossima riga da scrivere.
	 */
	private int y = 90;

	/**
	 * Scrive i dettagli del ristorante e aggiunge il pulsante per chiudere.
	 *
	 * @param r il ristorante da mostrare
	 * @param dialog la finestra che contiene questo pannello
	 */
	public DialogDettagliRistorante(Ristorante r, JDialog dialog) {
		setLayout(null);
		setPreferredSize(new Dimension(900, 600));

		JLabel titolo = new JLabel("DETTAGLI RISTORANTE");
		titolo.setHorizontalAlignment(SwingConstants.CENTER);
		titolo.setBounds(150, 20, 600, 52);
		stileTitolo(titolo, ARANCIONE);
		add(titolo);

		riga("nome", r.getNome(), 28);
		riga("nazione", r.getNazione(), 28);
		riga("città", r.getCitta(), 28);
		riga("indirizzo", r.getIndirizzo(), 56);
		riga("coordinate", r.getLatitudine() + ", " + r.getLongitudine(), 28);
		riga("fascia di prezzo", "€".repeat(r.getFascia()), 28);
		riga("delivery", r.isDelivery() ? "sì" : "no", 28);
		riga("prenotazione online", r.isPrenotazioneOnline() ? "sì" : "no", 28);
		riga("cucine", String.join(", ", r.getCucine()), 56);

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
				dialog.dispose();
			}
		});
		add(btnChiudi);
	}

	/**
	 * Aggiunge una riga con il nome del dato e il suo valore.
	 *
	 * @param etichetta il nome del dato, per esempio "nome" o "cucine"
	 * @param valore il valore da mostrare
	 * @param altezza l'altezza della riga in pixel, maggiore se il testo può andare a capo
	 */
	private void riga(String etichetta, String valore, int altezza) {
		JLabel lblEtichetta = new JLabel(etichetta);
		lblEtichetta.setBounds(60, y, 220, 28);
		stileScritta(lblEtichetta);
		add(lblEtichetta);

		JLabel lblValore = new JLabel("<html>" + valore + "</html>");
		lblValore.setVerticalAlignment(SwingConstants.TOP);
		lblValore.setBounds(290, y, 560, altezza);
		stileScritta(lblValore);
		add(lblValore);

		y += altezza + 6;
	}

	/**
	 * Apre la finestra dei dettagli e aspetta che venga chiusa.
	 *
	 * @param finestra la finestra principale del programma
	 * @param r il ristorante da mostrare
	 */
	public static void mostra(FinestraPrincipale finestra, Ristorante r) {
		JDialog dialog = new JDialog(finestra, "Dettagli del ristorante", true);
		dialog.setContentPane(new DialogDettagliRistorante(r, dialog));
		dialog.pack();
		dialog.setResizable(false);
		dialog.setLocationRelativeTo(finestra);
		dialog.setVisible(true);
	}
}
