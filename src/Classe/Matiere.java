package Classe;

/**
 * La classe Matiere représente une matière enseignée.
 *
 * @version 1.0
 * @since 2023-05-23
 * @author Loriane
 */
public class Matiere {

	private int id;
	private String nom;
	
	/**
	 * Constructeur de la classe Matiere.
	 * 
	 * @param id l'identifiant de la matière
	 * @param nom le nom de la matière
	 */
	public Matiere(int id, String nom) {
		this.id = id;
		this.nom = nom;
	}
	
	/**
	 * Retourne l'identifiant de la matière.
	 * 
	 * @return l'identifiant de la matière
	 */
	public int getId() {
		return id;
	}
	
	/**
	 * Modifie l'identifiant de la matière.
	 * 
	 * @param id le nouvel identifiant de la matière
	 */
	public void setId(int id) {
		this.id = id;
	}
	
	/**
	 * Retourne le nom de la matière.
	 * 
	 * @return le nom de la matière
	 */
	public String getNom() {
		return nom;
	}
	
	/**
	 * Modifie le nom de la matière.
	 * 
	 * @param nom le nouveau nom de la matière
	 */
	public void setNom(String nom) {
		this.nom = nom;
	}
}
