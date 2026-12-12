
package theknife;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.rmi.RemoteException;

//per inserire una recensione: new SchermataScriviRecensione(finestra, ristorante, this);
//per modificare una recensione: new SchermataScriviRecensione(finestra, recensione);

public class SchermataScriviRecensione extends PannelloStile {

    private static final long serialVersionUID = 1L;

    private JComboBox<Integer> comboBoxStelle;
    private JTextArea campoTesto;
    private JLabel lblCaratteri;

    private int idRistorante;
    private boolean modifica;
    private JPanel schermataPrecedente;

    //costruttore utilizzato per inserire una nuova recensione
    public SchermataScriviRecensione(FinestraPrincipale finestra,
            Ristorante ristorante, JPanel schermataPrecedente) {

        this(finestra, ristorante.getId(), ristorante.getNome(),
                null, schermataPrecedente);
    }

    //costruttore utilizzato per modificare una recensione esistente
    public SchermataScriviRecensione(FinestraPrincipale finestra,
            Recensione recensione) {

        this(finestra, recensione.getIdRistorante(),
                recensione.getNomeRistorante(), recensione, null);
    }

    //costruttore comune alle due operazioni
    /**
     * @wbp.parser.constructor
     */
    private SchermataScriviRecensione(FinestraPrincipale finestra,
            int idRistorante, String nomeRistorante,
            Recensione recensione, JPanel schermataPrecedente) {

        this.idRistorante = idRistorante;
        this.modifica = recensione != null;
        this.schermataPrecedente = schermataPrecedente;

        setLayout(null);

        JLabel lblTitolo = new JLabel(modifica
                ? "MODIFICA RECENSIONE" : "SCRIVI RECENSIONE");

        lblTitolo.setBounds(242, 52, 700, 69);
        stileTitolo(lblTitolo, ARANCIONE);
        add(lblTitolo);

        JLabel lblRistorante = new JLabel(nomeRistorante);
        lblRistorante.setBounds(242, 130, 700, 40);
        stileScritta(lblRistorante);
        lblRistorante.setForeground(VERDE);
        lblRistorante.setHorizontalAlignment(SwingConstants.CENTER);
        add(lblRistorante);

        JLabel lblStelle = new JLabel("Numero di stelle:");
        lblStelle.setBounds(242, 210, 220, 35);
        stileScritta(lblStelle);
        lblStelle.setForeground(VERDE);
        add(lblStelle);

        comboBoxStelle = new JComboBox<Integer>();
        comboBoxStelle.setModel(new DefaultComboBoxModel<Integer>(
                new Integer[] {1, 2, 3, 4, 5}));
        comboBoxStelle.setBounds(475, 210, 100, 35);
        stileTendina(comboBoxStelle);
        comboBoxStelle.setForeground(VERDE);
        add(comboBoxStelle);

        JLabel lblTesto = new JLabel("Testo della recensione (facoltativo):");
        lblTesto.setBounds(242, 280, 400, 35);
        stileScritta(lblTesto);
        lblTesto.setForeground(VERDE);
        add(lblTesto);

        campoTesto = new JTextArea();
        campoTesto.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        campoTesto.setForeground(VERDE);
        campoTesto.setLineWrap(true);
        campoTesto.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(campoTesto);
        scrollPane.setBounds(242, 325, 700, 230);
        add(scrollPane);

        lblCaratteri = new JLabel("0/250 caratteri");
        lblCaratteri.setBounds(742, 565, 200, 30);
        lblCaratteri.setHorizontalAlignment(SwingConstants.RIGHT);
        stileScritta(lblCaratteri);
        lblCaratteri.setForeground(VERDE);
        add(lblCaratteri);

        //aggiorna il contatore ogni volta che il testo cambia
        campoTesto.getDocument().addDocumentListener(new DocumentListener() {

            public void insertUpdate(DocumentEvent e) {
                aggiornaContatore();
            }

            public void removeUpdate(DocumentEvent e) {
                aggiornaContatore();
            }

            public void changedUpdate(DocumentEvent e) {
                aggiornaContatore();
            }
        });

        //in caso di modifica, mostra i valori della recensione precedente
        if (modifica) {

            comboBoxStelle.setSelectedItem(recensione.getStelle());
            campoTesto.setText(recensione.getTesto());

        } else {

            comboBoxStelle.setSelectedIndex(-1);
        }

        JButton btnAnnulla = new JButton("Annulla");
        btnAnnulla.setBounds(242, 658, 232, 45);
        stilePulsante(btnAnnulla, VERDE);
        btnAnnulla.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                int scelta = JOptionPane.showConfirmDialog(finestra,
                        "Vuoi davvero annullare l'operazione? "
                                + "Le modifiche andranno perse.",
                        "ANNULLA OPERAZIONE",
                        JOptionPane.YES_NO_OPTION,
                        JOptionPane.WARNING_MESSAGE);

                if (scelta == JOptionPane.YES_OPTION) {
                    tornaIndietro(finestra);
                }
            }
        });
        add(btnAnnulla);

        JButton btnConferma = new JButton("Conferma");
        btnConferma.setBounds(710, 658, 232, 45);
        stilePulsante(btnConferma, ARANCIONE);
        btnConferma.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                salvaRecensione(finestra);
            }
        });
        add(btnConferma);
    }

    private void aggiornaContatore() {

        int caratteri = campoTesto.getText().length();

        lblCaratteri.setText(caratteri + "/250 caratteri");
        lblCaratteri.setForeground(caratteri > 250 ? ARANCIONE : VERDE);
    }

    private void salvaRecensione(FinestraPrincipale finestra) {

        Integer stelle = (Integer) comboBoxStelle.getSelectedItem();
        String testo = campoTesto.getText().trim();

        //le stelle sono obbligatorie, il testo è facoltativo
        if (stelle == null) {

            JOptionPane.showMessageDialog(finestra,
                    "Scegli il numero di stelle.");
            return;
        }

        if (testo.length() > 250) {

            JOptionPane.showMessageDialog(finestra,
                    "La recensione non può superare i 250 caratteri.");
            return;
        }

        int scelta = warningConferma(finestra, "");

        if (scelta != JOptionPane.YES_OPTION) {
            return;
        }

        if (finestra.getUtente() == null
                || !"cliente".equals(finestra.getUtente().getRuolo())) {

            JOptionPane.showMessageDialog(finestra,
                    "Devi accedere come cliente.");
            return;
        }

        String cliente = finestra.getUtente().getUsername();

        //se il testo è rimasto vuoto si salva null: la recensione ha solo le stelle
        Recensione recensione = new Recensione(
                cliente, idRistorante, null, stelle,
                testo.isEmpty() ? null : testo, null);

        try {

            boolean salvata;

            // Chiama il metodo RMI corrispondente all'operazione.
            if (modifica) {

                salvata = finestra.getServer().modificaRecensione(recensione);

            } else {

                salvata = finestra.getServer().aggiungiRecensione(recensione);
            }

            if (salvata) {

                JOptionPane.showMessageDialog(finestra,
                        modifica ? "Recensione modificata."
                                : "Recensione inserita.");

                tornaIndietro(finestra);

            } else {

                JOptionPane.showMessageDialog(finestra,
                        modifica
                                ? "Non è stato possibile modificare la recensione."
                                : "Inserimento non riuscito. Potresti aver già recensito il ristorante.",
                        "Errore", JOptionPane.ERROR_MESSAGE);
            }

        } catch (RemoteException e) {

            JOptionPane.showMessageDialog(finestra,
                    "Errore di comunicazione con il server.",
                    "Errore", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void tornaIndietro(FinestraPrincipale finestra) {

        if (modifica) {

            finestra.mostra(new SchermataMieRecensioni(finestra));

        } else if (schermataPrecedente != null) {

            if (schermataPrecedente instanceof SchermataRecensioni) {

                SchermataRecensioni schermata =
                        (SchermataRecensioni) schermataPrecedente;

                schermata.aggiorna(finestra);
            }

            finestra.mostra(schermataPrecedente);

        } else {

            finestra.mostra(new MenuCliente(finestra));
        }
    }
}

