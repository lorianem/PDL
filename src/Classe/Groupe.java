package Classe;

import java.util.ArrayList;

/**
 * La classe Groupe représente un groupe d'étudiants dans un établissement.
 * 
 * @version 1.0
 * @since 2023-05-23
 * @author Loriane
 */
public class Groupe {
	
	private int idGroupe;
	private String nom;
	private ArrayList<Invite> listeEleve;
	
	/**
	 * Constructeur de la classe Groupe.
	 * 
	 * @param idGroupe l'identifiant du groupe
	 * @param nom le nom du groupe
	 * @param listeEleve la liste des élèves du groupe
	 */
	public Groupe(int idGroupe, String nom, ArrayList<Invite> listeEleve) {
		this.idGroupe = idGroupe;
		this.nom = nom;
		this.listeEleve = listeEleve;
	}
	
	/**
	 * Constructeur de la classe Groupe avec un identifiant et un nom.
	 * 
	 * @param idGroupe l'identifiant du groupe
	 * @param nom le nom du groupe
	 */
	public Groupe(int idGroupe, String nom) {
		this.idGroupe = idGroupe;
		this.nom = nom;
	}
	
	/**
	 * Retourne l'identifiant du groupe.
	 * 
	 * @return l'identifiant du groupe
	 */
	public int getIdGroupe() {
		return idGroupe;
	}
	
	/**
	 * Modifie l'identifiant du groupe.
	 * 
	 * @param idGroupe le nouvel identifiant du groupe
	 */
	public void setIdGroupe(int idGroupe) {
		this.idGroupe = idGroupe;
	}
	
	/**
	 * Retourne le nom du groupe.
	 * 
	 * @return le nom du groupe
	 */
	public String getNom() {
		return nom;
	}
	
	/**
	 * Modifie le nom du groupe.
	 * 
	 * @param nom le nouveau nom du groupe
	 */
	public void setNom(String nom) {
		this.nom = nom;
	}
	
	/**
	 * Retourne la liste des élèves du groupe.
	 * 
	 * @return la liste des élèves du groupe
	 */
	public ArrayList<Invite> getListeEleve() {
		return listeEleve;
	}
	
	/**
	 * Modifie la liste des élèves du groupe.
	 * 
	 * @param listeEleve la nouvelle liste des élèves du groupe
	 */
	public void setListeEleve(ArrayList<Invite> listeEleve) {
		this.listeEleve = listeEleve;
	}
	
	/**
	 * Ajoute un élève à la liste des élèves du groupe.
	 * 
	 * @param eleve l'élève à ajouter
	 */
	public void addEleve(Invite eleve) {
		listeEleve.add(eleve);
	}
	
	/**
	 * Supprime un élève de la liste des élèves du groupe.
	 * 
	 * @param eleve l'élève à supprimer
	 */
	public void removeEleve(Invite eleve) {
		listeEleve.remove(eleve);
	}
}
