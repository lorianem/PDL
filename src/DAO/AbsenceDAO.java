package DAO;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import DAO.*;
import Classe.*;



/**
 * La classe AbsenceDAO gère les opérations liées à la manipulation des absences dans la base de données.
 *
 * @version 1.0
 * @since 2023-05-23
 * @author Loriane
 */

public class AbsenceDAO extends ConnectionDAO {

	/**
	 * Récupère toutes les absences d'un utilisateur donné.
	 *
	 * @param utilisateur l'utilisateur pour lequel récupérer les absences
	 * @return une liste d'objets Absence représentant les absences de l'utilisateur
	 */
	public ArrayList<Absence> getAllAbsenceUtilisateur(Invite utilisateur ) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		boolean bool;
		CoursDAO coursDAO = new CoursDAO();
				
		ArrayList<Absence>  returnValue = new ArrayList<>();
		// connexion a la base de donnees
		try {
			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT * FROM Absence Where id_eleve = ?");
			ps.setInt(1,utilisateur.getId());
			// on execute la requete
			// rs contient un pointeur situe juste avant la premiere ligne retournee
			rs = ps.executeQuery();

			while (rs.next()) {
				Cours cours = coursDAO.getAbs(rs.getInt("id_cours"));
				Absence val = new Absence(rs.getInt("id"), rs.getInt("justifier") , rs.getString("Justificatif"), utilisateur, cours );
				returnValue.add(val);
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
	 * Récupère toutes les absences justifiées.
	 *
	 * @return une liste d'objets Absence représentant les absences justifiées
	 */
	public ArrayList<Absence> getAllAbsenceEtudiant() {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		boolean bool;
		CoursDAO coursDAO = new CoursDAO();
		InviteDAO inviteDAO = new InviteDAO();
				
		ArrayList<Absence>  returnValue = new ArrayList<>();
		// connexion a la base de donnees
		try {
			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT * FROM Absence Where justifier = 1");

			// on execute la requete
			// rs contient un pointeur situe juste avant la premiere ligne retournee
			rs = ps.executeQuery();
			// passe a la premiere (et unique) ligne retournee
			
			while (rs.next()) {
				
				Cours cours = coursDAO.getAbs(rs.getInt("id_cours"));
				//bool = (rs.getInt("justifier") == 1); // Le transformer en boolean
				
				Absence val = new Absence(rs.getInt("id"), rs.getInt("justifier") , rs.getString("Justificatif"), inviteDAO.get(rs.getInt("id_eleve")) , cours );
				returnValue.add(val);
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
	 * Modifie l'état de justification d'une absence.
	 *
	 * @param id l'identifiant de l'absence
	 * @param etat le nouvel état de justification (0 pour non justifié, 1 pour justifié)
	 * @return le nombre de lignes affectées dans la base de données
	 */
	public int setJustification(int id, int etat){
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		int returnValue =0;
		// connexion a la base de donnees
		try {

			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("UPDATE absence Set justifier = ? Where id = ?");
			ps.setInt(1,etat);
			ps.setInt(2,id);
			// on execute la requete
			// rs contient un pointeur situe juste avant la premiere ligne retournee
			// passe a la premiere (et unique) ligne retournee
			returnValue = ps.executeUpdate();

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
	 * Ajoute un justificatif à une absence.
	 *
	 * @param id l'identifiant de l'absence
	 * @param justificatif le justificatif à ajouter
	 * @return le nombre de lignes affectées dans la base de données
	 */
	public int addJustificatif(int id, String justificatif){
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		int returnValue =0;
		// connexion a la base de donnees
		try {

			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("UPDATE absence Set justificatif = ? Where id = ?");
			ps.setString(1,justificatif);
			ps.setInt(2,id);
			// on execute la requete
			// rs contient un pointeur situe juste avant la premiere ligne retournee
			// passe a la premiere (et unique) ligne retournee
			returnValue = ps.executeUpdate();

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
}
