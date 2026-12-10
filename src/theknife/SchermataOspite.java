package theknife;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class SchermataOspite extends PannelloStile{


	public SchermataOspite(FinestraPrincipale finestra) {
		setLayout(null);
		
		JLabel lblEsploraComeOspite = new JLabel("ESPLORA COME OSPITE");
		lblEsploraComeOspite.setBounds(296, 63, 591, 72);
		lblEsploraComeOspite.setHorizontalAlignment(SwingConstants.CENTER);
		stileTitolo(lblEsploraComeOspite,ARANCIONE);
		add(lblEsploraComeOspite);
		
		JLabel lblInserimento = new JLabel("Luogo: "+finestra.getCittaOspite()+", "+finestra.getNazioneOspite()+".");
		lblInserimento.setHorizontalAlignment(SwingConstants.CENTER);
		lblInserimento.setBounds(303, 169, 578, 30);
		stileScritta(lblInserimento);
		add(lblInserimento);
		
		JButton btnRistorantiVicini = new JButton("Ristoranti vicini a me");
		btnRistorantiVicini.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.mostra(new SchermataRistorantiVicini(finestra));
			}
		});
		btnRistorantiVicini.setBounds(476, 310, 232, 45);
		stilePulsante(btnRistorantiVicini,VERDE);
		add(btnRistorantiVicini);
		
		JButton btnCercaRistoranti = new JButton("Cerca ristoranti");
		btnCercaRistoranti.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.mostra(new SchermataRicerca(finestra));
			}
		});
		btnCercaRistoranti.setBounds(476, 416, 232, 45);
		stilePulsante(btnCercaRistoranti,VERDE);
		add(btnCercaRistoranti);
		
		JButton btnAnnulla = new JButton("TORNA INDIETRO");
		btnAnnulla.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.setLuogoOspite(null, null);
				finestra.mostra(new MenuIniziale(finestra));
			}
		});
		btnAnnulla.setBounds(91, 658, 185, 43);
		stilePulsante(btnAnnulla,ARANCIONE);
		add(btnAnnulla);

	}

}
