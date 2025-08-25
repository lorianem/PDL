package DAO;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import Classe.Invite;
import DAO.*;
import Classe.*;


/**
 * La classe CoursDAO gère les opérations liées à la manipulation des cours dans la base de données.
 *
 * @version 1.0
 * @since 2023-05-23
 * @author Loriane
 */

public class CoursDAO extends ConnectionDAO {
	
	public CoursDAO() {
		super();
	}

	/**
	 * Ajoute un nouveau cours dans la base de données.
	 *
	 * @param nom le nom du cours
	 * @param idSalle l'identifiant de la salle du cours
	 * @param idEnseignant l'identifiant de l'enseignant du cours
	 * @param idGroupe l'identifiant du groupe du cours
	 * @param idMatiere l'identifiant de la matière du cours
	 * @param dateCours la date du cours
	 * @param HeureDebut l'heure de début du cours
	 * @param HeureFin l'heure de fin du cours
	 * @return le nombre de lignes affectées dans la base de données
	 */
	public int add(String nom, int idSalle, int idEnseignant, int idGroupe, int idMatiere, String dateCours, float HeureDebut, float HeureFin) {
		Connection con = null;
		PreparedStatement ps = null;
		int returnValue = 0;

		// connexion a la base de donnees
		try {

			// tentative de connexion
			con = DriverManager.getConnection(URL, LOGIN, PASS);
			// preparation de l'instruction SQL, chaque ? represente une valeur
			// a communiquer dans l'insertion.
			// les getters permettent de recuperer les valeurs des attributs souhaites
			ps = con.prepareStatement("INSERT INTO cours VALUES(cours_seq.NEXTVAL, ?,?,?,?,?,?,?,?)");
			ps.setString(1,nom );
			ps.setInt(2, idSalle);
			ps.setInt(3, idEnseignant);
			ps.setInt(4, idGroupe );
			ps.setInt(5, idMatiere );
			ps.setString(6, dateCours);
			ps.setFloat(7, HeureDebut);
			ps.setFloat(8, HeureFin);
			// Execution de la requete
			returnValue = ps.executeUpdate();

		} catch (Exception e) {
			if (e.getMessage().contains("ORA-00001"))
				System.out.println("ohoh");
			else
				e.printStackTrace();
		} finally {
			// fermeture du preparedStatement et de la connexion
			try {
				if (ps != null) {
					ps.close();
				}
			} catch (Exception ignore) {
			}
			try {
				if (con != null) {
					con.close();
				}
			} catch (Exception ignore) {
			}
		}
		return returnValue;
	}
	
	/**
	 * Récupère un cours à partir de son identifiant.
	 *
	 * @param id l'identifiant du cours
	 * @return un objet Cours représentant le cours trouvé, ou null si aucun cours correspondant n'est trouvé
	 */
	public Cours getAbs(int id) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Cours returnValue = null ;

		// connexion a la base de donnees
		try {

			// tentative de connexion
			con = DriverManager.getConnection(URL, LOGIN, PASS);
			// preparation de l'instruction SQL, chaque ? represente une valeur
			// a communiquer dans l'insertion.
			// les getters permettent de recuperer les valeurs des attributs souhaites
			ps = con.prepareStatement("Select intitule, jour From Cours Where id = ?");
			ps.setInt(1,id);
			rs = ps.executeQuery();
			// Execution de la requete
				if (rs.next()) {
					//System.out.print(rs.getString("jour"));
					returnValue = new Cours(id, rs.getString("intitule"), rs.getString("jour"));
				
				} 

		} catch (Exception e) {
			if (e.getMessage().contains("ORA-00001"))
				System.out.println("ohoh");
			else
				e.printStackTrace();
		} finally {
			// fermeture du preparedStatement et de la connexion
			try {
				if (ps != null) {
					ps.close();
				}
			} catch (Exception ignore) {
			}
			try {
				if (con != null) {
					con.close();
				}
			} catch (Exception ignore) {
			}
		}	
		return returnValue;
	}
	
	
	
	/**
	 * Récupère la liste des cours pour un élève donné.
	 *
	 * @param id l'identifiant de l'élève
	 * @return une liste d'objets Cours représentant les cours de l'élève
	 */
	
	public ArrayList<Cours> getListCoursEleves(int id)
	{
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		PreparedStatement ps2 = null;
		ResultSet rs2 = null;
		ArrayList<Cours>  returnValue = new ArrayList<>();
		SalleDAO salleDAO = new SalleDAO();
		GroupeDAO groupeDAO = new GroupeDAO();
		MatiereDAO matiereDAO = new MatiereDAO();
		InviteDAO inviteDAO =  new InviteDAO();
		
		
		// connexion a la base de donnees
		try {

			con = DriverManager.getConnection(URL, LOGIN, PASS);
			
			ps2 =  con.prepareStatement("SELECT * FROM Liste_groupe Where id =  eleve ");
			rs2 = ps2.executeQuery();
			while (rs2.next()) {
				ps = con.prepareStatement("SELECT * FROM Cours Where id_groupe =  ? ");
				ps.setInt(1,rs2.getInt("id_groupe"));
				rs = ps.executeQuery();
				while (rs.next()) {
					Cours cours =  new Cours(rs.getInt("id"), 
							rs.getString("intitule"),
							rs.getString("jour"),
							rs.getFloat("heure_debut"), 
							rs.getFloat("heure_fin"),
							salleDAO.getSalle(rs.getInt("id_salle")),
							inviteDAO.get(rs.getInt("id_enseignant")),
							groupeDAO.getSansEleve(rs.getInt("id_groupe")),
							matiereDAO.get(rs.getInt("id_matiere")));
					returnValue.add(cours);
	
				}
			}
	
		} catch (Exception ee) {
			ee.printStackTrace();
		} finally {
			// fermeture du ResultSet, du PreparedStatement et de la Connexion
			try {
				if (rs != null) {
					rs.close();
				}
			} catch (Exception ignore) {
			}
			try {
				if (ps != null) {
					ps.close();
				}
			} catch (Exception ignore) {
			}
			try {
				if (con != null) {
					con.close();
				}
			} catch (Exception ignore) {
			}
		}
		return returnValue;
	}
	/**
	 * Récupère un cours à partir de son identifiant.
	 *
	 * @param id l'identifiant du cours
	 * @return un objet Cours représentant le cours trouvé, ou null si aucun cours correspondant n'est trouvé
	 */
	public Cours get(int id)
	{
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		PreparedStatement ps2 = null;
		ResultSet rs2 = null;
		Cours  returnValue = null;
		SalleDAO salleDAO = new SalleDAO();
		GroupeDAO groupeDAO = new GroupeDAO();
		MatiereDAO matiereDAO = new MatiereDAO();
		InviteDAO inviteDAO =  new InviteDAO();
		
		
		// connexion a la base de donnees
		try {
			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT * FROM Cours Where id =  ? ");
			ps.setInt(1, id);
			rs = ps.executeQuery();
			if (rs.next()) {
				returnValue =  new Cours(rs.getInt("id"), 
						rs.getString("intitule"),
						rs.getString("jour"),
						rs.getFloat("heure_debut"), 
						rs.getFloat("heure_fin"),
						salleDAO.getSalle(rs.getInt("id_salle")),
						inviteDAO.get(rs.getInt("id_enseignant")),
						groupeDAO.getSansEleve(rs.getInt("id_groupe")),
						matiereDAO.get(rs.getInt("id_matiere")));
				

			
		}
	
		} catch (Exception ee) {
			ee.printStackTrace();
		} finally {
			// fermeture du ResultSet, du PreparedStatement et de la Connexion
			try {
				if (rs != null) {
					rs.close();
				}
			} catch (Exception ignore) {
			}
			try {
				if (ps != null) {
					ps.close();
				}
			} catch (Exception ignore) {
			}
			try {
				if (con != null) {
					con.close();
				}
			} catch (Exception ignore) {
			}
		}
		return returnValue;
	}
	/**
	 * Supprime un cours de la base de données.
	 *
	 * @param id l'identifiant du cours à supprimer
	 * @return le nombre de lignes affectées dans la base de données
	 */
	public int delete(int id)
	{
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		int returnValue = 0;
		
		// connexion a la base de donnees
		try {
			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("DELETE FROM Cours WHERE id = ?");
			ps.setInt(1, id);
			returnValue = ps.executeUpdate();
	
		} catch (Exception ee) {
			ee.printStackTrace();
		} finally {
			// fermeture du ResultSet, du PreparedStatement et de la Connexion
			try {
				if (ps != null) {
					rs.close();
				}
			} catch (Exception ignore) {
			}
			try {
				if (ps != null) {
					ps.close();
				}
			} catch (Exception ignore) {
			}
			try {
				if (con != null) {
					con.close();
				}
			} catch (Exception ignore) {
			}
		}
		return returnValue;
	}
	
	
	/**
	 * Modifie l'enseignant d'un cours.
	 *
	 * @param id l'identifiant du cours
	 * @param idEnseignant le nouvel identifiant de l'enseignant
	 * @return le nombre de lignes affectées dans la base de données
	 */
	public int setEnseignant(int id, int idEnseignant)
	{
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		int returnValue = 0;
		
		// connexion a la base de donnees
		try {
			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("UPDATE Cours Set id_enseignant = ? WHERE id = ?");
			ps.setInt(1, idEnseignant);
			ps.setInt(2, id);
			returnValue = ps.executeUpdate();
	
		} catch (Exception ee) {
			ee.printStackTrace();
		} finally {
			// fermeture du ResultSet, du PreparedStatement et de la Connexion
			try {
				if (ps != null) {
					rs.close();
				}
			} catch (Exception ignore) {
			}
			try {
				if (ps != null) {
					ps.close();
				}
			} catch (Exception ignore) {
			}
			try {
				if (con != null) {
					con.close();
				}
			} catch (Exception ignore) {
			}
		}
		return returnValue;
	}
	
}
