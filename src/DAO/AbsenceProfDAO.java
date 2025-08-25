package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import Classe.*;
/**
 * La classe AbsenceProfDAO gère les opérations liées à la manipulation des absences des professeurs dans la base de données.
 *
 * @version 1.0
 * @since 2023-05-23
 * @author Loriane
 */
public class AbsenceProfDAO extends ConnectionDAO {

	/**
	 * Récupère toutes les absences non traitées.
	 *
	 * @return une liste d'objets AbsenceProf représentant les absences non traitées
	 */
	public ArrayList<AbsenceProf> getAllAbsenceNonTraitee() {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		CoursDAO coursDAO = new CoursDAO();	
		ArrayList<AbsenceProf>  returnValue = new ArrayList<>();
		// connexion a la base de donnees
		try {
			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT * FROM Absence_prof Where traiter = 0");

			// on execute la requete
			// rs contient un pointeur situe juste avant la premiere ligne retournee
			rs = ps.executeQuery();
			// passe a la premiere (et unique) ligne retournee
			
			while (rs.next()) {
				Cours cours = coursDAO.get(rs.getInt("id_cours"));
				AbsenceProf val = new AbsenceProf(rs.getInt("id"), cours, rs.getInt("traiter"));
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
	 * Modifie l'état de traitement d'une absence.
	 *
	 * @param id l'identifiant de l'absence
	 * @param etat le nouvel état de traitement (0 pour non traitée, 1 pour traitée)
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
			ps = con.prepareStatement("UPDATE absence_prof Set traiter = ? Where id = ?");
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
	
}
