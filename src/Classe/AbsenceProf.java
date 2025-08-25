package Classe;

/**
 * La classe AbsenceProf représente l'absence d'un professeur à un cours.
 * 
 * @version 1.0
 * @since 2023-05-23
 * @author Loriane
 */
public class AbsenceProf {
	
	private int id;
	private Cours cours;
	private int etat;
	
	/**
	 * Constructeur de la classe AbsenceProf.
	 * 
	 * @param id l'identifiant de l'absence
	 * @param cours le cours auquel le professeur est absent
	 * @param etat l'état de l'absence (0 pour non justifiée, 1 pour justifiée)
	 */
	public AbsenceProf(int id, Cours cours, int etat) {
		this.id = id;
		this.cours = cours;
		this.etat = etat;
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
	 * Retourne le cours auquel le professeur est absent.
	 * 
	 * @return le cours auquel le professeur est absent
	 */
	public Cours getCours() {
		return cours;
	}

	/**
	 * Modifie le cours auquel le professeur est absent.
	 * 
	 * @param cours le nouveau cours auquel le professeur est absent
	 */
	public void setCours(Cours cours) {
		this.cours = cours;
	}

	/**
	 * Retourne l'état de l'absence.
	 * 
	 * @return l'état de l'absence (0 pour non justifiée, 1 pour justifiée)
	 */
	public int getEtat() {
		return etat;
	}

	/**
	 * Modifie l'état de l'absence.
	 * 
	 * @param etat le nouvel état de l'absence (0 pour non justifiée, 1 pour justifiée)
	 */
	public void setEtat(int etat) {
		this.etat = etat;
	}
}
