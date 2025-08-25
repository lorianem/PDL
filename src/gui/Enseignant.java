package gui;
import Classe.*;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTabbedPane;
import javax.swing.BoxLayout;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.AbstractAction;
import java.awt.event.ActionEvent;
import javax.swing.Action;

public class Enseignant extends JFrame {

	private JFrame frame;
	private JPanel contentPane;
	private final Action action = new SwingAction();

	/**
	 * Launch the application.
	public

	/**
	 * Create the frame.
	 */
	public Enseignant(Invite enseignant) {
		frame = new JFrame();
		System.out.println(frame);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 676, 501);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.X_AXIS));
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		contentPane.add(tabbedPane);
		
		JPanel Planning = new JPanel();
		tabbedPane.addTab("Emploi du Temps", null, Planning, null);
		
		JPanel Appel = new JPanel();
		tabbedPane.addTab("Faire l'appel", null, Appel, null);
		
		JPanel panel_2 = new JPanel();
		tabbedPane.addTab("Déclarer une Abcence ", null, panel_2, null);
		
		JPanel panel_3 = new JPanel();
		tabbedPane.addTab("Liste des Elèves", null, panel_3, null);
		
		JPanel panel = new JPanel();
		tabbedPane.addTab("Profil", null, panel, null);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Nom : ");
		lblNewLabel.setBounds(218, 39, 75, 14);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel(enseignant.getNom());
		lblNewLabel_1.setBounds(303, 39, 123, 14);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Prénom : ");
		lblNewLabel_1_1.setBounds(218, 64, 64, 14);
		panel.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel(enseignant.getPrenom());
		lblNewLabel_1_1_1.setBounds(303, 64, 139, 14);
		panel.add(lblNewLabel_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("Role : ");
		lblNewLabel_1_1_1_1.setBounds(218, 93, 64, 14);
		panel.add(lblNewLabel_1_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1_1 = new JLabel(enseignant.getTypePersonne().getTypePersonne());
		lblNewLabel_1_1_1_1_1.setBounds(303, 93, 139, 14);
		panel.add(lblNewLabel_1_1_1_1_1);
		
		JButton btnNewButton = new JButton("New button");
		btnNewButton.setAction(action);
		btnNewButton.setBounds(236, 206, 89, 23);
		panel.add(btnNewButton);
		
	}
	
	private class SwingAction extends AbstractAction {
		public SwingAction() {
			putValue(NAME, "Déconnection");
			putValue(SHORT_DESCRIPTION, "Some short description");
		}
		public void actionPerformed(ActionEvent e) {
			Connection ConnectionFrame = new Connection();
			frame.setVisible(false);
			ConnectionFrame.setVisible(true);
			Enseignant.this.dispose();
			
		}
	}
}
