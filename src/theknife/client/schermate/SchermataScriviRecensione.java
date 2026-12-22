/*
 * TheKnife - Laboratorio Interdisciplinare B
 * Salvati Giuseppina, matricola 756443, sede VA
 * Loffredo Emily, matricola 753548, sede VA
 * Beretta Alberto, matricola 754525, sede VA
 */

package theknife.client.schermate;

import theknife.Recensione;
import theknife.Ristorante;
import theknife.client.FinestraPrincipale;
import theknife.client.PannelloStile;
import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.rmi.RemoteException;

/**
 * Schermata per scrivere una recensione o per modificarne una già scritta.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class SchermataScriviRecensione extends PannelloStile {
    /**
     * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Menu a tendina per le stelle.
     */
    private JComboBox<Integer> comboBoxStelle;

    /**
     * Casella per il testo della recensione, che è facoltativo.
     */
    private JTextArea campoTesto;

    /**
     * Scritta con il numero di caratteri usati.
     */
    private JLabel lblCaratteri;

    /**
     * Codice del ristorante da recensire.
     */
    private int idRistorante;

    /**
     * <code>true</code> se si modifica una recensione già scritta, <code>false</code> se è nuova.
     */
    private boolean modifica;

    /**
     * Schermata a cui tornare quando si finisce.
     */
    private JPanel schermataPrecedente;

    /**
     * Crea la schermata per scrivere una nuova recensione.
     *
     * @param finestra la finestra principale del programma
     * @param ristorante il ristorante da recensire
     * @param schermataPrecedente la schermata a cui tornare
     */
    public SchermataScriviRecensione(FinestraPrincipale finestra,
            Ristorante ristorante, JPanel schermataPrecedente) {
        this(finestra, ristorante.getId(), ristorante.getNome(),
                null, schermataPrecedente);
    }

    /**
     * Crea la schermata per modificare una recensione, con i campi già compilati.
     *
     * @param finestra la finestra principale del programma
     * @param recensione la recensione da modificare
     */
    public SchermataScriviRecensione(FinestraPrincipale finestra,
            Recensione recensione) {
        this(finestra, recensione.getIdRistorante(),
                recensione.getNomeRistorante(), recensione, null);
    }

    /**
     * Costruttore usato dagli altri due: crea i componenti della schermata.
     *
     * @param finestra la finestra principale del programma
     * @param idRistorante il codice del ristorante da recensire
     * @param nomeRistorante il nome del ristorante, da mostrare sotto il titolo
     * @param recensione la recensione da modificare, oppure <code>null</code> se è nuova
     * @param schermataPrecedente la schermata a cui tornare, oppure <code>null</code>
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

    /**
     * Aggiorna il numero di caratteri e lo colora di arancione se si superano i 250.
     */
    private void aggiornaContatore() {
        int caratteri = campoTesto.getText().length();

        lblCaratteri.setText(caratteri + "/250 caratteri");
        lblCaratteri.setForeground(caratteri > 250 ? ARANCIONE : VERDE);
    }

    /**
     * Controlla i dati e chiede al server di salvare o modificare la recensione.
     *
     * @param finestra la finestra principale del programma
     */
    private void salvaRecensione(FinestraPrincipale finestra) {
        Integer stelle = (Integer) comboBoxStelle.getSelectedItem();
        String testo = campoTesto.getText().trim();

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

        Recensione recensione = new Recensione(
                cliente, idRistorante, null, stelle,
                testo.isEmpty() ? null : testo, null);

        try {
            boolean salvata;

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

    /**
     * Torna alla schermata da cui si era partiti.
     *
     * @param finestra la finestra principale del programma
     */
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
