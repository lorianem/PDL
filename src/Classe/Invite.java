package Classe;

/**
 * La classe Invite représente un utilisateur de l'application.
 * 
 * @version 1.0
 * @since 2023-05-23
 * @author Loriane
 */
public class Invite {
	
	protected Integer id;
	protected String nom;
	protected String prenom;
	protected String identifiant;
	protected String mdp;
	protected TypePersonne typePersonne;
	
	/**
	 * Constructeur de la classe Invite.
	 * 
	 * @param id l'identifiant de l'utilisateur
	 * @param nom le nom de l'utilisateur
	 * @param prenom le prénom de l'utilisateur
	 * @param identifiant l'identifiant de connexion de l'utilisateur
	 * @param mdp le mot de passe de connexion de l'utilisateur
	 * @param typePersonne le type de personne de l'utilisateur
	 */
	public Invite(Integer id, String nom, String prenom, String identifiant, String mdp, TypePersonne typePersonne) {
		super();
		this.id = id;
		this.nom = nom;
		this.prenom = prenom;
		this.identifiant = identifiant;
		this.mdp = mdp;
		this.typePersonne = typePersonne;
	}
	
	/**
	 * Constructeur de la classe Invite sans identifiant.
	 * 
	 * @param nom le nom de l'utilisateur
	 * @param prenom le prénom de l'utilisateur
	 * @param identifiant l'identifiant de connexion de l'utilisateur
	 * @param mdp le mot de passe de connexion de l'utilisateur
	 * @param typePersonne le type de personne de l'utilisateur
	 */
	public Invite(String nom, String prenom, String identifiant, String mdp, TypePersonne typePersonne) {
		super();
		this.nom = nom;
		this.prenom = prenom;
		this.identifiant = identifiant;
		this.mdp = mdp;
		this.typePersonne = typePersonne;
	}

	/**
	 * Retourne l'identifiant de l'utilisateur.
	 * 
	 * @return l'identifiant de l'utilisateur
	 */
	public Integer getId() {
		return id;
	}

	/**
	 * Modifie l'identifiant de l'utilisateur.
	 * 
	 * @param id le nouvel identifiant de l'utilisateur
	 */
	public void setId(Integer id) {
		this.id = id;
	}

	/**
	 * Retourne le nom de l'utilisateur.
	 * 
	 * @return le nom de l'utilisateur
	 */
	public String getNom() {
		return nom;
	}

	/**
	 * Modifie le nom de l'utilisateur.
	 * 
	 * @param nom le nouveau nom de l'utilisateur
	 */
	public void setNom(String nom) {
		this.nom = nom;
	}

	/**
	 * Retourne le prénom de l'utilisateur.
	 * 
	 * @return le prénom de l'utilisateur
	 */
	public String getPrenom() {
		return prenom;
	}

	/**
	 * Modifie le prénom de l'utilisateur.
	 * 
	 * @param prenom le nouveau prénom de l'utilisateur
	 */
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}

	/**
	 * Retourne l'identifiant de connexion de l'utilisateur.
	 * 
	 * @return l'identifiant de connexion de l'utilisateur
	 */
	public String getIdentifiant() {
		return identifiant;
	}

	/**
	 * Modifie l'identifiant de connexion de l'utilisateur.
	 * 
	 * @param identifiant le nouvel identifiant de connexion de l'utilisateur
	 */
	public void setIdentifiant(String identifiant) {
		this.identifiant = identifiant;
	}

	/**
	 * Retourne le mot de passe de connexion de l'utilisateur.
	 * 
	 * @return le mot de passe de connexion de l'utilisateur
	 */
	public String getMdp() {
		return mdp;
	}

	/**
	 * Modifie le mot de passe de connexion de l'utilisateur.
	 * 
	 * @param mdp le nouveau mot de passe de connexion de l'utilisateur
	 */
	public void setMdp(String mdp) {
		this.mdp = mdp;
	}

	/**
	 * Retourne le type de personne de l'utilisateur.
	 * 
	 * @return le type de personne de l'utilisateur
	 */
	public TypePersonne getTypePersonne() {
		return typePersonne;
	}

	/**
	 * Modifie le type de personne de l'utilisateur.
	 * 
	 * @param typePersonne le nouveau type de personne de l'utilisateur
	 */
	public void setTypePersonne(TypePersonne typePersonne) {
		this.typePersonne = typePersonne;
	}
}