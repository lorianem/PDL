package Classe;

/**
 * La classe Cours représente un cours dispensé dans un établissement.
 * 
 * @version 1.0
 * @since 2023-05-23
 * @author Loriane
 */
public class Cours {
	private int id;
	private String nomCours;
	private String date;
	private float heureDebut;
	private float heureFin;
	private Salle salle;
	private Invite enseignant;
	private Groupe groupe;
	private Matiere matiere;
	
	/**
	 * Constructeur de la classe Cours.
	 * 
	 * @param id l'identifiant du cours
	 * @param nomCours le nom du cours
	 * @param date la date du cours
	 * @param heureDebut l'heure de début du cours
	 * @param heureFin l'heure de fin du cours
	 * @param salle la salle dans laquelle se déroule le cours
	 * @param enseignant l'enseignant qui dispense le cours
	 * @param groupe le groupe d'étudiants auquel le cours est destiné
	 * @param matiere la matière enseignée dans le cours
	 */
	public Cours(int id, String nomCours, String date, float heureDebut, float heureFin, Salle salle, Invite enseignant,
			Groupe groupe, Matiere matiere) {
		this.id = id;
		this.nomCours = nomCours;
		this.date = date;
		this.heureDebut = heureDebut;
		this.heureFin = heureFin;
		this.salle = salle;
		this.enseignant = enseignant;
		this.groupe = groupe;
		this.matiere = matiere;
	}
	
	/**
	 * Constructeur de la classe Cours avec une date simplifiée.
	 * 
	 * @param id l'identifiant du cours
	 * @param nomCours le nom du cours
	 * @param date la date simplifiée du cours
	 */
	public Cours(int id, String nomCours, String date) {
		this.id = id;
		this.nomCours = nomCours;
		this.date = date;
	}

	/**
	 * Retourne l'identifiant du cours.
	 * 
	 * @return l'identifiant du cours
	 */
	public int getId() {
		return id;
	}

	/**
	 * Modifie l'identifiant du cours.
	 * 
	 * @param id le nouvel identifiant du cours
	 */
	public void setId(int id) {
		this.id = id;
	}

	/**
	 * Retourne le nom du cours.
	 * 
	 * @return le nom du cours
	 */
	public String getNomCours() {
		return nomCours;
	}

	/**
	 * Modifie le nom du cours.
	 * 
	 * @param nomCours le nouveau nom du cours
	 */
	public void setNomCours(String nomCours) {
		this.nomCours = nomCours;
	}

	/**
	 * Retourne la date du cours.
	 * 
	 * @return la date du cours
	 */
	public String getDate() {
		return date;
	}

	/**
	 * Modifie la date du cours.
	 * 
	 * @param date la nouvelle date du cours
	 */
	public void setDate(String date) {
		this.date = date;
	}

	/**
	 * Retourne l'heure de début du cours.
	 * 
	 * @return l'heure de début du cours
	 */
	public float getHeureDebut() {
		return heureDebut;
	}

	/**
	 * Modifie l'heure de début du cours.
	 * 
	 * @param heure l'heure de début du cours
	 */
	public void setHeureDebut(float heure) {
		this.heureDebut = heure;
	}

	/**
	 * Retourne l'heure de fin du cours.
	 * 
	 * @return l'heure de fin du cours
	 */
	public float getHeureFin() {
		return heureFin;
	}

	/**
	 * Modifie l'heure de fin du cours.
	 * 
	 * @param heure l'heure de fin du cours
	 */
	public void setHeureFin(float heure) {
		this.heureFin = heure;
	}

	/**
	 * Retourne la salle dans laquelle se déroule le cours.
	 * 
	 * @return la salle du cours
	 */
	public Salle getSalle() {
		return salle;
	}

	/**
	 * Modifie la salle du cours.
	 * 
	 * @param salle la nouvelle salle du cours
	 */
	public void setSalle(Salle salle) {
		this.salle = salle;
	}

	/**
	 * Retourne l'enseignant qui dispense le cours.
	 * 
	 * @return l'enseignant du cours
	 */
	public Invite getEnseignant() {
		return enseignant;
	}

	/**
	 * Modifie l'enseignant du cours.
	 * 
	 * @param enseignant le nouvel enseignant du cours
	 */
	public void setEnseignant(Invite enseignant) {
		this.enseignant = enseignant;
	}

	/**
	 * Retourne le groupe d'étudiants auquel le cours est destiné.
	 * 
	 * @return le groupe du cours
	 */
	public Groupe getGroupe() {
		return groupe;
	}

	/**
	 * Modifie le groupe du cours.
	 * 
	 * @param groupe le nouveau groupe du cours
	 */
	public void setGroupe(Groupe groupe) {
		this.groupe = groupe;
	}

	/**
	 * Retourne la matière enseignée dans le cours.
	 * 
	 * @return la matière du cours
	 */
	public Matiere getMatiere() {
		return matiere;
	}

	/**
	 * Modifie la matière du cours.
	 * 
	 * @param matiere la nouvelle matière du cours
	 */
	public void setMatiere(Matiere matiere) {
		this.matiere = matiere;
	}
}
