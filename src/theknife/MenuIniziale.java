package theknife;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;


public class MenuIniziale extends PannelloStile {

	private static final long serialVersionUID = 1L;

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
				chiediLuogo(finestra);
			}
		});
		btnOspite.setBounds(477, 319, 232, 45);
		stilePulsante(btnOspite, VERDE);
		pannelloPulsanti.add(btnOspite);

	}
	
	// Pop-up di "Continua come ospite": chiede città e nazione
	// e poi apre la schermata dell'ospite.
	private void chiediLuogo(FinestraPrincipale finestra) {

		// Il pop-up contiene una scritta e, sotto, le due caselle.
		JTextField campoCitta = new JTextField(20);
		JTextField campoNazione = new JTextField(20);
		Object[] contenuto = {
				"Indica il luogo in cui ti trovi.\n\nCittà:", campoCitta,
				"Nazione:", campoNazione };

		// Ripete il pop-up finché i dati non sono completi o l'utente rinuncia.
		// Le caselle sono sempre le stesse, quindi quello che ha già scritto resta.
		while (true) {
			int scelta = JOptionPane.showConfirmDialog(finestra, contenuto, "CONTINUA COME OSPITE",
					JOptionPane.OK_CANCEL_OPTION, JOptionPane.QUESTION_MESSAGE);

			// Annulla o X: chiude il pop-up e resta nel menu iniziale.
			if (scelta != JOptionPane.OK_OPTION) {
				return;
			}

			String citta = campoCitta.getText().trim();
			String nazione = campoNazione.getText().trim();

			if (citta.isEmpty() || nazione.isEmpty()) {
				// Manca qualcosa: avvisa e il ciclo riapre il pop-up.
				JOptionPane.showMessageDialog(finestra, "Inserisci sia la città sia la nazione.");
			} else {
				// Dati completi: salva il luogo e apre la schermata dell'ospite.
				finestra.setLuogoOspite(nazione, citta);
				finestra.mostra(new SchermataOspite(finestra));
				return;
			}
		}
	}
}