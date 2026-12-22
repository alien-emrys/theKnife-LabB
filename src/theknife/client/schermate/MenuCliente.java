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
 * Menu del cliente: ristoranti vicini, ricerca, preferiti, proprie recensioni, uscita ed
 * eliminazione dell'account.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class MenuCliente extends PannelloStile {
	/**
	 * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Crea il menu con i suoi pulsanti.
	 *
	 * @param finestra la finestra principale del programma
	 */
	public MenuCliente(FinestraPrincipale finestra) {
		setLayout(null);

		JLabel lblMenuCliente = new JLabel("MENÙ CLIENTE");
		lblMenuCliente.setBounds(372, 52, 440, 69);
		lblMenuCliente.setHorizontalAlignment(SwingConstants.CENTER);
		stileTitolo(lblMenuCliente,ARANCIONE);
		add(lblMenuCliente);

		JButton btnRistorantiVicini = new JButton("Ristoranti vicini a me");
		btnRistorantiVicini.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.mostra(new SchermataRistorantiVicini(finestra,null,null));
			}
		});
		btnRistorantiVicini.setBounds(476, 173, 232, 45);
		stilePulsante(btnRistorantiVicini,VERDE);
		add(btnRistorantiVicini);

		JButton btnCercaRistoranti = new JButton("Cerca ristoranti");
		btnCercaRistoranti.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.mostra(new SchermataRicerca(finestra,null,null));
			}
		});
		btnCercaRistoranti.setBounds(476, 256, 232, 45);
		stilePulsante(btnCercaRistoranti,VERDE);
		add(btnCercaRistoranti);

		JButton btnIMieiPreferiti = new JButton("I miei preferiti");
		btnIMieiPreferiti.setBounds(476, 343, 232, 45);
		stilePulsante(btnIMieiPreferiti,VERDE);
		btnIMieiPreferiti.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.mostra(new SchermataPreferiti(finestra));
			}
		});
		add(btnIMieiPreferiti);

		JButton btnLeMieRecensioni = new JButton("Le mie recensioni");
		btnLeMieRecensioni.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.mostra(new SchermataMieRecensioni(finestra));
			}
		});
		btnLeMieRecensioni.setBounds(476, 430, 232, 45);
		stilePulsante(btnLeMieRecensioni,VERDE);
		add(btnLeMieRecensioni);

		JButton btnEsci = new JButton("Esci");
		btnEsci.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.setUtente(null);
				finestra.mostra(new MenuIniziale(finestra));
			}
		});
		btnEsci.setBounds(476, 517, 232, 45);
		stilePulsante(btnEsci,VERDE);
		add(btnEsci);

		JButton btnEliminaAccount = new JButton("Elimina Account");
		btnEliminaAccount.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				warningEliminaAccount(finestra);
			}
		});
		btnEliminaAccount.setBounds(476, 658, 232, 45);
		stilePulsante(btnEliminaAccount,ARANCIONE);
		add(btnEliminaAccount);
	}
}
