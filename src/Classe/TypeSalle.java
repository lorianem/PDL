package Classe;

/**
 * La classe TypeSalle représente le type d'une salle de cours.
 *
 * @version 1.0
 * @since 2023-05-23
 * @author Loriane
 */
public class TypeSalle {
	
	private int id;
	private String nom;
	
	/**
	 * Constructeur de la classe TypeSalle.
	 * 
	 * @param id l'identifiant du type de salle
	 * @param nom le nom du type de salle
	 */
	public TypeSalle(int id, String nom) {
		this.id = id;
		this.nom = nom;
	}

	/**
	 * Retourne l'identifiant du type de salle.
	 * 
	 * @return l'identifiant du type de salle
	 */
	public int getId() {
		return id;
	}

	/**
	 * Modifie l'identifiant du type de salle.
	 * 
	 * @param id le nouvel identifiant du type de salle
	 */
	public void setId(int id) {
		this.id = id;
	}

	/**
	 * Retourne le nom du type de salle.
	 * 
	 * @return le nom du type de salle
	 */
	public String getNom() {
		return nom;
	}

	/**
	 * Modifie le nom du type de salle.
	 * 
	 * @param nom le nouveau nom du type de salle
	 */
	public void setNom(String nom) {
		this.nom = nom;
	}
}
