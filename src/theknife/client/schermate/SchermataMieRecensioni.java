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
import javax.swing.table.DefaultTableModel;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.List;

/**
 * Schermata con le recensioni scritte dal cliente, che da qui può modificarle o eliminarle.
 *
 * @author Giuseppina Salvati
 * @author Emily Loffredo
 * @author Alberto Beretta
 */
public class SchermataMieRecensioni extends PannelloStile {
    /**
     * Versione della classe, usata da Java quando trasforma gli oggetti in byte.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Tabella con le recensioni.
     */
    private JTable tabella;

    /**
     * Righe mostrate nella tabella.
     */
    private DefaultTableModel modello;

    /**
     * Recensioni nello stesso ordine delle righe della tabella.
     */
    private List<Recensione> recensioni = new ArrayList<>();

    /**
     * Crea la schermata e carica le recensioni del cliente.
     *
     * @param finestra la finestra principale del programma
     */
    public SchermataMieRecensioni(FinestraPrincipale finestra) {
        setLayout(null);

        JLabel lblTitolo = new JLabel("LE MIE RECENSIONI");
        lblTitolo.setBounds(242, 52, 700, 69);
        stileTitolo(lblTitolo, ARANCIONE);
        add(lblTitolo);

        JLabel lblSeleziona = new JLabel("Seleziona una recensione");
        lblSeleziona.setBounds(92, 145, 500, 30);
        stileScritta(lblSeleziona);
        lblSeleziona.setForeground(VERDE);
        add(lblSeleziona);

        modello = new DefaultTableModel(new String[] {"Ristorante", "Stelle", "Recensione", "Risposta"}, 0) {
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

        tabella.getColumnModel().getColumn(0).setPreferredWidth(200);
        tabella.getColumnModel().getColumn(1).setPreferredWidth(60);
        tabella.getColumnModel().getColumn(2).setPreferredWidth(370);
        tabella.getColumnModel().getColumn(3).setPreferredWidth(370);

        JScrollPane scrollPane = new JScrollPane(tabella);
        stileTabella(tabella, scrollPane);
        scrollPane.setBounds(92, 185, 1000, 420);
        add(scrollPane);

        JButton btnIndietro = new JButton("INDIETRO");
        btnIndietro.setBounds(92, 658, 232, 45);
        stilePulsante(btnIndietro, VERDE);
        btnIndietro.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                finestra.mostra(new MenuCliente(finestra));
            }
        });
        add(btnIndietro);

        JButton btnModifica = new JButton("Modifica");
        btnModifica.setBounds(618, 658, 232, 45);
        stilePulsante(btnModifica, VERDE);
        btnModifica.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Recensione recensione = selezionaRecensione(finestra);

                if (recensione != null) {
                    finestra.mostra(new SchermataScriviRecensione(
                            finestra, recensione));
                }
            }
        });
        add(btnModifica);

        JButton btnElimina = new JButton("Elimina");
        btnElimina.setBounds(860, 658, 232, 45);
        stilePulsante(btnElimina, ARANCIONE);
        btnElimina.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                eliminaRecensione(finestra);
            }
        });
        add(btnElimina);

        caricaRecensioni(finestra);
    }

    /**
     * Chiede al server le recensioni del cliente e riempie la tabella.
     *
     * @param finestra la finestra principale del programma
     */
    private void caricaRecensioni(FinestraPrincipale finestra) {
        if (finestra == null || finestra.getUtente() == null) {
            return;
        }

        try {
            String cliente = finestra.getUtente().getUsername();

            recensioni = finestra.getServer().recensioniCliente(cliente);

            modello.setRowCount(0);

            for (Recensione recensione : recensioni) {
                modello.addRow(new Object[] {
                        recensione.getNomeRistorante(),
                        recensione.getStelle() + "/5",
                        recensione.getTesto(),
                        recensione.getRisposta() == null
                                ? "Nessuna risposta"
                                : recensione.getRisposta()
                });
            }
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(finestra,
                    "Errore di comunicazione con il server.",
                    "Errore", JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Trova la recensione selezionata nella tabella. Se non c'è, avvisa l'utente.
     *
     * @param finestra la finestra principale del programma
     * @return la recensione selezionata, oppure <code>null</code>
     */
    private Recensione selezionaRecensione(FinestraPrincipale finestra) {
        int riga = tabella.getSelectedRow();

        if (riga == -1) {
            JOptionPane.showMessageDialog(finestra,
                    "Seleziona prima una recensione.");
            return null;
        }

        return recensioni.get(tabella.convertRowIndexToModel(riga));
    }

    /**
     * Elimina la recensione selezionata, dopo aver chiesto conferma.
     *
     * @param finestra la finestra principale del programma
     */
    private void eliminaRecensione(FinestraPrincipale finestra) {
        Recensione recensione = selezionaRecensione(finestra);

        if (recensione == null) {
            return;
        }

        int scelta = warningConferma(finestra,
                "La recensione verrà eliminata definitivamente.");

        if (scelta != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            String cliente = finestra.getUtente().getUsername();

            boolean eliminata = finestra.getServer().eliminaRecensione(
                    cliente, recensione.getIdRistorante());

            if (eliminata) {
                JOptionPane.showMessageDialog(finestra,
                        "Recensione eliminata.");

                caricaRecensioni(finestra);
            } else {
                JOptionPane.showMessageDialog(finestra,
                        "Non è stato possibile eliminare la recensione.",
                        "Errore", JOptionPane.ERROR_MESSAGE);
            }
        } catch (RemoteException e) {
            JOptionPane.showMessageDialog(finestra,
                    "Errore di comunicazione con il server.",
                    "Errore", JOptionPane.ERROR_MESSAGE);
        }
    }
}
