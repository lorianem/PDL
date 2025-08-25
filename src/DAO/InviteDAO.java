/**
 * Classe InviteDAO pour la gestion des objets Invite en base de données.
 * Hérite de la classe ConnectionDAO.
 * 
 * Cette classe permet d'effectuer les opérations suivantes :
 * - Ajouter un objet Invite en base de données.
 * - Récupérer un objet Invite à partir de son identifiant.
 * - Récupérer un objet Invite à partir de son identifiant.
 * - Mettre à jour un objet Invite en base de données.
 * - Récupérer tous les identifiants d'objets Invite selon un type donné.
 * - Récupérer tous les prénoms d'objets Invite selon un type donné.
 * - Récupérer tous les noms d'objets Invite selon un type donné.
 * - Récupérer tous les index d'objets Invite selon un type donné.
 * - Récupérer tous les identifiants des professeurs disponibles pour un cours donné.
 */

package DAO;
import java.sql.*;
import java.util.ArrayList;

import Classe.Invite;
import Classe.TypePersonne;


public class InviteDAO extends ConnectionDAO{

	public InviteDAO() {
		super();
	}
	
	/**
     * Ajoute un objet Invite en base de données.
     *
     * @param personne L'objet Invite à ajouter.
     * @return Le nombre de lignes affectées par la requête d'insertion.
     */
	public int add(Invite personne) {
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
			ps = con.prepareStatement("INSERT INTO personne VALUES(personne_seq.NEXTVAL, ?,?,?,?,?)");
			ps.setString(1, personne.getNom());
			ps.setString(2, personne.getPrenom());
			ps.setString(3, personne.getIdentifiant());
			ps.setString(4, personne.getMdp());
			ps.setInt(5, personne.getTypePersonne().getId());

			// Execution de la requete
			returnValue = ps.executeUpdate();

		} catch (Exception e) {
			if (e.getMessage().contains("ORA-00001"))
				System.out.println("Existe déja");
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
     * Récupère un objet Invite à partir de son identifiant.
     *
     * @param id L'identifiant de l'objet Invite à récupérer.
     * @return L'objet Invite correspondant à l'identifiant spécifié.
     */ 
	public Invite get(int id) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Invite returnValue = null;
		TypePersonne typePersonne =  null;
		TypePersonneDAO typePersonneDAO = new TypePersonneDAO();

		// connexion a la base de donnees
		try {

			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT * FROM personne WHERE id = ?");
			ps.setInt(1, id);

			// on execute la requete
			// rs contient un pointeur situe juste avant la premiere ligne retournee
			rs = ps.executeQuery();
			// passe a la premiere (et unique) ligne retournee
			if (rs.next()) {
				
				typePersonne = typePersonneDAO.get(rs.getInt("id"));
				
				returnValue = new Invite(rs.getInt("id"),
									       rs.getString("nom"),
									       rs.getString("prenom"),
									       rs.getString("identifiant"),
									       rs.getString("mdp"),
									       typePersonne);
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
     * Récupère un objet Invite à partir de son identifiant.
     *
     * @param identifiant L'identifiant de l'objet Invite à récupérer.
     * @return L'objet Invite correspondant à l'identifiant spécifié.
     */
	public Invite get(String identifiant) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Invite returnValue = null;
		TypePersonneDAO typePersonneDAO = new TypePersonneDAO();

		// connexion a la base de donnees
		try {

			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT * FROM personne WHERE identifiant = ?");
			ps.setString(1, identifiant);

			// on execute la requete
			// rs contient un pointeur situe juste avant la premiere ligne retournee
			rs = ps.executeQuery();
			// passe a la premiere (et unique) ligne retournee
			if (rs.next()) {
				TypePersonne typePersonne = typePersonneDAO.get(rs.getInt("id_type"));
				returnValue = new Invite(rs.getInt("id"),
									       rs.getString("nom"),
									       rs.getString("prenom"),
									       rs.getString("identifiant"),
									       rs.getString("mdp"),
									       typePersonne);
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
     * Récupère l'identifiant d'un objet Invite à partir de son identifiant.
     *
     * @param identifiant L'identifiant de l'objet Invite.
     * @return L'identifiant de l'objet Invite correspondant à l'identifiant spécifié.
     */
	public int getId(String identifiant) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Integer returnValue = 0;


		// connexion a la base de donnees
		try {

			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT id FROM personne WHERE identifiant = ?");
			ps.setString(1, identifiant);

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
     * Met à jour un objet Invite en base de données.
     *
     * @param invite L'objet Invite à mettre à jour.
     * @return Le nombre de lignes affectées par la requête de mise à jour.
     */
	public int update(Invite invite) {
		Connection con = null;
		PreparedStatement ps = null;
		int returnValue = 0;

		// connexion a la base de donnees
		try {

			// tentative de connexion
			con = DriverManager.getConnection(URL, LOGIN, PASS);
			// preparation de l'instruction SQL, chaque ? represente une valeur
			// a communiquer dans la modification.
			// les getters permettent de recuperer les valeurs des attributs souhaites
			ps = con.prepareStatement("UPDATE supplier nom = ?, prenom = ?,  identifiant =  ?,  mdp = ?");
			ps.setString(1, invite.getNom());
			ps.setString(2, invite.getPrenom());
			ps.setString(3, invite.getIdentifiant());
			ps.setString(4, invite.getMdp());

			// Execution de la requete
			returnValue = ps.executeUpdate();

		} catch (Exception e) {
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
     * Récupère tous les identifiants d'objets Invite selon un type donné.
     *
     * @param idType L'identifiant du type d'objet Invite.
     * @return Une liste contenant tous les identifiants d'objets Invite correspondant au type spécifié.
     */
	public ArrayList<String> getAllIdentifiant(int idType) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		ArrayList<String>  returnValue = new ArrayList<>();
		// connexion a la base de donnees
		try {

			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT identifiant FROM personne WHERE id_type = ?");
			ps.setInt(1, idType );
			// on execute la requete
			// rs contient un pointeur situe juste avant la premiere ligne retournee
			rs = ps.executeQuery();
			// passe a la premiere (et unique) ligne retournee
			while (rs.next()) {
				returnValue.add(rs.getString("identifiant"));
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
     * Récupère tous les prénoms d'objets Invite selon un type donné.
     *
     * @param idType L'identifiant du type d'objet Invite.
     * @return Une liste contenant tous les prénoms d'objets Invite correspondant au type spécifié.
     */
	public ArrayList<String> getAllPrenomType(int idType) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		ArrayList<String>  returnValue = new ArrayList<>();
		// connexion a la base de donnees
		try {

			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT PRENOM FROM personne WHERE id_type = ?");
			ps.setInt(1, idType );
			// on execute la requete
			// rs contient un pointeur situe juste avant la premiere ligne retournee
			rs = ps.executeQuery();
			// passe a la premiere (et unique) ligne retournee
			while (rs.next()) {
				returnValue.add(rs.getString("Prenom"));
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
     * Récupère tous les noms d'objets Invite selon un type donné.
     *
     * @param idType L'identifiant du type d'objet Invite.
     * @return Une liste contenant tous les noms d'objets Invite correspondant au type spécifié.
     */
	public ArrayList<String> getAllNomType(int idType) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		ArrayList<String>  returnValue = new ArrayList<>();
		// connexion a la base de donnees
		try {

			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT nom FROM personne WHERE id_type = ?");
			ps.setInt(1, idType );
			// on execute la requete
			// rs contient un pointeur situe juste avant la premiere ligne retournee
			rs = ps.executeQuery();
			// passe a la premiere (et unique) ligne retournee
			while (rs.next()) {
				returnValue.add(rs.getString("nom"));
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
     * Récupère tous les index d'objets Invite selon un type donné.
     *
     * @param idType L'identifiant du type d'objet Invite.
     * @return Une liste contenant tous les index d'objets Invite correspondant au type spécifié.
     */
	public ArrayList<Integer> getAllIndexType(int idType) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		ArrayList<Integer>  returnValue = new ArrayList<>();
		// connexion a la base de donnees
		try {

			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT id FROM personne WHERE id_type = ?");
			ps.setInt(1, idType );
			// on execute la requete
			// rs contient un pointeur situe juste avant la premiere ligne retournee
			rs = ps.executeQuery();
			// passe a la premiere (et unique) ligne retournee
			while (rs.next()) {
				returnValue.add(rs.getInt("id"));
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
     * Récupère tous les identifiants des professeurs disponibles pour un cours donné.
     *
     * @param idCours L'identifiant du cours.
     * @return Une liste contenant tous les identifiants des professeurs disponibles pour le cours spécifié.
     */
	public ArrayList<String> getAllIdentifiantProfDispoible(String date, float heureDebut, float heureFin) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		ArrayList<String>  returnValue = new ArrayList<>();
		// connexion a la base de donnees
		try {

			con = DriverManager.getConnection(URL, LOGIN, PASS);
			//To_Date évite l'erreur " ORA-01861: le littéral ne concorde pas avec le format chaîne de caractères"
			ps = con.prepareStatement("SELECT * FROM PERSONNE WHERE personne.ID_TYPE = 2 AND NOT EXISTS ( SELECT * FROM COURS WHERE cours.ID_ENSEIGNANT = personne.ID AND cours.JOUR = TO_DATE(?, 'DD/MM/YYYY') AND ((cours.heure_debut >= ? AND cours.heure_debut < ?) OR (cours.heure_fin > ? AND cours.heure_fin <= ?) OR (cours.heure_debut < ? AND cours.heure_fin > ?)))");
			

			String[] dateSplit = date.split("-");
			ps.setString(1, dateSplit[2] +"/" + dateSplit[1] +"/"+ dateSplit[0]);
			ps.setFloat(2, heureDebut );
			ps.setFloat(3, heureFin );
			ps.setFloat(4, heureDebut );
			ps.setFloat(5, heureFin );
			ps.setFloat(6, heureDebut );
			ps.setFloat(7, heureFin );
			
			
			// on execute la requete
			// rs contient un pointeur situe juste avant la premiere ligne retournee
			rs = ps.executeQuery();
			// passe a la premiere (et unique) ligne retournee
			while (rs.next()) {
				returnValue.add(rs.getString("identifiant"));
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
