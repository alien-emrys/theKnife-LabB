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
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

/**
 * Menu del ristoratore: inserimento di un ristorante, elenco dei propri ristoranti, uscita ed
 * eliminazione dell'account.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class MenuRistoratore extends PannelloStile {
	/**
	 * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Crea il menu con i suoi pulsanti.
	 *
	 * @param finestra la finestra principale del programma
	 */
	public MenuRistoratore(FinestraPrincipale finestra) {
		setLayout(null);

		JLabel lblMenuRistoratore = new JLabel("MENÙ RISTORATORE");
		lblMenuRistoratore.setBounds(371, 57, 441, 65);
		lblMenuRistoratore.setHorizontalAlignment(SwingConstants.CENTER);
		stileTitolo(lblMenuRistoratore,ARANCIONE);
		add(lblMenuRistoratore);

		JButton btnAggiungiUnRistorante = new JButton("Aggiungi un ristorante");
		btnAggiungiUnRistorante.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.mostra(new SchermataNuovoRistorante(finestra));
			}
		});
		btnAggiungiUnRistorante.setBounds(476, 241, 232, 45);
		stilePulsante(btnAggiungiUnRistorante,VERDE);
		add(btnAggiungiUnRistorante);

		JButton btnIMieiRistoranti = new JButton("I miei ristoranti");
		btnIMieiRistoranti.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.mostra(new SchermataMieiRistoranti(finestra));
			}
		});
		btnIMieiRistoranti.setBounds(476, 334, 232, 45);
		stilePulsante(btnIMieiRistoranti,VERDE);
		add(btnIMieiRistoranti);

		JButton btnEsci = new JButton("Esci");
		btnEsci.setBounds(476, 424, 232, 45);
		stilePulsante(btnEsci,VERDE);
		btnEsci.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.setUtente(null);
				finestra.mostra(new MenuIniziale(finestra));
			}
		});
		add(btnEsci);

		JButton btnEliminaAccount = new JButton("Elimina Account");
		btnEliminaAccount.setBounds(476, 648, 232, 45);
		btnEliminaAccount.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				warningEliminaAccount(finestra);
			}
		});
		stilePulsante(btnEliminaAccount, ARANCIONE);
		add(btnEliminaAccount);
	}
}
