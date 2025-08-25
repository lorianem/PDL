package gui;

import Classe.*;
import DAO.*;
import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTabbedPane;
import javax.swing.BoxLayout;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import javax.swing.JScrollBar;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JScrollPane;
import javax.swing.ScrollPaneConstants;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.AbstractAction;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.Action;

import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

import javax.swing.JButton;
import javax.swing.JFileChooser;
import javax.swing.JFrame;





public class Etudiant extends JFrame {

    private JFrame frame;
    private File selectFile;
	private JPanel contentPane;
	private JTextField textField;
	private JTextField textField_1;
	//private final Action action = new SwingAction();
	private AbsenceDAO absenceDAO =  new AbsenceDAO(); 
	private final Action action_1 = new SwingAction_1();
	private JTextField[] textFieldArray; // Tableau pour stocker les textfields
	private JPanel panel_4 ;

	/**
	 * Launch the application.
	 */
	/**
	 * Create the frame.
	 */
	public Etudiant(Invite etudiant) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 750, 500);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.X_AXIS));
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		contentPane.add(tabbedPane);
		
		JPanel profil = new JPanel();
		tabbedPane.addTab("Mon plannings", null, profil, null);
		
		
		////////////////////////////////////////////////////////////
		///////////////////  ABCENCES  /////////////////////////////
		////////////////////////////////////////////////////////////
		
		
		
		JScrollPane scrollPaneAbc = new JScrollPane();
		tabbedPane.addTab("Mes Absences", null, scrollPaneAbc, null);
		
		JPanel panel_1 = new JPanel();
		scrollPaneAbc.setViewportView(panel_1);
		panel_1.setLayout(new BoxLayout(panel_1, BoxLayout.Y_AXIS));
		
		panel_4 = new JPanel();
		panel_1.add(panel_4);
		panel_4.setLayout(new BoxLayout(panel_4, BoxLayout.Y_AXIS));
		
		Absence(etudiant);
		
		
		
		
		
		JPanel panel_3 = new JPanel();
		panel_1.add(panel_3);
		
		
		JPanel panel = new JPanel();
		tabbedPane.addTab("Profil", null, panel, null);
		panel.setLayout(null);
		
		JLabel lblNewLabel = new JLabel("Nom : ");
		lblNewLabel.setBounds(218, 39, 75, 14);
		panel.add(lblNewLabel);
		
		JLabel lblNewLabel_1 = new JLabel(etudiant.getNom());
		lblNewLabel_1.setBounds(303, 39, 216, 14);
		panel.add(lblNewLabel_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("Prénom : ");
		lblNewLabel_1_1.setBounds(218, 64, 64, 14);
		panel.add(lblNewLabel_1_1);
		
		JLabel lblNewLabel_1_1_1 = new JLabel(etudiant.getPrenom());
		lblNewLabel_1_1_1.setBounds(303, 64, 139, 14);
		panel.add(lblNewLabel_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1 = new JLabel("Role : ");
		lblNewLabel_1_1_1_1.setBounds(218, 93, 64, 14);
		panel.add(lblNewLabel_1_1_1_1);
		
		JLabel lblNewLabel_1_1_1_1_1 = new JLabel(etudiant.getTypePersonne().getTypePersonne());
		lblNewLabel_1_1_1_1_1.setBounds(303, 93, 139, 14);
		panel.add(lblNewLabel_1_1_1_1_1);
		
		JButton btnNewButton = new JButton("New button");
		btnNewButton.setAction(action_1);
		btnNewButton.setBounds(232, 161, 89, 23);
		panel.add(btnNewButton);
		
	}

	private void Absence(Invite etudiant) 
	{
		ArrayList<Boolean> documentAjout = new ArrayList<>();
		ArrayList<Absence> listeAbsence = absenceDAO.getAllAbsenceUtilisateur(etudiant);
		JButton[] btnAjoutJustificatifArray = new JButton[listeAbsence.size()];
		//textFieldArray = new JTextField[listeAbsence.size()]; // Initialiser le tableau avec la taille appropriée
		
		for(int i = 0; i < listeAbsence.size(); i++)
		{
			int index = i; // Copier la valeur de i pour pouvoir l'utiliser dans les actions
			documentAjout.add(false);
			
			JPanel panel_7 = new JPanel();
			panel_4.add(panel_7);
			
			JLabel lblNewLabel = new JLabel("Date de l'absence  : ");
			panel_7.add(lblNewLabel);
			
			
			String[] date = listeAbsence.get(i).getCours().getDate().split(" ");
			JLabel dateCoursAbcences = new JLabel(date[0]);
			panel_7.add(dateCoursAbcences);
			
			JPanel panel_6 = new JPanel();
			panel_4.add(panel_6);
			
			JLabel lblNewLabel_2 = new JLabel("Nom du Cours :");
			panel_6.add(lblNewLabel_2);
			
			JLabel nomCoursAbcence = new JLabel(listeAbsence.get(i).getCours().getNomCours());
			panel_6.add(nomCoursAbcence);
			
			JPanel panel_5 = new JPanel();
			panel_4.add(panel_5);
			
			JLabel lblNewLabel_4 = new JLabel("Justification : ");
			panel_5.add(lblNewLabel_4);
			
			if(listeAbsence.get(index).getOkJustifie() == 0)
			{
				btnAjoutJustificatifArray[index] = new JButton("Ajouter un document");
				btnAjoutJustificatifArray[index].addActionListener(new ActionListener() {
		            public void actionPerformed(ActionEvent e) {
		                JFileChooser document = new JFileChooser();
		                int resultat = document.showOpenDialog(frame);
		                if (resultat == JFileChooser.APPROVE_OPTION) {
		                    selectFile = document.getSelectedFile();
		                    if(selectFile.getName().toLowerCase().endsWith(".pdf"))
		                    {
			                    saveFile(selectFile, listeAbsence.get(index).getId() );
			                    documentAjout.set(index, true);
			                    btnAjoutJustificatifArray[index].setText(selectFile.getName()); // Met à jour 
		                    }
		                    else
		                    {
		                    	System.out.println("Il faut un pdf");
		                    }
		                }
		            }
		        });
				
				btnAjoutJustificatifArray[index].setBounds(125, 100, 200, 50);
		        panel_5.add(btnAjoutJustificatifArray[index]);
		        
				//textFieldArray[i] = textField; // Ajouter le textfield au tableau textFieldArray
				
				JButton btnNewButton = new JButton("Envoyer");
				panel_5.add(btnNewButton);
				
				
				btnNewButton.addActionListener(new ActionListener() { 
					public void actionPerformed(ActionEvent e) { 
						System.out.println(documentAjout.get(index));
						if(documentAjout.get(index))
						{
							absenceDAO.setJustification(listeAbsence.get(index).getId(), 1);
							panel_4.removeAll();
							Absence(etudiant);
							//System.out.print(listeAbsence.get(index).getId());
						}
						
					} 
				});
			}
			else if(listeAbsence.get(index).getOkJustifie() == 1)
			{
				JLabel lblNewLabel454 = new JLabel("En cours de traitement");
				panel_5.add(lblNewLabel454);
			}
			else if(listeAbsence.get(index).getOkJustifie() == 2)
			{
				JLabel lblNewLabel454 = new JLabel("Accepté");
				panel_5.add(lblNewLabel454);
				
			}
			
		}
			
	}
	private class SwingAction_1 extends AbstractAction {
		public SwingAction_1() {
			putValue(NAME, "Déconnection");
			putValue(SHORT_DESCRIPTION, "Some short description");
		}
		public void actionPerformed(ActionEvent e) {
			Connection ConnectionFrame = new Connection();
			Etudiant.this.dispose();
			ConnectionFrame.setVisible(true);
		}
	}
	
	private void saveFile(File file, int id) {
        String destinationPath = "justificatif/" + Integer.toString(id) +".pdf";
        try {
            Files.copy(file.toPath(), new File(destinationPath).toPath(), StandardCopyOption.REPLACE_EXISTING); // Remplace si un document déja existant 
            System.out.println("document ajouté");
        } catch (IOException e) {
            e.printStackTrace();
        }
	}
}
