package theknife;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.*;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;


public class SchermataPreferiti extends PannelloStile {

	private static final long serialVersionUID = 1L;

	private JTable tabella;
	private DefaultTableModel modelloTabella;
	private JLabel lblEsito;

	private List<Ristorante> preferiti = new ArrayList<>();

	public SchermataPreferiti(FinestraPrincipale finestra) {
		setLayout(null);

		JLabel titolo = new JLabel("I MIEI PREFERITI");
		titolo.setHorizontalAlignment(SwingConstants.CENTER);
		titolo.setBounds(321, 40, 541, 52);
		stileTitolo(titolo, ARANCIONE);
		add(titolo);

		JLabel lblIstruzioni = new JLabel("seleziona un ristorante dalla tabella.");
		lblIstruzioni.setHorizontalAlignment(SwingConstants.CENTER);
		lblIstruzioni.setBounds(303, 120, 578, 35);
		stileScritta(lblIstruzioni);
		add(lblIstruzioni);

		modelloTabella = new DefaultTableModel(
				new String[] {"nome", "città", "indirizzo", "fascia", "delivery", "prenotazione"}, 0) {
			private static final long serialVersionUID = 1L;

			@Override
			public boolean isCellEditable(int riga, int colonna) {
				return false;
			}
		};
		tabella = new JTable(modelloTabella);

		JScrollPane scroll = new JScrollPane(tabella);
		stileTabella(tabella, scroll);
		scroll.setBounds(76, 190, 1027, 400);
		add(scroll);

		lblEsito = new JLabel("");
		lblEsito.setHorizontalAlignment(SwingConstants.CENTER);
		lblEsito.setBounds(303, 605, 578, 30);
		stileScritta(lblEsito);
		add(lblEsito);

		JButton btnIndietro = new JButton("INDIETRO");
		btnIndietro.setBounds(76, 661, 185, 43);
		stilePulsante(btnIndietro, VERDE);
		btnIndietro.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				finestra.mostra(new MenuCliente(finestra));
			}
		});
		add(btnIndietro);

		JButton btnRimuovi = new JButton("RIMUOVI");
		btnRimuovi.setBounds(357, 661, 185, 43);
		stilePulsante(btnRimuovi, ARANCIONE);
		btnRimuovi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				rimuovi(finestra);
			}
		});
		add(btnRimuovi);

		JButton btnRecensioni = new JButton("RECENSIONI");
		btnRecensioni.setBounds(637, 661, 185, 43);
		stilePulsante(btnRecensioni, VERDE);
		btnRecensioni.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				Ristorante r = ristoranteSelezionato(finestra);
				if (r == null) {
					return;
				}
				
				finestra.mostra(new SchermataRecensioni(finestra, r, SchermataPreferiti.this));
			}
		});
		add(btnRecensioni);

		JButton btnDettagli = new JButton("DETTAGLI");
		btnDettagli.setBounds(918, 661, 185, 43);
		stilePulsante(btnDettagli, VERDE);
		btnDettagli.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				mostraDettagli(finestra);
			}
		});
		add(btnDettagli);

		caricaPreferiti(finestra);
	}


	private void caricaPreferiti(FinestraPrincipale finestra) {


		try {
			String cliente = finestra.getUtente().getUsername();
			preferiti = finestra.getServer().visualizzaPreferiti(cliente);
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
			return;
		}

		
		modelloTabella.setRowCount(0);
		for (Ristorante r : preferiti) {
			modelloTabella.addRow(new Object[] {
					r.getNome(), r.getCitta(), r.getIndirizzo(),
					"€".repeat(r.getFascia()),            // fascia 3 -> "€€€"
					r.isDelivery() ? "sì" : "no",
					r.isPrenotazioneOnline() ? "sì" : "no" });
		}

		
		if (preferiti.isEmpty()) {
			lblEsito.setText("non hai ancora ristoranti preferiti.");
		} else {
			lblEsito.setText("ristoranti preferiti: " + preferiti.size());
		}
	}

	
	private Ristorante ristoranteSelezionato(FinestraPrincipale finestra) {
		int riga = tabella.getSelectedRow();   // -1 se nessuna riga è selezionata
		if (riga < 0) {
			JOptionPane.showMessageDialog(finestra, "Seleziona prima un ristorante dalla tabella.");
			return null;
		}
		return preferiti.get(riga);
	}

	
	private void rimuovi(FinestraPrincipale finestra) {
		Ristorante r = ristoranteSelezionato(finestra);
		if (r == null) {
			return;
		}

		int scelta = warningConferma(finestra, "\"" + r.getNome() + "\" verrà tolto dai preferiti.");
		if (scelta != JOptionPane.YES_OPTION) {
			return;
		}

		try {
			String cliente = finestra.getUtente().getUsername();
			if (finestra.getServer().rimuoviPreferito(cliente, r.getId())) {
				// Ricarica la tabella: il ristorante tolto non c'è più.
				caricaPreferiti(finestra);
			} else {
				JOptionPane.showMessageDialog(finestra, "Il ristorante non era più tra i preferiti.");
				caricaPreferiti(finestra);
			}
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
		}
	}

	
	private void mostraDettagli(FinestraPrincipale finestra) {
		Ristorante selezionato = ristoranteSelezionato(finestra);
		if (selezionato == null) {
			return;
		}
		try {
			
			Ristorante r = finestra.getServer().visualizzaRistorante(selezionato.getId());
			if (r == null) {
				JOptionPane.showMessageDialog(finestra, "Il ristorante non esiste più.");
				return;
			}
			DialogDettagliRistorante.mostra(finestra, r);
		} catch (RemoteException ex) {
			JOptionPane.showMessageDialog(finestra, "Errore di comunicazione con il server.",
					"Errore", JOptionPane.ERROR_MESSAGE);
		}
	}
}