package theknife;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class MenuRistoratore extends PannelloStile {

	private static final long serialVersionUID = 1L;

	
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
				finestra.mostra(new SchermataAccedi(finestra));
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
