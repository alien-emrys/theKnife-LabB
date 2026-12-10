package theknife;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.JTextField;

public class SchermataOspite extends PannelloStile{

	private static final long serialVersionUID = 1L;
	private JTextField nazione;
	private JTextField citta;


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
		
		// Se l'ospite torna indietro da una ricerca, rimette il luogo che aveva scritto.
		// Dal menu iniziale arrivano null e i campi restano vuoti.
		nazione.setText(ospiteNazione);
		citta.setText(ospiteCitta);
		
		JLabel lblICampiContrassegnati = new JLabel("i campi contrassegnati da (*) sono obbligatori.");
		lblICampiContrassegnati.setHorizontalAlignment(SwingConstants.CENTER);
		lblICampiContrassegnati.setBounds(303, 577, 578, 30);
		stileScritta(lblICampiContrassegnati);
		add(lblICampiContrassegnati);

	}
}
