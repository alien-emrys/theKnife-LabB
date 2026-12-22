/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.client.schermate;

import theknife.client.FinestraPrincipale;
import theknife.client.PannelloStile;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.event.*;

/**
 * Prima schermata del programma: da qui ci si registra, si accede oppure si continua come ospite.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class MenuIniziale extends PannelloStile {
	/**
	 * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
	 */
	private static final long serialVersionUID = 1L;

	/**
	 * Crea il menu con i suoi pulsanti.
	 *
	 * @param finestra la finestra principale del programma
	 */
	public MenuIniziale(FinestraPrincipale finestra) {
		setLayout(null);

		JLabel lblTitolo = new JLabel("");
		lblTitolo.setBounds(0, 35, 1186, 206);
		lblTitolo.setBorder(new EmptyBorder(30, 0, 0, 0));
		lblTitolo.setHorizontalAlignment(SwingConstants.CENTER);
		lblTitolo.setIcon(new ImageIcon(MenuIniziale.class.getResource("/immagini/titolo.png")));
		add(lblTitolo);

		JPanel pannelloPulsanti = new JPanel();
		pannelloPulsanti.setBounds(0, 239, 1186, 497);
		pannelloPulsanti.setOpaque(false);
		add(pannelloPulsanti);
		pannelloPulsanti.setLayout(null);

		JButton btnRegistrati = new JButton("Registrati");
		btnRegistrati.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				 finestra.mostra(new SchermataRegistrazione(finestra));
			}
		});

		btnRegistrati.setBounds(477, 100, 232, 45);
		stilePulsante(btnRegistrati, ARANCIONE);
		pannelloPulsanti.add(btnRegistrati);

		JButton btnAccedi = new JButton("Accedi");
		btnAccedi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.mostra(new SchermataAccedi(finestra));
			}
		});

		btnAccedi.setBounds(477, 207, 232, 45);
		stilePulsante(btnAccedi, VERDE);
		pannelloPulsanti.add(btnAccedi);

		JButton btnOspite = new JButton("Continua come ospite");
		btnOspite.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.mostra(new SchermataOspite(finestra,null,null));
			}
		});
		btnOspite.setBounds(477, 319, 232, 45);
		stilePulsante(btnOspite, VERDE);
		pannelloPulsanti.add(btnOspite);
	}
}
