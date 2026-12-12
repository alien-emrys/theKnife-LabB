
package theknife;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;

public class SchermataRecensioni extends PannelloStile {

    private static final long serialVersionUID = 1L;

    private JTable tabella;
    private DefaultTableModel modello;
    private JLabel lblRiepilogo;

    private List<Recensione> recensioni = new ArrayList<>();

    private Ristorante ristorante;
    private boolean proprietario;

    public SchermataRecensioni(FinestraPrincipale finestra,
            Ristorante ristorante, JPanel schermataPrecedente) {

        this.ristorante = ristorante;

        setLayout(null);

        //controlla se l'utente collegato è il proprietario del ristorante
        Utente utente = finestra == null ? null : finestra.getUtente();

        proprietario = utente != null
                && "ristoratore".equals(utente.getRuolo())
                && utente.getUsername().equalsIgnoreCase(
                        ristorante.getProprietario());

        JLabel lblTitolo = new JLabel("RECENSIONI");
        lblTitolo.setBounds(242, 52, 700, 69);
        stileTitolo(lblTitolo, ARANCIONE);
        add(lblTitolo);

        JLabel lblRistorante = new JLabel(ristorante.getNome());
        lblRistorante.setBounds(242, 125, 700, 35);
        stileScritta(lblRistorante);
        lblRistorante.setForeground(VERDE);
        lblRistorante.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblRistorante);

        lblRiepilogo = new JLabel("");
        lblRiepilogo.setBounds(242, 165, 700, 35);
        stileScritta(lblRiepilogo);
        lblRiepilogo.setForeground(VERDE);
        lblRiepilogo.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblRiepilogo);

        modello = new DefaultTableModel(new String[] {"Cliente", "Stelle", "Recensione", "Risposta"}, 0) {
            private static final long serialVersionUID = 1L;


            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabella = new JTable(modello);
        tabella.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        tabella.setForeground(VERDE);
        tabella.setRowHeight(35);
        tabella.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabella.getTableHeader().setReorderingAllowed(false);
        tabella.getTableHeader().setForeground(VERDE);

        tabella.getColumnModel().getColumn(0).setPreferredWidth(150);
        tabella.getColumnModel().getColumn(1).setPreferredWidth(60);
        tabella.getColumnModel().getColumn(2).setPreferredWidth(395);
        tabella.getColumnModel().getColumn(3).setPreferredWidth(395);

        JScrollPane scrollPane = new JScrollPane(tabella);
        stileTabella(tabella, scrollPane);
        scrollPane.setBounds(92, 220, 1000, 385);
        add(scrollPane);

        JButton btnIndietro = new JButton("INDIETRO");
        btnIndietro.setBounds(92, 658, 232, 45);
        stilePulsante(btnIndietro, VERDE);
        btnIndietro.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                finestra.mostra(schermataPrecedente);
            }
        });
        add(btnIndietro);

        // Pulsanti del proprietario: Rispondi, Modifica risposta ed Elimina risposta,
        // in fila con INDIETRO (stessa larghezza e stessa distanza tra uno e l'altro).
        JButton btnRispondi = new JButton("Rispondi");
        btnRispondi.setBounds(348, 658, 232, 45);
        stilePulsante(btnRispondi, VERDE);
        btnRispondi.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                rispondi(finestra);
            }
        });
        btnRispondi.setVisible(proprietario);
        add(btnRispondi);

        JButton btnModificaRisposta = new JButton("Modifica risposta");
        btnModificaRisposta.setBounds(604, 658, 232, 45);
        stilePulsante(btnModificaRisposta, VERDE);
        btnModificaRisposta.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                modificaRisposta(finestra);
            }
        });
        btnModificaRisposta.setVisible(proprietario);
        add(btnModificaRisposta);

        JButton btnEliminaRisposta = new JButton("Elimina risposta");
        btnEliminaRisposta.setBounds(860, 658, 232, 45);
        stilePulsante(btnEliminaRisposta, ARANCIONE);
        btnEliminaRisposta.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                eliminaRisposta(finestra);
            }
        });
        btnEliminaRisposta.setVisible(proprietario);
        add(btnEliminaRisposta);

        JButton btnScriviRecensione = new JButton("Scrivi recensione");
        btnScriviRecensione.setBounds(860, 658, 232, 45);
        stilePulsante(btnScriviRecensione, ARANCIONE);
        btnScriviRecensione.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                // Se il cliente ha già recensito questo ristorante non può scriverne un'altra:
                // la può solo modificare da "Le mie recensioni".
                String username = finestra.getUtente().getUsername();
                for (Recensione r : recensioni) {
                    if (r.getCliente().equalsIgnoreCase(username)) {
                        JOptionPane.showMessageDialog(finestra,
                                "Hai già recensito questo ristorante.\nPuoi modificare la tua recensione da \"Le mie recensioni\".");
                        return;
                    }
                }
                finestra.mostra(new SchermataScriviRecensione(
                        finestra, ristorante, SchermataRecensioni.this));
            }
        });

        btnScriviRecensione.setVisible(utente != null
                && "cliente".equals(utente.getRuolo()));

        add(btnScriviRecensione);

        caricaRecensioni(finestra);
    }

    //recupera le recensioni del ristorante e aggiorna la tabella
    private void caricaRecensioni(FinestraPrincipale finestra) {

        if (finestra == null) {
            return;
        }

        try {

            recensioni = finestra.getServer().visualizzaRecensioni(
                    ristorante.getId());

            modello.setRowCount(0);

            int sommaStelle = 0;

            for (Recensione recensione : recensioni) {

            	// L'ospite vede le recensioni in forma anonima
            	// chi ha fatto l'accesso vede chi le ha scritte.
            	String cliente = (finestra.getUtente() != null)
            	        ? recensione.getCliente() : "Anonimo";

                modello.addRow(new Object[] {
                        cliente,
                        recensione.getStelle() + "/5",
                        recensione.getTesto(),
                        recensione.getRisposta() == null
                                ? "Nessuna risposta"
                                : recensione.getRisposta()
                });

                sommaStelle += recensione.getStelle();
            }

            if (recensioni.isEmpty()) {

                lblRiepilogo.setText("Nessuna recensione");

            } else {

                double media = (double) sommaStelle / recensioni.size();

                lblRiepilogo.setText(
                        "Media stelle: " + String.format("%.1f", media)
                                + "/5 - Numero recensioni: "
                                + recensioni.size());
            }

        } catch (RemoteException e) {

            JOptionPane.showMessageDialog(finestra,
                    "Errore di comunicazione con il server.",
                    "Errore", JOptionPane.ERROR_MESSAGE);
        }
    }

    private Recensione selezionaRecensione(FinestraPrincipale finestra) {

        int riga = tabella.getSelectedRow();

        if (riga == -1) {

            JOptionPane.showMessageDialog(finestra,
                    "Seleziona prima una recensione.");
            return null;
        }

        return recensioni.get(tabella.convertRowIndexToModel(riga));
    }

    //permette al proprietario di rispondere alla recensione selezionata
    private void rispondi(FinestraPrincipale finestra) {

        if (!proprietario) {
            return;
        }

        Recensione recensione = selezionaRecensione(finestra);

        if (recensione == null) {
            return;
        }

        //il ristoratore può inserire una sola risposta per recensione
        if (recensione.getRisposta() != null) {

            JOptionPane.showMessageDialog(finestra,
                    "Hai già risposto a questa recensione.\nPer cambiarla usa \"Modifica risposta\".");
            return;
        }

        String testo = chiediRisposta(finestra, "", "RISPONDI ALLA RECENSIONE");

        //null: il ristoratore ha premuto Annulla
        if (testo == null) {
            return;
        }

        try {

            String username = finestra.getUtente().getUsername();

            boolean inserita = finestra.getServer().rispostaRecensioni(
                    username, recensione.getCliente(),
                    ristorante.getId(), testo);

            if (inserita) {

                JOptionPane.showMessageDialog(finestra,
                        "Risposta inserita.");

                caricaRecensioni(finestra);

            } else {

                JOptionPane.showMessageDialog(finestra,
                        "Non è stato possibile inserire la risposta.",
                        "Errore", JOptionPane.ERROR_MESSAGE);
            }

        } catch (RemoteException e) {

            JOptionPane.showMessageDialog(finestra,
                    "Errore di comunicazione con il server.",
                    "Errore", JOptionPane.ERROR_MESSAGE);
        }
    }

    //permette al proprietario di cambiare il testo di una risposta già data
    private void modificaRisposta(FinestraPrincipale finestra) {

        if (!proprietario) {
            return;
        }

        Recensione recensione = selezionaRecensione(finestra);

        if (recensione == null) {
            return;
        }

        //si può modificare solo una risposta che esiste già
        if (recensione.getRisposta() == null) {

            JOptionPane.showMessageDialog(finestra,
                    "Questa recensione non ha ancora una risposta.\nPer scriverla usa \"Rispondi\".");
            return;
        }

        //il pop-up parte con il testo attuale della risposta, da correggere
        String testo = chiediRisposta(finestra, recensione.getRisposta(), "MODIFICA RISPOSTA");

        //null: il ristoratore ha premuto Annulla
        if (testo == null) {
            return;
        }

        try {

            String username = finestra.getUtente().getUsername();

            boolean modificata = finestra.getServer().modificaRisposta(
                    username, recensione.getCliente(),
                    ristorante.getId(), testo);

            if (modificata) {

                JOptionPane.showMessageDialog(finestra,
                        "Risposta modificata.");

                caricaRecensioni(finestra);

            } else {

                JOptionPane.showMessageDialog(finestra,
                        "Non è stato possibile modificare la risposta.",
                        "Errore", JOptionPane.ERROR_MESSAGE);
            }

        } catch (RemoteException e) {

            JOptionPane.showMessageDialog(finestra,
                    "Errore di comunicazione con il server.",
                    "Errore", JOptionPane.ERROR_MESSAGE);
        }
    }

    //pop-up in cui il ristoratore scrive (o corregge) il testo di una risposta.
    //Ripete la richiesta finché il testo non ha da 1 a 250 caratteri;
    //restituisce il testo scritto, oppure null se il ristoratore preme Annulla.
    private String chiediRisposta(FinestraPrincipale finestra, String testoIniziale, String titolo) {

        JTextArea campoRisposta = new JTextArea(5, 35);
        campoRisposta.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        campoRisposta.setForeground(VERDE);
        campoRisposta.setLineWrap(true);
        campoRisposta.setWrapStyleWord(true);
        campoRisposta.setText(testoIniziale);

        Object[] contenuto = {
                "Inserisci la risposta (massimo 250 caratteri):",
                new JScrollPane(campoRisposta)
        };

        while (true) {

            int scelta = JOptionPane.showConfirmDialog(finestra,
                    contenuto, titolo,
                    JOptionPane.OK_CANCEL_OPTION,
                    JOptionPane.QUESTION_MESSAGE);

            if (scelta != JOptionPane.OK_OPTION) {
                return null;
            }

            String testo = campoRisposta.getText().trim();

            if (testo.isEmpty() || testo.length() > 250) {

                JOptionPane.showMessageDialog(finestra,
                        "Inserisci una risposta da 1 a 250 caratteri.");

            } else {

                return testo;
            }
        }
    }

    //elimina solamente la risposta, non la recensione del cliente
    private void eliminaRisposta(FinestraPrincipale finestra) {

        if (!proprietario) {
            return;
        }

        Recensione recensione = selezionaRecensione(finestra);

        if (recensione == null) {
            return;
        }

        if (recensione.getRisposta() == null) {

            JOptionPane.showMessageDialog(finestra,
                    "Questa recensione non ha ancora una risposta.");
            return;
        }

        int scelta = warningConferma(finestra,
                "La risposta verrà eliminata definitivamente.");

        if (scelta != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            String username = finestra.getUtente().getUsername();

            boolean eliminata = finestra.getServer().eliminaRisposta(
                    username, recensione.getCliente(), ristorante.getId());

            if (eliminata) {

                JOptionPane.showMessageDialog(finestra,
                        "Risposta eliminata.");

                caricaRecensioni(finestra);

            } else {

                JOptionPane.showMessageDialog(finestra,
                        "Non è stato possibile eliminare la risposta.",
                        "Errore", JOptionPane.ERROR_MESSAGE);
            }

        } catch (RemoteException e) {

            JOptionPane.showMessageDialog(finestra,
                    "Errore di comunicazione con il server.",
                    "Errore", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    //aggiorna le recensioni visualizzate nella schermata
    public void aggiorna(FinestraPrincipale finestra) {
        caricaRecensioni(finestra);
    }
}

