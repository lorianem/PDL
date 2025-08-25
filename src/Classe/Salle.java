package Classe;

/**
 * La classe Salle représente une salle utilisée dans le cadre d'un cours.
 *
 * @version 1.0
 * @since 2023-05-23
 * @author Loriane
 */
public class Salle {

	private int id;
	private String nom;
	private int capacite;
	private TypeSalle typeSalle;
	
	/**
	 * Constructeur de la classe Salle.
	 * 
	 * @param id l'identifiant de la salle
	 * @param nom le nom de la salle
	 * @param typeSalle le type de la salle
	 */
	public Salle(int id, String nom, TypeSalle typeSalle) {
		this.id = id;
		this.nom = nom;
		this.typeSalle = typeSalle;
	}
	
	/**
	 * Retourne l'identifiant de la salle.
	 * 
	 * @return l'identifiant de la salle
	 */
	public int getId() {
		return id;
	}
	
	/**
	 * Modifie l'identifiant de la salle.
	 * 
	 * @param id le nouvel identifiant de la salle
	 */
	public void setId(int id) {
		this.id = id;
	}
	
	/**
	 * Retourne le nom de la salle.
	 * 
	 * @return le nom de la salle
	 */
	public String getNom() {
		return nom;
	}
	
	/**
	 * Modifie le nom de la salle.
	 * 
	 * @param nom le nouveau nom de la salle
	 */
	public void setNom(String nom) {
		this.nom = nom;
	}
	
	/**
	 * Retourne la capacite de la salle.
	 * 
	 * @return la capacite de la salle
	 */
	public int getcapacite() {
		return capacite;
	}
	
	/**
	 * Modifie la capacite de la salle.
	 * 
	 * @param capacite la nouvelle capacite de la salle
	 */
	public void setcapacite(int capacite) {
		this.capacite = capacite;
	}
	
	/**
	 * Retourne le type de salle.
	 * 
	 * @return le type de salle
	 */
	public TypeSalle getTypeSalle() {
		return typeSalle;
	}
	
	/**
	 * Modifie le type de salle.
	 * 
	 * @param typeSalle le nouveau type de salle
	 */
	public void setTypeSalle(TypeSalle typeSalle) {
		this.typeSalle = typeSalle;
	}
}
