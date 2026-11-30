package theknife;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import java.awt.Color;
import java.awt.Font;
import javax.swing.ImageIcon;
import javax.swing.border.EmptyBorder;
import java.awt.GridBagLayout;
import javax.swing.JButton;
import java.awt.GridBagConstraints;
import java.awt.Dimension;
import java.awt.Insets;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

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
		
		JButton btnRegistrati = new JButton("Registrati");
		btnRegistrati.setBounds(483, 100, 220, 45);
		btnRegistrati.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				
				 finestra.mostra(new SchermataRegistrazione(finestra));
			}
		});
		pannelloPulsanti.setLayout(null);
		btnRegistrati.setFont(new Font("Tw Cen MT", Font.BOLD, 20));
		btnRegistrati.setPreferredSize(new Dimension(200, 45));
		pannelloPulsanti.add(btnRegistrati);
		
		btnRegistrati.setBackground(new Color(0xED351A));
		btnRegistrati.setForeground(Color.WHITE);
		
		btnRegistrati.setContentAreaFilled(false);
		btnRegistrati.setOpaque(true);
		
		btnRegistrati.setBorderPainted(false);
		btnRegistrati.setFocusPainted(false);
		
		JButton btnAccedi = new JButton("Accedi");
		btnAccedi.setBounds(483, 207, 220, 45);
		btnAccedi.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnAccedi.setPreferredSize(new Dimension(200, 45));
		btnAccedi.setForeground(Color.WHITE);
		btnAccedi.setFont(new Font("Tw Cen MT", Font.BOLD, 20));
		btnAccedi.setFocusPainted(false);
		btnAccedi.setContentAreaFilled(false);
		btnAccedi.setOpaque(true);
		btnAccedi.setBorderPainted(false);
		btnAccedi.setBackground(new Color(0x004740));
		pannelloPulsanti.add(btnAccedi);
		
		JButton btnOspite = new JButton("Continua come ospite\r\n");
		btnOspite.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
			}
		});
		btnOspite.setPreferredSize(new Dimension(200, 45));
		btnOspite.setForeground(Color.WHITE);
		btnOspite.setFont(new Font("Tw Cen MT", Font.BOLD, 20));
		btnOspite.setFocusPainted(false);
		btnOspite.setContentAreaFilled(false);
		btnOspite.setOpaque(true);
		btnOspite.setBorderPainted(false);
		btnOspite.setBackground(new Color(0, 71, 64));
		btnOspite.setBounds(483, 312, 220, 45);
		pannelloPulsanti.add(btnOspite);
		
		animaPulsante(btnRegistrati);
		animaPulsante(btnAccedi);
		animaPulsante(btnOspite);

	}
}