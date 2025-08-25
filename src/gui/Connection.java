package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.BorderLayout;
import javax.swing.BoxLayout;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.FlowLayout;
import java.awt.Component;
import java.awt.GridLayout;
//import net.miginfocom.swing.MigLayout;
import javax.swing.JMenuBar;
import javax.swing.GroupLayout;
import javax.swing.GroupLayout.Alignment;
import javax.swing.JScrollPane;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import com.jgoodies.forms.layout.FormLayout;
import com.jgoodies.forms.layout.ColumnSpec;
import com.jgoodies.forms.layout.FormSpecs;
import com.jgoodies.forms.layout.RowSpec;

import Classe.Invite;
import DAO.InviteDAO;

import javax.swing.SpringLayout;
import javax.swing.border.CompoundBorder;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import java.awt.Color;
import javax.swing.JCheckBox;
import javax.swing.JPasswordField;
import javax.swing.AbstractAction;
import javax.swing.Action;
import gui.*;

public class Connection {

	private JFrame frame;
	private JTextField Identifiant;
	private JTextField mdp;
	private JLabel errConnection;
	Enseignant enseignantFrame;
	//private final Action action = new Action();

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Connection window = new Connection();
					window.frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Connection() {
		initialize();
	}
	
	

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frame = new JFrame();
		frame.setBounds(100, 100, 755, 491);
		frame.setTitle("Connection");
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.getContentPane().setLayout(new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
		
		JPanel panel = new JPanel();
		frame.getContentPane().add(panel);
		panel.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		JLabel lblNewLabel = new JLabel("Connection Esigelec");
		panel.add(lblNewLabel);
		lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 20));
		
		JPanel panel_1 = new JPanel();
		frame.getContentPane().add(panel_1);
		
		JLabel lblNewLabel_1 = new JLabel("Identifiant : ");
		panel_1.add(lblNewLabel_1);
		
		Identifiant = new JTextField();
		panel_1.add(Identifiant);
		Identifiant.setColumns(20);
		
		JPanel panel_2 = new JPanel();
		frame.getContentPane().add(panel_2);
		
		JLabel lblNewLabel_2 = new JLabel("Mot de passe : ");
		panel_2.add(lblNewLabel_2);
		
		mdp = new JTextField();
		panel_2.add(mdp);
		mdp.setColumns(10);
		
		JCheckBox Afficher = new JCheckBox("Afficher");
		//Afficher.setAction(action);
		panel_2.add(Afficher);
		
		JPanel panel_4 = new JPanel();
		frame.getContentPane().add(panel_4);
		panel_4.setLayout(new BoxLayout(panel_4, BoxLayout.X_AXIS));
		
		errConnection = new JLabel();
		errConnection.setForeground(new Color(255, 0, 0));
		panel_4.add(errConnection);
				
		JPanel panel_3 = new JPanel();
		frame.getContentPane().add(panel_3);
		
		JButton btnNewButton = new JButton("Connection");
		InviteDAO inviteDAO = new InviteDAO();
		btnNewButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				try {
					
					Invite utilisateur = inviteDAO.get(Identifiant.getText());
					System.out.println(utilisateur.getMdp().equals(mdp.getText()));
					if(utilisateur.getMdp().equals(mdp.getText()))
					{
						if (utilisateur.getTypePersonne().getTypePersonne().equals("Gestionnaire"))
						{
							Gestionnaire GestionnaireFrame = new Gestionnaire(utilisateur);
							frame.dispose();
							GestionnaireFrame.setVisible(true);
							
						}
						else if (utilisateur.getTypePersonne().getTypePersonne().equals("Etudiant"))
						{
							Etudiant etudiantFrame = new Etudiant(utilisateur);
							frame.dispose();
							etudiantFrame.setVisible(true);
						}
						else if (utilisateur.getTypePersonne().getTypePersonne().equals("Enseignant"))
						{
							enseignantFrame = new Enseignant(utilisateur);
							frame.dispose();
							enseignantFrame.setVisible(true);
						}
					}
					else
					{
						errConnection.setText("Mot de passe éronné");
						System.out.println("mdp érroné");
					}
					
				}
				catch (Exception err)
				{
					errConnection.setText("Identifiant incorrect");
					System.out.println("id érroné");
				}
				
			}
		});
		panel_3.add(btnNewButton);
	}

	public void setVisible(boolean b) {
		frame.setVisible(true);
		
	}
	
}
