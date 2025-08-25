package gui;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JTabbedPane;
import java.awt.FlowLayout;
import javax.swing.JTextField;
import javax.swing.JLabel;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.AbstractListModel;
import java.awt.GridLayout;
import java.awt.Font;
import javax.swing.AbstractAction;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.Action;
import java.awt.BorderLayout;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JTextArea;


import DAO.*;
import Classe.*;
import java.util.*;
import java.awt.Color;
import javax.swing.SwingConstants;
import javax.swing.JCheckBox;
import java.awt.Component;
import javax.swing.JScrollPane;
import javax.swing.JTable;


import java.awt.Desktop;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.io.IOException;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class Gestionnaire extends JFrame {

	
	private JFrame frame;
	
	private JPanel contentPane;
	private JLabel errCreationGroupe;
	private JLabel errCreationMatiere;
	private JLabel errCreationTypeSalle;
	private JLabel errCreationSalle;
	private JLabel errAjoutUtilisateur;
	private JLabel ErrAjoutCours;
	private JPanel panelAbsEleve;
	private JPanel panelAbsProf;
	private JPanel panel_11;
	/**
	 * Launch the application.
	 * @return 
	 */
	private TypePersonneDAO typePersonneDAO = new TypePersonneDAO();
	private MatiereDAO matiereDAO = new MatiereDAO();
	private GroupeDAO groupeDAO = new GroupeDAO();
	private InviteDAO inviteDAO = new InviteDAO();	
	private TypeSalleDAO typeSalleDAO = new TypeSalleDAO();
	private SalleDAO salleDAO = new SalleDAO();
	private CoursDAO coursDAO = new CoursDAO();
	private AbsenceDAO absenceDAO = new AbsenceDAO();
	private AbsenceProfDAO absenceProfDAO = new AbsenceProfDAO();	


	private String typeAjout;
	private String typeSalleCreation;
	private String matiereCreationCours;
	private String identifiantEnseignantCreationCours;
	private String nomGroupeCreationCours;
	private String nomSalleCreationCours;
	private String jourCreationCours;
	private String moisCreationCours;
	private String anneeCreationCours;
	private String dateCreationCours;
	private String heureDebutCreationCours;
	private String heureFinCreationCours;

	private JComboBox comboBoxType;
	private JComboBox comboBoxMatiere = new JComboBox();
	private JComboBox comboIdentifiantEnseignant = new JComboBox();
	private JComboBox comboBoxNomGroupe = new JComboBox();
	private JComboBox comboBoxNomSalle = new JComboBox();
	private JComboBox typeSalleCreationBox = new JComboBox();
	
	//private int EnseignantCreationCoursIndex;
	//ArrayList<Integer> enseignantId = new ArrayList<>();
	
	
	private JTextField prenomAjout;
	private JTextField nomAjout;
	private JTextField nomCoursCreationCours;
	private JTextField textField_10;
	private JTextField textField_16;
	private JTextField textField_18;
	private JTextField textField_17;
	private JTextField textField_19;
	
	private JTextField nomCreationGroupe;
	private JTextField nomCreationSalle;
	private JTextField nomCreationMatiere;
	private JTextField nomCreationTypeSalle;
	
	private final Action action = new AjoutUtilisateur();
	private final Action action_1 = new SwingAction();
	private final Action action_2 = new SwingAction_1();
	private final Action action_3 = new SwingAction_2();
	private final Action action_4 = new SwingAction_3();
	private final Action AjoutCours = new AjoutCours();
	private final Action action_5 = new SwingAction_4();
	/**
	 * Create the frame.
	 */
	public Gestionnaire(Invite gestionnaire) {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1177, 688);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));

		setContentPane(contentPane);
		contentPane.setLayout(new BoxLayout(contentPane, BoxLayout.X_AXIS));
		
		JTabbedPane tabbedPane = new JTabbedPane(JTabbedPane.TOP);
		tabbedPane.setToolTipText("");
		contentPane.add(tabbedPane);
		
		JPanel CreerPersonne = new JPanel();
		tabbedPane.addTab("Créer un utilisateur", null, CreerPersonne, null);
		CreerPersonne.setLayout(new BoxLayout(CreerPersonne, BoxLayout.Y_AXIS));
		
		JPanel panel_5_1 = new JPanel();
		CreerPersonne.add(panel_5_1);
		panel_5_1.setLayout(new GridLayout(0, 1, 0, 0));
		
		JLabel lblNewLabel_2_1 = new JLabel("Création d'un utilisateur");
		lblNewLabel_2_1.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		panel_5_1.add(lblNewLabel_2_1);
		
		JPanel panel_3_1_1 = new JPanel();
		CreerPersonne.add(panel_3_1_1);
		
		JLabel lblNewLabel_1_1 = new JLabel("NOM : ");
		panel_3_1_1.add(lblNewLabel_1_1);
		
		nomAjout = new JTextField();
		nomAjout.setColumns(10);
		panel_3_1_1.add(nomAjout);
		
		JPanel panel_3_1 = new JPanel();
		CreerPersonne.add(panel_3_1);
		
		JLabel lblPrnom = new JLabel("Prénom : ");
		panel_3_1.add(lblPrnom);
		
		prenomAjout = new JTextField();
		prenomAjout.setColumns(10);
		panel_3_1.add(prenomAjout);
		
		JPanel panel_3 = new JPanel();
		CreerPersonne.add(panel_3);
		
		JLabel lblNewLabel = new JLabel("Type : ");
		panel_3.add(lblNewLabel);
		
		
		ArrayList<String> typePersonnes = new ArrayList<>();
		
		typePersonnes = typePersonneDAO.getAllType();
		String[] typePersonneTab = new String[typePersonnes.size()];
		for (int i = 0 ; i < typePersonneTab.length ; i++){
			typePersonneTab[i] = typePersonnes.get(i);
        }
		
		
		JComboBox comboBoxType = new JComboBox();
		comboBoxType.setEditable(true);
		comboBoxType.setModel(new DefaultComboBoxModel(typePersonneTab));
		panel_3.add(comboBoxType);
		typeAjout =(String) comboBoxType.getSelectedItem(); 

		
		comboBoxType.addActionListener(new ActionListener() { 
			public void actionPerformed(ActionEvent e) { 
			e.getSource(); 
			typeAjout =(String) comboBoxType.getSelectedItem(); 
			} 
		});
		
		errAjoutUtilisateur = new JLabel("");
		errAjoutUtilisateur.setForeground(Color.RED);
		CreerPersonne.add(errAjoutUtilisateur);
		
		JPanel panel_3_1_1_1 = new JPanel();
		CreerPersonne.add(panel_3_1_1_1);
		
		JButton AjoutUtilisateur = new JButton("Ajouter");
		AjoutUtilisateur.setAction(action);
		panel_3_1_1_1.add(AjoutUtilisateur);
		
		JPanel CreerCour = new JPanel();
		tabbedPane.addTab("Créer un Cours", null, CreerCour, null);
		CreerCour.setLayout(new BoxLayout(CreerCour, BoxLayout.Y_AXIS));
		
		JPanel panel_5 = new JPanel();
		CreerCour.add(panel_5);
		panel_5.setLayout(new GridLayout(0, 1, 0, 0));
		
		
		
		
		//////////////////////////////////////////////////////////////
		////////////////////// CREATION COURS ///////////////////////
		/////////////////////////////////////////////////////////////
		
		
		
		
		JLabel lblNewLabel_2 = new JLabel("Création d'un cours ");
		lblNewLabel_2.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		panel_5.add(lblNewLabel_2);
		
		JPanel panel_3_1_1_2 = new JPanel();
		CreerCour.add(panel_3_1_1_2);
		
		JLabel lblNewLabel_1_1_1 = new JLabel("Intitulé : ");
		panel_3_1_1_2.add(lblNewLabel_1_1_1);
		
		nomCoursCreationCours = new JTextField();
		nomCoursCreationCours.setColumns(10);
		panel_3_1_1_2.add(nomCoursCreationCours);
		
		JPanel panel_3_1_1_3 = new JPanel();
		CreerCour.add(panel_3_1_1_3);
		
		JLabel lblNewLabel_1_1_2 = new JLabel("Matière : ");
		panel_3_1_1_3.add(lblNewLabel_1_1_2);
		
		ArrayList<String> Matieres = new ArrayList<>();

		Matieres = matiereDAO.getAllMatiere();
		String[] MatiereTab = new String[Matieres.size()];
		for (int i = 0 ; i < MatiereTab.length ; i++){
            MatiereTab[i] = Matieres.get(i);
        }
		
		
		
		comboBoxMatiere.setModel(new DefaultComboBoxModel(MatiereTab));
		panel_3_1_1_3.add(comboBoxMatiere);
		
		matiereCreationCours =(String) comboBoxMatiere.getSelectedItem(); 
		comboBoxMatiere.addActionListener(new ActionListener() { 
			public void actionPerformed(ActionEvent e) { 
			e.getSource(); 
			matiereCreationCours =(String) comboBoxMatiere.getSelectedItem(); 
			} 
		});
		
		
		
		JPanel panel_3_1_1_4 = new JPanel();
		CreerCour.add(panel_3_1_1_4);
		
		JLabel lblNewLabel_1_1_3 = new JLabel("NOM , Prénom enseignant : ");
		panel_3_1_1_4.add(lblNewLabel_1_1_3);
		

		
		ArrayList<String> enseignantIdentifiant = new ArrayList<>();
		enseignantIdentifiant = inviteDAO.getAllIdentifiant(2);
		String[] enseignantIdentifiantTab = new String[enseignantIdentifiant.size()];
		for (int i = 0 ; i < enseignantIdentifiantTab.length ; i++){
			enseignantIdentifiantTab[i] = enseignantIdentifiant.get(i);
        } 
		

		comboIdentifiantEnseignant.setModel(new DefaultComboBoxModel(enseignantIdentifiantTab));
		panel_3_1_1_4.add(comboIdentifiantEnseignant);
		identifiantEnseignantCreationCours =(String) comboIdentifiantEnseignant.getSelectedItem(); 
		
		comboIdentifiantEnseignant.addActionListener(new ActionListener() { 
			public void actionPerformed(ActionEvent e) { 
			e.getSource(); 
			identifiantEnseignantCreationCours =(String) comboIdentifiantEnseignant.getSelectedItem(); 
			
			} 
		});


		JPanel panel_3_1_1_5 = new JPanel();
		CreerCour.add(panel_3_1_1_5);
		
		JLabel lblNewLabel_1_1_4 = new JLabel("Nom du Groupe : ");
		panel_3_1_1_5.add(lblNewLabel_1_1_4);
		
		
		ArrayList<String> groupeNom = new ArrayList<>();
		groupeNom = groupeDAO.getAllGroupeNom();
		String[] groupeNomTab = new String[groupeNom.size()];
		for (int i = 0 ; i < groupeNomTab.length ; i++){
			groupeNomTab[i] = groupeNom.get(i);
        }
		

		comboBoxNomGroupe.setModel(new DefaultComboBoxModel(groupeNomTab));
		panel_3_1_1_5.add(comboBoxNomGroupe);
		nomGroupeCreationCours =(String) comboBoxNomGroupe.getSelectedItem(); 
		
		
		comboBoxNomGroupe.addActionListener(new ActionListener() { 
			public void actionPerformed(ActionEvent e) { 
			e.getSource(); 
			nomGroupeCreationCours =(String) comboBoxNomGroupe.getSelectedItem(); 
			
			} 
		});
		
		
		
		
		JPanel panel_3_1_1_6 = new JPanel();
		CreerCour.add(panel_3_1_1_6);
		
		JLabel lblNewLabel_1_1_5 = new JLabel("Nom de la Salle : ");
		panel_3_1_1_6.add(lblNewLabel_1_1_5);
		
		ArrayList<String> Salles = new ArrayList<>();
		Salles = salleDAO.getAllSalleNom();
		String[] SalleTab = new String[Salles.size()];
		for (int i = 0 ; i < SalleTab.length ; i++){
			SalleTab[i] = Salles.get(i);
        }
		

		comboBoxNomSalle.setModel(new DefaultComboBoxModel(SalleTab));
		panel_3_1_1_6.add(comboBoxNomSalle);
		nomSalleCreationCours =(String) comboBoxNomSalle.getSelectedItem(); 
		
		comboBoxNomSalle.addActionListener(new ActionListener() { 
			public void actionPerformed(ActionEvent e) { 
			e.getSource(); 
			nomSalleCreationCours =(String) comboBoxNomSalle.getSelectedItem(); 
			
			} 
		}); 
		
		JPanel panel_3_1_1_7 = new JPanel();
		CreerCour.add(panel_3_1_1_7);
		
		JLabel lblNewLabel_1_1_6 = new JLabel("Date (jj/mm/aaaa) : ");
		panel_3_1_1_7.add(lblNewLabel_1_1_6);
		
		JComboBox comboBox_1 = new JComboBox();
		comboBox_1.setModel(new DefaultComboBoxModel(new String[] {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31"}));
		panel_3_1_1_7.add(comboBox_1);
		jourCreationCours =(String) comboBox_1.getSelectedItem();
		comboBox_1.addActionListener(new ActionListener() { 
			public void actionPerformed(ActionEvent e) { 
			e.getSource(); 
			jourCreationCours =(String) comboBox_1.getSelectedItem(); 
			
			} 
		});
		
		
		JLabel lblNewLabel_1 = new JLabel("/");
		panel_3_1_1_7.add(lblNewLabel_1);
		
		JComboBox comboBox_1_1 = new JComboBox();
		comboBox_1_1.setModel(new DefaultComboBoxModel(new String[] {"1", "2", "3", "4", "5", "6", "7", "8", "9", "10", "11", "12"}));
		panel_3_1_1_7.add(comboBox_1_1);
		moisCreationCours =(String) comboBox_1_1.getSelectedItem(); 
		comboBox_1_1.addActionListener(new ActionListener() { 
			public void actionPerformed(ActionEvent e) { 
			e.getSource(); 
			moisCreationCours =(String) comboBox_1_1.getSelectedItem(); 
			
			} 
		});
		
		
		JLabel lblNewLabel_1_2 = new JLabel("/");
		panel_3_1_1_7.add(lblNewLabel_1_2);
		
		JComboBox comboBox_1_1_1 = new JComboBox();
		comboBox_1_1_1.setModel(new DefaultComboBoxModel(new String[] {"2023", "2024"}));
		panel_3_1_1_7.add(comboBox_1_1_1);
		anneeCreationCours =(String) comboBox_1_1_1.getSelectedItem(); 
		comboBox_1_1_1.addActionListener(new ActionListener() { 
			public void actionPerformed(ActionEvent e) { 
			e.getSource(); 
			anneeCreationCours =(String) comboBox_1_1_1.getSelectedItem(); 
			
			} 
		});
		
		JPanel panel_3_1_1_8 = new JPanel();
		CreerCour.add(panel_3_1_1_8);
		
		JLabel lblNewLabel_1_1_7 = new JLabel("Heure de début (hh:mm)");
		panel_3_1_1_8.add(lblNewLabel_1_1_7);
		
		JComboBox comboBox_1_2 = new JComboBox();
		comboBox_1_2.setModel(new DefaultComboBoxModel(new String[] {"8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19"}));
		panel_3_1_1_8.add(comboBox_1_2);
		
		heureDebutCreationCours =(String) comboBox_1_2.getSelectedItem(); 
		comboBox_1_2.addActionListener(new ActionListener() { 
			public void actionPerformed(ActionEvent e) { 
			e.getSource(); 
			heureDebutCreationCours =(String) comboBox_1_2.getSelectedItem(); 
			
			} 
		});
		
		
		
		
		JLabel lblNewLabel_1_3 = new JLabel(":");
		panel_3_1_1_8.add(lblNewLabel_1_3);
		
		JComboBox comboBox_1_3 = new JComboBox();
		comboBox_1_3.setModel(new DefaultComboBoxModel(new String[] {"00", "15", "30", "45"}));
		panel_3_1_1_8.add(comboBox_1_3);
		
		JPanel panel_3_1_1_9 = new JPanel();
		CreerCour.add(panel_3_1_1_9);
		
		JLabel lblNewLabel_1_1_8 = new JLabel("Heure de fin (hh:mm) : ");
		panel_3_1_1_9.add(lblNewLabel_1_1_8);
		
		JComboBox comboBox_1_4 = new JComboBox();
		comboBox_1_4.setModel(new DefaultComboBoxModel(new String[] {"8", "9", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19"}));
		panel_3_1_1_9.add(comboBox_1_4);
		
		heureFinCreationCours =(String) comboBox_1_4.getSelectedItem(); 
		comboBox_1_4.addActionListener(new ActionListener() { 
			public void actionPerformed(ActionEvent e) { 
			e.getSource(); 
			heureFinCreationCours =(String) comboBox_1_4.getSelectedItem(); 
			
			} 
		});
		
		JLabel lblNewLabel_1_4 = new JLabel(":");
		panel_3_1_1_9.add(lblNewLabel_1_4);
		
		JComboBox comboBox_1_5 = new JComboBox();
		comboBox_1_5.setModel(new DefaultComboBoxModel(new String[] {"00", "15", "30", "45"}));
		panel_3_1_1_9.add(comboBox_1_5);
		
		ErrAjoutCours = new JLabel("");
		CreerCour.add(ErrAjoutCours);
		
		JPanel panel_3_1_1_10 = new JPanel();
		CreerCour.add(panel_3_1_1_10);
		
		JButton btnNewButton = new JButton("Ajouter");
		btnNewButton.setAction(AjoutCours);
		panel_3_1_1_10.add(btnNewButton);
		
		JPanel Creer = new JPanel();
		tabbedPane.addTab("Créer", null, Creer, null);
		Creer.setLayout(new BoxLayout(Creer, BoxLayout.Y_AXIS));
		
		JPanel panel_9 = new JPanel();
		Creer.add(panel_9);
		panel_9.setLayout(new GridLayout(0, 1, 0, 0));
		
		
		

		//////////////////////////////////////////////////////////////
		/////////////////////     CREATION      /////////////////////
		/////////////////////////////////////////////////////////////
		
		
		
		
		
		JLabel lblNewLabel_7 = new JLabel("CREATION ");
		lblNewLabel_7.setHorizontalAlignment(SwingConstants.CENTER);
		lblNewLabel_7.setForeground(new Color(0, 0, 0));
		lblNewLabel_7.setFont(new Font("Tahoma", Font.PLAIN, 20));
		panel_9.add(lblNewLabel_7);
		
		JPanel panel_8 = new JPanel();
		Creer.add(panel_8);
		panel_8.setLayout(new BoxLayout(panel_8, BoxLayout.Y_AXIS));
		
		JLabel lblNewLabel_4_2 = new JLabel("Matiere");
		lblNewLabel_4_2.setAlignmentX(0.5f);
		panel_8.add(lblNewLabel_4_2);
		
		JPanel panel_8_1_2 = new JPanel();
		panel_8.add(panel_8_1_2);
		
		JLabel lblNewLabel_5_2 = new JLabel("Nom : ");
		panel_8_1_2.add(lblNewLabel_5_2);
		
		nomCreationMatiere = new JTextField();
		nomCreationMatiere.setColumns(10);
		panel_8_1_2.add(nomCreationMatiere);
		
		JButton btnNewButton_1_2 = new JButton("New button");
		btnNewButton_1_2.setAction(action_1);
		panel_8_1_2.add(btnNewButton_1_2);
		
		errCreationMatiere = new JLabel("");
		panel_8_1_2.add(errCreationMatiere);
		
		JPanel panel_6 = new JPanel();
		Creer.add(panel_6);
		panel_6.setLayout(new BoxLayout(panel_6, BoxLayout.Y_AXIS));
		
		JLabel lblNewLabel_4 = new JLabel("Groupe");
		lblNewLabel_4.setAlignmentX(0.5f);
		panel_6.add(lblNewLabel_4);
		
		JPanel panel_8_1 = new JPanel();
		panel_6.add(panel_8_1);
		
		JLabel lblNewLabel_5 = new JLabel("Nom : ");
		panel_8_1.add(lblNewLabel_5);
		
		nomCreationGroupe = new JTextField();
		panel_8_1.add(nomCreationGroupe);
		nomCreationGroupe.setColumns(10);
		
		JButton btnNewButton_1 = new JButton("New button");
		btnNewButton_1.setAction(action_2);
		panel_8_1.add(btnNewButton_1);
		
		errCreationGroupe = new JLabel("");
		panel_8_1.add(errCreationGroupe);
		
		JPanel panel_10 = new JPanel();
		Creer.add(panel_10);
		panel_10.setLayout(new BoxLayout(panel_10, BoxLayout.Y_AXIS));
		
		JLabel lblNewLabel_4_1_1 = new JLabel("Type Salle");
		lblNewLabel_4_1_1.setAlignmentX(0.5f);
		panel_10.add(lblNewLabel_4_1_1);
		
		JPanel panel_8_1_1_1 = new JPanel();
		panel_10.add(panel_8_1_1_1);
		
		JLabel lblNewLabel_5_1_1 = new JLabel("Nom : ");
		panel_8_1_1_1.add(lblNewLabel_5_1_1);
		
		nomCreationTypeSalle = new JTextField();
		nomCreationTypeSalle.setColumns(10);
		panel_8_1_1_1.add(nomCreationTypeSalle);
		
		JButton btnNewButton_1_3 = new JButton("New button");
		btnNewButton_1_3.setAction(action_3);
		panel_8_1_1_1.add(btnNewButton_1_3);
		
		errCreationTypeSalle = new JLabel("");
		panel_8_1_1_1.add(errCreationTypeSalle);
		
		JPanel panel_7 = new JPanel();
		Creer.add(panel_7);
		panel_7.setLayout(new BoxLayout(panel_7, BoxLayout.Y_AXIS));
		
		JLabel lblNewLabel_4_1 = new JLabel("Salle");
		lblNewLabel_4_1.setAlignmentX(0.5f);
		panel_7.add(lblNewLabel_4_1);
		
		JPanel panel_8_1_1 = new JPanel();
		panel_7.add(panel_8_1_1);
		
		JLabel lblNewLabel_5_1 = new JLabel("Nom : ");
		panel_8_1_1.add(lblNewLabel_5_1);
		
		nomCreationSalle = new JTextField();
		nomCreationSalle.setColumns(10);
		panel_8_1_1.add(nomCreationSalle);
		
		JLabel lblNewLabel_6 = new JLabel(", Type De Salle : ");
		panel_8_1_1.add(lblNewLabel_6);
		
		ArrayList<String> typeSalleNom = new ArrayList<>();
		typeSalleNom = typeSalleDAO.getAllNom();
		String[] typeSalleNomTab = new String[typeSalleNom.size()];
		for (int i = 0 ; i < typeSalleNomTab.length ; i++){
			typeSalleNomTab[i] = typeSalleNom.get(i);
        }
		
		
		typeSalleCreationBox.setModel(new DefaultComboBoxModel(typeSalleNomTab));
		panel_8_1_1.add(typeSalleCreationBox);
		

		typeSalleCreation = (String) typeSalleCreationBox.getSelectedItem(); 

		
		typeSalleCreationBox.addActionListener(new ActionListener() { 
			public void actionPerformed(ActionEvent e) { 
			e.getSource(); 
			typeSalleCreation = (String) typeSalleCreationBox.getSelectedItem(); 
			} 
		});
		
		
		JButton btnNewButton_1_1 = new JButton("New button");
		btnNewButton_1_1.setAction(action_4);
		panel_8_1_1.add(btnNewButton_1_1);
		
		errCreationSalle = new JLabel("");
		panel_8_1_1.add(errCreationSalle);
		
		
		
		
		
		////////////////////////////////////////////////////////////////////////
		/////////////////////////     ABSENCE ENSEIGNANT      /////////////////
		///////////////////////////////////////////////////////////////////////
	
		
		
		
		JScrollPane scrollPane = new JScrollPane();
		tabbedPane.addTab("Absence enseignant", null, scrollPane, null);
		
		panelAbsProf = new JPanel();
		scrollPane.setViewportView(panelAbsProf);
		panelAbsProf.setLayout(new BoxLayout(panelAbsProf, BoxLayout.Y_AXIS));
		
			
		
		AbsenceEnseignant();
			
		JPanel panel_4 = new JPanel();
		scrollPane.setColumnHeaderView(panel_4);
		
		JLabel lblNewLabel_13 = new JLabel("Supprimer les absences trop tardives (cours -1jours)");
		panel_4.add(lblNewLabel_13);
		
		
		
		
		 
		LocalDate dateActuelle = LocalDate.now();
		JButton btnSupprimerAbsProf = new JButton("Supprimer");
		btnSupprimerAbsProf.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
            	ArrayList<AbsenceProf> listeAbsenceEnseignant = absenceProfDAO.getAllAbsenceNonTraitee();
            	for(AbsenceProf absenceEnseignant :  listeAbsenceEnseignant)
            	{
            		LocalDate date = LocalDate.parse(absenceEnseignant.getCours().getDate().split(" ")[0], DateTimeFormatter.ofPattern("yyyy-MM-dd"));
            		System.out.println(date.isBefore(dateActuelle) || date.isEqual(dateActuelle));
            		if(date.isBefore(dateActuelle) || date.isEqual(dateActuelle))
            		{
            			coursDAO.delete(absenceEnseignant.getCours().getId());
            			panelAbsProf.removeAll();
    	            	AbsenceEnseignant();
            		}
            	}
            }
        });
		panel_4.add(btnSupprimerAbsProf);
		
		
		
		
		
		//////////////////////////////////////////////////////////////
		////////////////////// ABSENCE ELEVE ///////////////////////
		/////////////////////////////////////////////////////////////
				
		
		
		JScrollPane scrollPane_1 = new JScrollPane();
		tabbedPane.addTab("Absence Elève", null, scrollPane_1, null);
		

		panelAbsEleve = new JPanel();
		scrollPane_1.setViewportView(panelAbsEleve);
		panelAbsEleve.setLayout(new BoxLayout(panelAbsEleve, BoxLayout.Y_AXIS));
		

		 AbsenceEleve();
		
		
		
		
		
		//////////////////////////////////////////////////////////////
		////////////////////// EMPLOI DU TEMPS ///////////////////////
		/////////////////////////////////////////////////////////////
		
		
		
		JPanel EDT = new JPanel();
		tabbedPane.addTab("Emplois du Temps", null, EDT, null);
		
		
		
		
		
		//////////////////////////////////////////////////////////////
		////////////////////// CREATION COURS ///////////////////////
		/////////////////////////////////////////////////////////////
		
		
		
		
		JPanel ProfilEleve = new JPanel();
		tabbedPane.addTab("Profil élève", null, ProfilEleve, null);
		
		JPanel panel_1 = new JPanel();
		ProfilEleve.add(panel_1);
		
		JLabel lblNewLabel_3_1 = new JLabel("NOM, Prénom élève : ");
		panel_1.add(lblNewLabel_3_1);
		
		textField_16 = new JTextField();
		textField_16.setColumns(10);
		panel_1.add(textField_16);
		
		textField_18 = new JTextField();
		textField_18.setColumns(10);
		panel_1.add(textField_18);
		
		JButton btnChercherGroupe_1 = new JButton("Chercher");
		panel_1.add(btnChercherGroupe_1);
		
		JPanel ProfilEnseignant = new JPanel();
		tabbedPane.addTab("Profil Enseignant", null, ProfilEnseignant, null);
		
		JPanel panel_1_1 = new JPanel();
		ProfilEnseignant.add(panel_1_1);
		
		JLabel lblNewLabel_3_1_1 = new JLabel("NOM, Prénom enseignant : ");
		panel_1_1.add(lblNewLabel_3_1_1);
		
		textField_17 = new JTextField();
		textField_17.setColumns(10);
		panel_1_1.add(textField_17);
		
		textField_19 = new JTextField();
		textField_19.setColumns(10);
		panel_1_1.add(textField_19);
		
		JButton btnChercherGroupe_1_1 = new JButton("Chercher");
		panel_1_1.add(btnChercherGroupe_1_1);
		
		JPanel panel_2 = new JPanel();
		tabbedPane.addTab("Modifier un Cours", null, panel_2, null);
		
		JPanel panel = new JPanel();
		panel_2.add(panel);
		
		JLabel lblNewLabel_3 = new JLabel("Nom du groupe : ");
		panel.add(lblNewLabel_3);
		
		textField_10 = new JTextField();
		panel.add(textField_10);
		textField_10.setColumns(10);
		
		JButton btnChercherGroupe = new JButton("Chercher");
		panel.add(btnChercherGroupe);
		
		JPanel panel_12 = new JPanel();
		tabbedPane.addTab("Mon Profil", null, panel_12, null);
		panel_12.setLayout(null);
		
		JLabel lblNewLabel_8 = new JLabel("Nom : ");
		lblNewLabel_8.setBounds(99, 49, 46, 14);
		panel_12.add(lblNewLabel_8);
		
		JLabel lblNewLabel_9 = new JLabel(gestionnaire.getNom());
		lblNewLabel_9.setBounds(197, 49, 183, 14);
		panel_12.add(lblNewLabel_9);
		
		JLabel lblNewLabel_10 = new JLabel("Prenom : ");
		lblNewLabel_10.setBounds(99, 85, 70, 14);
		panel_12.add(lblNewLabel_10);
		
		JLabel lblNewLabel_11 = new JLabel(gestionnaire.getPrenom());
		lblNewLabel_11.setBounds(197, 85, 168, 14);
		panel_12.add(lblNewLabel_11);
		
		JLabel lblNewLabel_12 = new JLabel("Role : ");
		lblNewLabel_12.setBounds(99, 125, 46, 14);
		panel_12.add(lblNewLabel_12);
		
		JLabel lblNewLabel_12_1 = new JLabel(gestionnaire.getTypePersonne().getTypePersonne());
		lblNewLabel_12_1.setBounds(197, 125, 157, 14);
		panel_12.add(lblNewLabel_12_1);
		
		JButton btnNewButton_2 = new JButton("New button");
		btnNewButton_2.setAction(action_5);
		btnNewButton_2.setBounds(118, 184, 89, 23);
		panel_12.add(btnNewButton_2);
		


	}

	private void AbsenceEnseignant() 
	{
		ArrayList<AbsenceProf> listeAbsenceEnseignant = absenceProfDAO.getAllAbsenceNonTraitee();
		JButton[] btnModifierAbsProf = new JButton[listeAbsenceEnseignant.size()];
		JButton[] btnSupprimerAbsProf = new JButton[listeAbsenceEnseignant.size()];
		JPanel[] modelAbsProf = new JPanel[listeAbsenceEnseignant.size()];
		JComboBox[] comboBoxProfDisponibleAbsProf = new JComboBox[listeAbsenceEnseignant.size()];
		String[] identifiantProfRemplacantAbsProf = new String[listeAbsenceEnseignant.size()];
		
		for(int i = 0; i < listeAbsenceEnseignant.size(); i++)
		{
			int index = i; 
			
			
			modelAbsProf[index] = new JPanel();
			panelAbsProf.add(modelAbsProf[index]);
			modelAbsProf[index].setLayout(new BoxLayout(modelAbsProf[index], BoxLayout.Y_AXIS));
		
			JPanel panel_15 = new JPanel();
			modelAbsProf[index].add(panel_15);
			
			JLabel lblNewLabel_14 = new JLabel("Nom du cours  : ");
			panel_15.add(lblNewLabel_14);
			
			JLabel lblNomCoursAbsProf = new JLabel(listeAbsenceEnseignant.get(index).getCours().getNomCours());
			panel_15.add(lblNomCoursAbsProf);
			
			JLabel lblNewLabel_16 = new JLabel(", date cours : ");
			panel_15.add(lblNewLabel_16);
			
			JLabel lblDateCoursAbsProf = new JLabel(listeAbsenceEnseignant.get(index).getCours().getDate().split(" ")[0]);
			panel_15.add(lblDateCoursAbsProf);
			
			JLabel lblNewLabel_18 = new JLabel(", heure début : ");
			panel_15.add(lblNewLabel_18);
			
			//System.out.println(Float.toString(listeAbsenceEnseignant.get(index).getCours().getHeureDebut()));
			JLabel lblHeureDebutAbsProf = new JLabel(Float.toString(listeAbsenceEnseignant.get(index).getCours().getHeureDebut()));
			panel_15.add(lblHeureDebutAbsProf);
			
			JLabel lblNewLabel_20 = new JLabel(", heure fin : ");
			panel_15.add(lblNewLabel_20);
			
			JLabel lblHeureFinAbsProf = new JLabel(Float.toString(listeAbsenceEnseignant.get(index).getCours().getHeureFin()));
			panel_15.add(lblHeureFinAbsProf);
			
			JPanel panel_16 = new JPanel();
			modelAbsProf[index].add(panel_16);
			
			JLabel NomEnseignant = new JLabel("NomEnseignant  : ");
			panel_16.add(NomEnseignant);
			
			
			JLabel lblNomEnseignantAbsProf = new JLabel(listeAbsenceEnseignant.get(index).getCours().getEnseignant().getNom() + " "+ listeAbsenceEnseignant.get(index).getCours().getEnseignant().getPrenom());
			panel_16.add(lblNomEnseignantAbsProf);
			
			JLabel lblNewLabel_19 = new JLabel("Prof disponible :");
			panel_16.add(lblNewLabel_19);
			

			ArrayList<String> enseignantDisponibleIdentifiantAbsProf = new ArrayList<>();
			enseignantDisponibleIdentifiantAbsProf = inviteDAO.getAllIdentifiantProfDispoible(listeAbsenceEnseignant.get(index).getCours().getDate().split(" ")[0],
																								listeAbsenceEnseignant.get(index).getCours().getHeureDebut(),
																								listeAbsenceEnseignant.get(index).getCours().getHeureFin());
			
			String[] enseignantIdentifiantAbsProfTab = new String[enseignantDisponibleIdentifiantAbsProf.size()];
			for (int j = 0 ; j < enseignantIdentifiantAbsProfTab.length ; j++){
				enseignantIdentifiantAbsProfTab[j] = enseignantDisponibleIdentifiantAbsProf.get(j);
	        } 
			
			comboBoxProfDisponibleAbsProf[index] = new JComboBox();
			
			comboBoxProfDisponibleAbsProf[index].setModel(new DefaultComboBoxModel(enseignantIdentifiantAbsProfTab));
			comboBoxProfDisponibleAbsProf[index].addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	            	identifiantProfRemplacantAbsProf[index] = (String) comboBoxProfDisponibleAbsProf[index].getSelectedItem();
	            }
	        });
			panel_16.add(comboBoxProfDisponibleAbsProf[index]);
			
			JPanel panel_17 = new JPanel();
			modelAbsProf[index].add(panel_17);
			
			btnModifierAbsProf[index] = new JButton("Modifier");
			btnModifierAbsProf[index].addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	            	int idProfModifierAbsProf = inviteDAO.getId(identifiantEnseignantCreationCours);
	            	absenceProfDAO.setJustification(listeAbsenceEnseignant.get(index).getId(), 1 );
	            	coursDAO.setEnseignant(listeAbsenceEnseignant.get(index).getCours().getId(), idProfModifierAbsProf);
	            	
	            	
	            }
	        });
			panel_17.add(btnModifierAbsProf[i] );
			
			btnSupprimerAbsProf[index]  = new JButton("Supprimer");
			btnSupprimerAbsProf[index].addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	            	coursDAO.delete(listeAbsenceEnseignant.get(index).getCours().getId());
	            	panelAbsProf.remove(modelAbsProf[index]);
	            }
	        });
			panel_17.add(btnSupprimerAbsProf[index] );
			
			
		}		
	}
	
	
	private void AbsenceEleve() 
	{
		ArrayList<Absence> listeAbsence = absenceDAO.getAllAbsenceEtudiant();
		JButton[] btnAccepterJustificatif = new JButton[listeAbsence.size()];
		JButton[] btnRefuserJustificatif = new JButton[listeAbsence.size()];
		JPanel[] modelAbsEleve = new JPanel[listeAbsence.size()];
		
		
		for(int i = 0; i < listeAbsence.size(); i++)
		{
			int index = i; // Copier la valeur de i pour pouvoir l'utiliser dans les actions
			
			
			modelAbsEleve[index] = new JPanel();
			panelAbsEleve.add(modelAbsEleve[index] );
			modelAbsEleve[index].setLayout(new BoxLayout(modelAbsEleve[index] , BoxLayout.Y_AXIS));
			
			JPanel panel_7 = new JPanel();
			modelAbsEleve[index].add(panel_7);
			
			JLabel lblNewLabel = new JLabel("Date de l'absence  : ");
			panel_7.add(lblNewLabel);
			
			
			String[] date = listeAbsence.get(i).getCours().getDate().split(" ");
			JLabel dateCoursAbcences = new JLabel(date[0]);
			panel_7.add(dateCoursAbcences);
			
			JPanel panel_6 = new JPanel();
			modelAbsEleve[index].add(panel_6);
			
			JLabel lblNewLabel_2 = new JLabel("Nom du Cours :");
			panel_6.add(lblNewLabel_2);
			
			JLabel nomCoursAbcence = new JLabel(listeAbsence.get(i).getCours().getNomCours());
			panel_6.add(nomCoursAbcence);
			
			JPanel panel_5 = new JPanel();
			modelAbsEleve[index].add(panel_5);
			
			JLabel lblNewLabel_4 = new JLabel("Justification : ");
			panel_5.add(lblNewLabel_4);
			
			JButton btnOpenDocument = new JButton("Ouvrir le document");
	        btnOpenDocument.setBounds(150, 100, 150, 30);

	        btnOpenDocument.addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	                String filePath = "justificatif/" + listeAbsence.get(index).getId() + ".pdf";
	                File file = new File(filePath);
	                try {
	                    if (file.exists()) {
	                        if (Desktop.isDesktopSupported()) {
	                            Desktop.getDesktop().open(file);
	                        } else {
	                            System.out.println("Desktop not supported");
	                        }
	                    } else {
	                        System.out.println("File not found");
	                    }
	                } catch (IOException ex) {
	                    ex.printStackTrace();
	                }
	            }
	        });
	        
	        panel_5.add(btnOpenDocument);
			
	        JPanel panel_21 = new JPanel();
	        modelAbsEleve[index].add(panel_21);
			
			btnAccepterJustificatif[index] = new JButton("Accepter");
			btnAccepterJustificatif[index].addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	            	absenceDAO.setJustification(listeAbsence.get(index).getId(), 2);
	            	panelAbsEleve.remove(modelAbsEleve[index]);
	            	AbsenceEnseignant();
	            }
	        });
			
			panel_21.add(btnAccepterJustificatif[index]);
			
			
			btnRefuserJustificatif[index] = new JButton("Refuser");
			btnRefuserJustificatif[index].addActionListener(new ActionListener() {
	            public void actionPerformed(ActionEvent e) {
	            	absenceDAO.setJustification(listeAbsence.get(index).getId(), 0);
	            	panelAbsEleve.remove(modelAbsEleve[index]);
	            }
	        });
			
			panel_21.add(btnAccepterJustificatif[index]);
			
		}		
	}
	
	
	private class AjoutUtilisateur extends AbstractAction {
		public AjoutUtilisateur() {
			putValue(NAME, "AjoutUtilisateur");
			putValue(SHORT_DESCRIPTION, "Some short description");
		}
		public void actionPerformed(ActionEvent e) {
			
			boolean okIdentifiant = false;
			int indexIdentifiant = 0;
			try 
			{
				TypePersonne typePersonne;
				typePersonne =  typePersonneDAO.get(typeAjout);
				Invite personneAdd =  new Invite(nomAjout.getText().toUpperCase(), prenomAjout.getText().toLowerCase(), prenomAjout.getText().toLowerCase() + "." + nomAjout.getText().toLowerCase() , "azerty123", typePersonne);
				System.out.println(nomAjout.getText());
				System.out.println(prenomAjout.getText());
				while(!okIdentifiant && !nomAjout.getText().equals("") && !prenomAjout.getText().equals(""))
				{
					if(inviteDAO.add(personneAdd) == 1)
					{
						okIdentifiant = true;
						System.out.println("ok");
						errAjoutUtilisateur.setText("Utilisateur Ajouter"); 
						if(typePersonne.getId() == 2)
						{
							comboIdentifiantEnseignant.addItem(personneAdd.getIdentifiant());
						}
					}
					else
					{
						System.out.println("non");
						indexIdentifiant += 1;
						personneAdd.setIdentifiant( prenomAjout.getText().toLowerCase() + "." + nomAjout.getText().toLowerCase() + Integer.toString(indexIdentifiant));
					}
				}
				if(nomAjout.getText().equals("") || prenomAjout.getText().equals(""))
				{
					errAjoutUtilisateur.setText("Remplisser tous les champs");
				}
			}
			catch(Exception err)
			{
				errAjoutUtilisateur.setText("erreur de saisis");
			}
			
		}
	}
	private class SwingAction extends AbstractAction {
		public SwingAction() {
			putValue(NAME, "Ajouter");
			putValue(SHORT_DESCRIPTION, "Some short description");
		}
		public void actionPerformed(ActionEvent e) {
			if(!nomCreationMatiere.getText().equals("") )
			{
				try
				{
					if(matiereDAO.add(nomCreationMatiere.getText().toUpperCase()) == 1)
					{
						comboBoxMatiere.addItem(nomCreationMatiere.getText());
						errCreationMatiere.setText("Ajouté");
					}
					else
					{
						errCreationMatiere.setText("Existe déja");
					}
					
					
				}
				catch(Exception err)
				{
					errCreationMatiere.setText("Existe déja");
				}
			}
			else 
			{
				errCreationMatiere.setText("Remplisser tous les champs");
			}
			
		}
	}
	private class SwingAction_1 extends AbstractAction {
		public SwingAction_1() {
			putValue(NAME, "Ajouter");
			putValue(SHORT_DESCRIPTION, "Some short description");
		}
		public void actionPerformed(ActionEvent e) {
		try {
			groupeDAO.add(nomCreationGroupe.getText().toLowerCase());
			comboBoxNomGroupe.addItem(nomCreationGroupe.getText());
		}
		catch(Exception err)
		{
			
		}
		}
	}
	private class SwingAction_2 extends AbstractAction {
		public SwingAction_2() {
			putValue(NAME, "Ajouter");
			putValue(SHORT_DESCRIPTION, "Some short description");
		}
		public void actionPerformed(ActionEvent e) {
			try
			{
				typeSalleDAO.add(nomCreationTypeSalle.getText().toLowerCase());
				typeSalleCreationBox.addItem(nomCreationSalle.getText());
			}
			catch(Exception err)
			{
				
			}
		}
	}
	private class SwingAction_3 extends AbstractAction {
		public SwingAction_3() {
			putValue(NAME, "Ajouter");
			putValue(SHORT_DESCRIPTION, "Some short description");
		}
		public void actionPerformed(ActionEvent e) {
			System.out.print(typeSalleCreation);
			int idType = typeSalleDAO.getId(typeSalleCreation); 
			System.out.print(idType);
			try {
				salleDAO.add(nomCreationSalle.getText().toUpperCase(),idType);
				comboBoxMatiere.addItem(nomCreationSalle.getText());
			}
			catch(Exception err)
			{
				
			}
			
		}	
	}
	private class AjoutCours extends AbstractAction {
		public AjoutCours() {
			putValue(NAME, "Créer");
			putValue(SHORT_DESCRIPTION, "Some short description");
		}
		public void actionPerformed(ActionEvent e) {
		
			int idEnseignantCreationCours = inviteDAO.getId(identifiantEnseignantCreationCours);
			int idSalleCreationCours = salleDAO.getId(nomSalleCreationCours);
			int idMatiereCreationCours = matiereDAO.getId(matiereCreationCours);
			int idGroupeCreationCours = groupeDAO.getId(nomGroupeCreationCours);
			
			try
			{                             

				if (!nomCoursCreationCours.getText().equals(""))
				{
					System.out.println(Float.parseFloat(heureDebutCreationCours));
					if (coursDAO.add(nomCoursCreationCours.getText(),
										idSalleCreationCours, 
										idEnseignantCreationCours, 
										idGroupeCreationCours, 
										idMatiereCreationCours, 
										jourCreationCours + "-" + moisCreationCours +"-" + anneeCreationCours, 
										Float.parseFloat(heureDebutCreationCours), 
										Float.parseFloat(heureFinCreationCours)) == 1)
					{
						ErrAjoutCours.setText("Le cours a été créé");
					}
				}
				else
				{
					ErrAjoutCours.setText("Donnée un nom au cours");
				}
				
			}
			catch(Exception err)
			{
				
			}
		}
	}
	
	private class SwingAction_4 extends AbstractAction {
		public SwingAction_4() {
			putValue(NAME, "Deconnection");
			putValue(SHORT_DESCRIPTION, "Some short description");
		}
		public void actionPerformed(ActionEvent e) {
			Connection ConnectionFrame = new Connection();
			Gestionnaire.this.dispose();
			ConnectionFrame.setVisible(true);
		}
	}

}



/*JPanel model = new JPanel();
panelAbsProf.add(model);
model.setLayout(new BoxLayout(model, BoxLayout.Y_AXIS));

JPanel panel_15 = new JPanel();
model.add(panel_15);

JLabel lblNewLabel_14 = new JLabel("Nom du cours  : ");
panel_15.add(lblNewLabel_14);

JLabel lblNomCoursAbsProf = new JLabel("");
panel_15.add(lblNomCoursAbsProf);

JLabel lblNewLabel_16 = new JLabel(" Date cours : ");
panel_15.add(lblNewLabel_16);

JLabel lblDateCoursAbsProf = new JLabel("");
panel_15.add(lblDateCoursAbsProf);

JLabel lblNewLabel_18 = new JLabel("Heure début : ");
panel_15.add(lblNewLabel_18);

JLabel lblHeureDebutAbsProf = new JLabel("");
panel_15.add(lblHeureDebutAbsProf);

JLabel lblNewLabel_20 = new JLabel("Heure fin : ");
panel_15.add(lblNewLabel_20);

JLabel lblHeureFinAbsProf = new JLabel("");
panel_15.add(lblHeureFinAbsProf);

JPanel panel_16 = new JPanel();
model.add(panel_16);

JLabel NomEnseignant = new JLabel("NomEnseignant  : ");
panel_16.add(NomEnseignant);

JLabel lblNomEnseignantAbsProf = new JLabel("");
panel_16.add(lblNomEnseignantAbsProf);

JLabel lblNewLabel_19 = new JLabel("Prof disponible :");
panel_16.add(lblNewLabel_19);

JComboBox comboBoxProfDisponibleAbsProf = new JComboBox();
panel_16.add(comboBoxProfDisponibleAbsProf);

JPanel panel_17 = new JPanel();
model.add(panel_17);

JButton btnNewButton_3 = new JButton("Modifier");
panel_17.add(btnNewButton_3);

JButton btnNewButton_4 = new JButton("Supprimer");
panel_17.add(btnNewButton_4);*/