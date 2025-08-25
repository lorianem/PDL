package Classe;

/**
 * La classe Absence représente une absence d'un étudiant à un cours.
 * @author Loriane
 */
public class Absence {
	
	private int id;
	private int okJustifie;
	private String justificatif;
	private Invite etudiant;
	private Cours cours;
	
	/**
	 * Constructeur de la classe Absence.
	 * 
	 * @param id l'identifiant de l'absence
	 * @param okJustifie indique si l'absence est justifiée (1 pour oui, 0 pour non)
	 * @param justificatif le justificatif de l'absence
	 * @param etudiant l'étudiant concerné par l'absence
	 * @param cours le cours auquel l'étudiant était absent
	 */
	public Absence(int id, int okJustifie, String justificatif, Invite etudiant, Cours cours) {
		this.id = id;
		this.justificatif = justificatif;
		this.okJustifie = okJustifie;
		this.etudiant = etudiant;
		this.cours = cours;
	}
	
	/**
	 * Retourne le justificatif de l'absence.
	 * 
	 * @return le justificatif de l'absence
	 */
	public String getJustificatif() {
		return justificatif;
	}
	
	/**
	 * Modifie le justificatif de l'absence.
	 * 
	 * @param justificatif le nouveau justificatif de l'absence
	 */
	public void setJustificatif(String justificatif) {
		this.justificatif = justificatif;
	}
	
	/**
	 * Retourne l'identifiant de l'absence.
	 * 
	 * @return l'identifiant de l'absence
	 */
	public int getId() {
		return id;
	}
	
	/**
	 * Modifie l'identifiant de l'absence.
	 * 
	 * @param id le nouvel identifiant de l'absence
	 */
	public void setId(int id) {
		this.id = id;
	}
	
	/**
	 * Indique si l'absence est justifiée.
	 * 
	 * @return 1 si l'absence est justifiée, 0 sinon
	 */
	public int isOkJustifie() {
		return okJustifie;
	}
	
	/**
	 * Modifie le statut de justification de l'absence.
	 * 
	 * @param okJustifie le nouveau statut de justification de l'absence (1 pour oui, 0 pour non)
	 */
	public void setOkJustifie(int okJustifie) {
		this.okJustifie = okJustifie;
	}
	
	/**
	 * Retourne l'étudiant concerné par l'absence.
	 * 
	 * @return l'étudiant concerné par l'absence
	 */
	public Invite getEtudiant() {
		return etudiant;
	}
	
	/**
	 * Modifie l'étudiant concerné par l'absence.
	 * 
	 * @param etudiant le nouvel étudiant concerné par l'absence
	 */
	public void setPersonne(Invite etudiant) {
		this.etudiant = etudiant;
	}
	
	/**
	 * Retourne le cours auquel l'étudiant était absent.
	 * 
	 * @return le cours auquel l'étudiant était absent
	 */
	public Cours getCours() {
		return cours;
	}
	
	/**
	 * Modifie le cours auquel l'étudiant était absent.
	 * 
	 * @param cours le nouveau cours auquel l'étudiant était absent
	 */
	public void setCours(Cours cours) {
		this.cours = cours;
	}
	
	/**
	 * Retourne le statut de justification de l'absence.
	 * 
	 * @return 1 si l'absence est justifiée, 0 sinon
	 */
	public int getOkJustifie() {
		return okJustifie;
	}
	
	/**
	 * Modifie l'étudiant concerné par l'absence.
	 * 
	 * @param etudiant le nouvel étudiant concerné par l'absence
	 */
	public void setEtudiant(Invite etudiant) {
		this.etudiant = etudiant;
	}
}