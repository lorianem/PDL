package Classe;

/**
 * La classe TypePersonne représente le type d'une personne dans l'application.
 *
 * @version 1.0
 * @since 2023-05-23
 * @author Loriane
 */
public class TypePersonne {

	private int id;
	private String typePersonne;
	
	/**
	 * Constructeur de la classe TypePersonne.
	 * 
	 * @param id l'identifiant du type de personne
	 * @param typePersonne le nom du type de personne
	 */
	public TypePersonne(int id, String typePersonne) {
		this.id = id;
		this.typePersonne = typePersonne;
	}
	
	/**
	 * Retourne l'identifiant du type de personne.
	 * 
	 * @return l'identifiant du type de personne
	 */
	public int getId() {
		return id;
	}
	
	/**
	 * Modifie l'identifiant du type de personne.
	 * 
	 * @param id le nouvel identifiant du type de personne
	 */
	public void setId(int id) {
		this.id = id;
	}
	
	/**
	 * Retourne le nom du type de personne.
	 * 
	 * @return le nom du type de personne
	 */
	public String getTypePersonne() {
		return typePersonne;
	}
	
	/**
	 * Modifie le nom du type de personne.
	 * 
	 * @param typePersonne le nouveau nom du type de personne
	 */
	public void setTypePersonne(String typePersonne) {
		this.typePersonne = typePersonne;
	}

}
