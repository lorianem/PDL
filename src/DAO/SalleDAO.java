package DAO;
import Classe.*;
import DAO.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class SalleDAO extends ConnectionDAO {

    /**
     * Récupère tous les noms des salles dans la base de données.
     *
     * @return Une liste contenant tous les noms des salles.
     */
    public ArrayList<String> getAllSalleNom() {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        ArrayList<String> returnValue = new ArrayList<>();

        try {
            con = DriverManager.getConnection(URL, LOGIN, PASS);
            ps = con.prepareStatement("SELECT NOM FROM SALLE");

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
     * Récupère une salle à partir de son identifiant.
     *
     * @param id L'identifiant de la salle.
     * @return Un objet de type Salle correspondant à l'identifiant spécifié, ou null si la salle n'est pas trouvée.
     */
    public Salle getSalle(int id) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        TypeSalleDAO typeSalleDAO = new TypeSalleDAO();
        Salle returnValue = null;

        try {
            con = DriverManager.getConnection(URL, LOGIN, PASS);
            ps = con.prepareStatement("SELECT * FROM SALLE WHERE id = ?");
            ps.setInt(1, id);

            rs = ps.executeQuery();

            if (rs.next()) {
                returnValue = new Salle(id, rs.getString("Nom"), typeSalleDAO.get(rs.getInt("idtype")));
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
     * Ajoute une nouvelle salle à la base de données.
     *
     * @param nom          Le nom de la salle à ajouter.
     * @param idTypeSalle  L'identifiant du type de salle.
     * @return Le nombre de lignes affectées par l'opération d'insertion.
     */
    public int add(String nom, int idTypeSalle) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        int returnValue = 0;

        try {
            con = DriverManager.getConnection(URL, LOGIN, PASS);
            ps = con.prepareStatement("INSERT INTO salle VALUES (salle_seq.NEXTVAL, ?, ?)");
            ps.setString(1, nom);
            ps.setInt(2, idTypeSalle);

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
     * Récupère l'identifiant d'une salle à partir de son nom.
     *
     * @param nom Le nom de la salle.
     * @return L'identifiant de la salle correspondant au nom spécifié, ou 0 si la salle n'est pas trouvée.
     */
    public int getId(String nom) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        Integer returnValue = 0;

        try {
            con = DriverManager.getConnection(URL, LOGIN, PASS);
            ps = con.prepareStatement("SELECT id FROM salle WHERE nom = ?");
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

}
