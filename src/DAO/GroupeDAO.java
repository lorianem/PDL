/**
 * Cette classe représente un objet d'accès aux données (DAO) pour la table "GROUPE".
 * Elle permet de récupérer et de modifier les données relatives aux groupes dans la base de données.
 * 
 * @author Loriane
 * @version 1.0
 */

package DAO;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import DAO.*;
import Classe.*;
public class GroupeDAO extends ConnectionDAO {
	
	/**
	 * Récupère tous les noms de groupes dans la base de données.
	 * 
	 * @return une liste contenant tous les noms de groupes.
	 */
	public ArrayList<String> getAllGroupeNom() {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		ArrayList<String>  returnValue = new ArrayList<>();
		// connexion a la base de donnees
		try {

			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT NOM FROM GROUPE");
			
			// on execute la requete
			// rs contient un pointeur situe juste avant la premiere ligne retournee
			rs = ps.executeQuery();
			// passe a la premiere (et unique) ligne retournee
			while (rs.next()) {
				returnValue.add(rs.getString("NOM"));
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
	 * Ajoute un nouveau groupe dans la base de données.
	 * 
	 * @param nom le nom du groupe à ajouter.
	 * @return le nombre de lignes affectées par la requête d'insertion.
	 */
	public int add(String nom) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		int returnValue =0;
		// connexion a la base de donnees
		try {

			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("INSERT INTO groupe VALUES (groupe_seq.NEXTVAL, ?)");
			ps.setString(1,nom);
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
	 * Récupère l'identifiant d'un groupe à partir de son nom.
	 * 
	 * @param nom le nom du groupe.
	 * @return l'identifiant du groupe correspondant au nom spécifié.
	 */
	public int getId(String nom) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Integer returnValue = 0;


		// connexion a la base de donnees
		try {

			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT id FROM groupe WHERE nom = ?");
			ps.setString(1, nom);

			// on execute la requete
			// rs contient un pointeur situe juste avant la premiere ligne retournee
			rs = ps.executeQuery();
			// passe a la premiere (et unique) ligne retournee
			if (rs.next()) {
				returnValue = rs.getInt("id");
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
	 * Récupère un objet Groupe à partir de son identifiant.
	 * 
	 * @param id l'identifiant du groupe.
	 * @return l'objet Groupe correspondant à l'identifiant spécifié.
	 */
	public Groupe getSansEleve(int id) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Groupe returnValue = null;


		// connexion a la base de donnees
		try {

			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT * FROM groupe WHERE id = ?");
			ps.setInt(1, id);

			// on execute la requete
			// rs contient un pointeur situe juste avant la premiere ligne retournee
			rs = ps.executeQuery();
			// passe a la premiere (et unique) ligne retournee
			if (rs.next()) {
				returnValue = new Groupe(id, rs.getString("nom"));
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
	
}
