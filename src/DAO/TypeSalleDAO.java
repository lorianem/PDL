package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import Classe.TypeSalle;

public class TypeSalleDAO extends ConnectionDAO {

    public TypeSalleDAO() {
        super();
    }

    /**
     * Ajoute un nouveau type de salle dans la base de données.
     *
     * @param nom Le nom du type de salle à ajouter.
     * @return Le nombre de lignes affectées par l'insertion (généralement 1 en cas de succès).
     */
    public int add(String nom) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        int returnValue = 0;

        try {
            con = DriverManager.getConnection(URL, LOGIN, PASS);
            ps = con.prepareStatement("INSERT INTO type_salle VALUES (type_salle_seq.NEXTVAL, ?)");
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
     * Récupère tous les noms des types de salle de la base de données.
     *
     * @return Une liste contenant tous les noms des types de salle.
     */
    public ArrayList<String> getAllNom() {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        ArrayList<String> returnValue = new ArrayList<>();

        try {
            con = DriverManager.getConnection(URL, LOGIN, PASS);
            ps = con.prepareStatement("SELECT NOM FROM type_salle");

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
     * Récupère l'ID d'un type de salle à partir de son nom.
     *
     * @param nom Le nom du type de salle.
     * @return L'ID du type de salle correspondant au nom spécifié, ou 0 si le type de salle n'est pas trouvé.
     */
    public int getId(String nom) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        int returnValue = 0;

        try {
            con = DriverManager.getConnection(URL, LOGIN, PASS);
            ps = con.prepareStatement("SELECT id FROM type_salle WHERE NOM = ?");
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
     * Récupère un type de salle à partir de son ID.
     *
     * @param id L'ID du type de salle.
     * @return Un objet de type TypeSalle correspondant à l'ID spécifié, ou null si le type de salle n'est pas trouvé.
     */
    public TypeSalle get(int id) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        TypeSalle returnValue = null;

        try {
            con = DriverManager.getConnection(URL, LOGIN, PASS);
            ps = con.prepareStatement("SELECT nom FROM type_salle WHERE id = ?");
            ps.setInt(1, id);

            rs = ps.executeQuery();

            if (rs.next()) {
                returnValue = new TypeSalle(id, rs.getString("nom"));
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
