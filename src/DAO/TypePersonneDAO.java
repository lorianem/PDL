package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import Classe.TypePersonne;

public class TypePersonneDAO extends ConnectionDAO {

    public TypePersonneDAO() {
        super();
    }

    /**
     * Récupère les informations d'un type de personne à partir de son nom.
     *
     * @param type Le nom du type de personne.
     * @return Un objet de type TypePersonne correspondant au nom spécifié, ou null si le type de personne n'est pas trouvé.
     */
    public TypePersonne get(String type) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        TypePersonne returnValue = null;

        try {
            con = DriverManager.getConnection(URL, LOGIN, PASS);
            ps = con.prepareStatement("SELECT * FROM TYPE_PERSONNE WHERE TYPEPERSONNE = ?");
            ps.setString(1, type);

            rs = ps.executeQuery();

            if (rs.next()) {
                returnValue = new TypePersonne(rs.getInt("id"), rs.getString("typepersonne"));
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
     * Récupère les informations d'un type de personne à partir de son identifiant.
     *
     * @param id L'identifiant du type de personne.
     * @return Un objet de type TypePersonne correspondant à l'identifiant spécifié, ou null si le type de personne n'est pas trouvé.
     */
    public TypePersonne get(int id) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        TypePersonne returnValue = null;

        try {
            con = DriverManager.getConnection(URL, LOGIN, PASS);
            ps = con.prepareStatement("SELECT * FROM TYPE_PERSONNE WHERE ID = ?");
            ps.setInt(1, id);

            rs = ps.executeQuery();

            if (rs.next()) {
                returnValue = new TypePersonne(rs.getInt("id"), rs.getString("typepersonne"));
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
     * Récupère tous les types de personnes de la base de données.
     *
     * @return Une liste contenant tous les types de personnes.
     */
    public ArrayList<String> getAllType() {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        ArrayList<String> returnValue = new ArrayList<>();

        try {
            con = DriverManager.getConnection(URL, LOGIN, PASS);
            ps = con.prepareStatement("SELECT TYPEPERSONNE FROM TYPE_PERSONNE");

            rs = ps.executeQuery();

            while (rs.next()) {
                returnValue.add(rs.getString("typepersonne"));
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
     * Ajoute un nouveau type de personne dans la base de données.
     *
     * @param nom Le nom du type de personne à ajouter.
     * @return Le nombre de lignes affectées par l'insertion (1 si l'ajout a réussi, 0 sinon).
     */
    public int add(String nom) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        int returnValue = 0;

        try {
            con = DriverManager.getConnection(URL, LOGIN, PASS);
            ps = con.prepareStatement("INSERT INTO TYPE_PERSONNE VALUES (Type_personne_seq.NEXTVAL, ?)");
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
}
