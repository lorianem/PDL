package DAO;
import DAO.*;
import gui.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import Classe.*; 

public class MatiereDAO extends ConnectionDAO {
	

	public MatiereDAO() {
		super();
	}
	
    /**
     * Ajoute une nouvelle matière à la base de données.
     *
     * @param nom Le nom de la matière à ajouter.
     * @return Le nombre de lignes affectées par l'opération d'insertion.
     */
	public int add(String nom) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		int returnValue = 0;
		
		try {
			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("INSERT INTO matiere VALUES (matiere_seq.NEXTVAL, ?)");
			ps.setString(1, nom);
			
			returnValue = ps.executeUpdate();
		} catch (Exception ee) {
			ee.printStackTrace();
		} finally {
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
     * Récupère tous les noms de matières dans la base de données.
     *
     * @return Une liste contenant tous les noms de matières.
     */
	public ArrayList<String> getAllMatiere() {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		ArrayList<String> returnValue = new ArrayList<>();
		
		try {
			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT NOM FROM MATIERE");
			
			rs = ps.executeQuery();
			
			while (rs.next()) {
				returnValue.add(rs.getString("NOM"));
			}
		} catch (Exception ee) {
			ee.printStackTrace();
		} finally {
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
     * Récupère l'identifiant d'une matière à partir de son nom.
     *
     * @param nom Le nom de la matière.
     * @return L'identifiant de la matière, ou 0 si la matière n'est pas trouvée.
     */
	public int getId(String nom) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Integer returnValue = 0;

		try {
			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT id FROM matiere WHERE nom = ?");
			ps.setString(1, nom);

			rs = ps.executeQuery();

			if (rs.next()) {
				returnValue = rs.getInt("id");
				}
		} catch (Exception ee) {
			ee.printStackTrace();
		} finally {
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
     * Récupère une matière à partir de son identifiant.
     *
     * @param id L'identifiant de la matière.
     * @return Un objet de type Matiere correspondant à l'identifiant spécifié, ou null si la matière n'est pas trouvée.
     */
	public Matiere get(int id) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Matiere returnValue = null;

		try {
			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT * FROM matiere WHERE id = ?");
			ps.setInt(1, id);

			rs = ps.executeQuery();

			if (rs.next()) {
				returnValue = new Matiere(id, rs.getString("nom"));
			}
		} catch (Exception ee) {
			ee.printStackTrace();
		} finally {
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
