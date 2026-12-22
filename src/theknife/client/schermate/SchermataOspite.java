/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.client.schermate;

import theknife.client.FinestraPrincipale;
import theknife.client.PannelloStile;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;

/**
 * Schermata in cui l'ospite indica dove si trova, prima di vedere i ristoranti vicini o di cercare.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class SchermataOspite extends PannelloStile{
	/**
	 * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Campo per la nazione.
	 */
	private JTextField nazione;

	/**
	 * Campo per la città.
	 */
	private JTextField citta;

	/**
	 * Crea la schermata. I due campi partono già compilati quando l'ospite torna indietro da
	 * un'altra schermata.
	 *
	 * @param finestra la finestra principale del programma
	 * @param ospiteNazione la nazione da scrivere nel campo, oppure <code>null</code>
	 * @param ospiteCitta la città da scrivere nel campo, oppure <code>null</code>
	 */
	public SchermataOspite(FinestraPrincipale finestra, String ospiteNazione, String ospiteCitta) {
		setLayout(null);

		JLabel lblEsploraComeOspite = new JLabel("ESPLORA COME OSPITE");
		lblEsploraComeOspite.setBounds(296, 63, 591, 72);
		lblEsploraComeOspite.setHorizontalAlignment(SwingConstants.CENTER);
		stileTitolo(lblEsploraComeOspite,ARANCIONE);
		add(lblEsploraComeOspite);

		JLabel lblInserisciIlLuogo = new JLabel("inserisci il luogo in cui ti trovi:");
		lblInserisciIlLuogo.setHorizontalAlignment(SwingConstants.CENTER);
		lblInserisciIlLuogo.setBounds(303, 147, 578, 30);
		stileScritta(lblInserisciIlLuogo);
		add(lblInserisciIlLuogo);

		JLabel lblCitta = new JLabel("Città*");
		lblCitta.setBounds(628, 235, 60, 35);
		stileScritta(lblCitta);

		add(lblCitta);

		JLabel lblNazione = new JLabel("Nazione*");
		lblNazione.setBounds(233, 235, 87, 35);
		stileScritta(lblNazione);
		add(lblNazione);

		JButton btnRistorantiVicini = new JButton("Ristoranti vicini a me");
		btnRistorantiVicini.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (nazione.getText().trim().isEmpty() || citta.getText().trim().isEmpty()) {
					JOptionPane.showMessageDialog(finestra, "Inserisci la nazione e la città.");
					return;
				}
				if (controlloSintassi(finestra, "La nazione", nazione.getText().trim(), true)
						|| controlloSintassi(finestra, "La città", citta.getText().trim(), true)) {
					return;
				}
				finestra.mostra(new SchermataRistorantiVicini(finestra, nazione.getText().trim(), citta.getText().trim()));
			}
		});
		btnRistorantiVicini.setBounds(476, 339, 232, 45);
		stilePulsante(btnRistorantiVicini,VERDE);
		add(btnRistorantiVicini);

		JButton btnCercaRistoranti = new JButton("Cerca ristoranti");
		btnCercaRistoranti.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				if (nazione.getText().trim().isEmpty() || citta.getText().trim().isEmpty()) {
					JOptionPane.showMessageDialog(finestra, "Inserisci la nazione e la città.");
					return;
				}
				if (controlloSintassi(finestra, "La nazione", nazione.getText().trim(), true)
						|| controlloSintassi(finestra, "La città", citta.getText().trim(), true)) {
					return;
				}
				finestra.mostra(new SchermataRicerca(finestra, nazione.getText().trim(), citta.getText().trim()));
			}
		});
		btnCercaRistoranti.setBounds(476, 445, 232, 45);
		stilePulsante(btnCercaRistoranti,VERDE);
		add(btnCercaRistoranti);

		JButton btnAnnulla = new JButton("TORNA INDIETRO");
		btnAnnulla.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.mostra(new MenuIniziale(finestra));
			}
		});
		btnAnnulla.setBounds(91, 658, 185, 43);
		stilePulsante(btnAnnulla,VERDE);
		add(btnAnnulla);

		nazione = new JTextField();
		nazione.setColumns(10);
		nazione.setBounds(338, 235, 224, 35);
		stileCampo(nazione);
		add(nazione);

		citta = new JTextField();
		citta.setColumns(10);
		citta.setBounds(703, 235, 224, 35);
		stileCampo(citta);
		add(citta);

		nazione.setText(ospiteNazione);
		citta.setText(ospiteCitta);

		JLabel lblICampiContrassegnati = new JLabel("i campi contrassegnati da (*) sono obbligatori.");
		lblICampiContrassegnati.setHorizontalAlignment(SwingConstants.CENTER);
		lblICampiContrassegnati.setBounds(303, 577, 578, 30);
		stileScritta(lblICampiContrassegnati);
		add(lblICampiContrassegnati);
	}
}
