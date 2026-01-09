package com.example.demo.Entities;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Stagiaire {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id_Stagiaire;
	private String nom_Stagiaire;
	private String prenom_Stagiaire;
	private String mail_Stagiaire;
	private String telephone;
	private Date date_debut;
	private Date date_fin;
	private int duree;
	private String type;
	private String departement;
	
	@OneToMany(mappedBy="stagiaire")
	private List<Presence> Presences =new ArrayList<Presence>();

	public Stagiaire(long id_Stagiaire, String nom_Stagiaire, String prenom_Stagiaire, String mail_Stagiaire,
			String telephone, Date date_debut, Date date_fin, int duree, String type, String departement,
			List<Presence> presences) {
		super();
		this.id_Stagiaire = id_Stagiaire;
		this.nom_Stagiaire = nom_Stagiaire;
		this.prenom_Stagiaire = prenom_Stagiaire;
		this.mail_Stagiaire = mail_Stagiaire;
		this.telephone = telephone;
		this.date_debut = date_debut;
		this.date_fin = date_fin;
		this.duree = duree;
		this.type = type;
		this.departement = departement;
		Presences = presences;
	}

	public Stagiaire() {
		super();
	}

	public long getId_Stagiaire() {
		return id_Stagiaire;
	}

	public void setId_Stagiaire(long id_Stagiaire) {
		this.id_Stagiaire = id_Stagiaire;
	}

	public String getNom_Stagiaire() {
		return nom_Stagiaire;
	}

	public void setNom_Stagiaire(String nom_Stagiaire) {
		this.nom_Stagiaire = nom_Stagiaire;
	}

	public String getPrenom_Stagiaire() {
		return prenom_Stagiaire;
	}

	public void setPrenom_Stagiaire(String prenom_Stagiaire) {
		this.prenom_Stagiaire = prenom_Stagiaire;
	}

	public String getMail_Stagiaire() {
		return mail_Stagiaire;
	}

	public void setMail_Stagiaire(String mail_Stagiaire) {
		this.mail_Stagiaire = mail_Stagiaire;
	}

	public String getTelephone() {
		return telephone;
	}

	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}

	public Date getDate_debut() {
		return date_debut;
	}

	public void setDate_debut(Date date_debut) {
		this.date_debut = date_debut;
	}

	public Date getDate_fin() {
		return date_fin;
	}

	public void setDate_fin(Date date_fin) {
		this.date_fin = date_fin;
	}

	public int getDuree() {
		return duree;
	}

	public void setDuree(int duree) {
		this.duree = duree;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getDepartement() {
		return departement;
	}

	public void setDepartement(String departement) {
		this.departement = departement;
	}

	public List<Presence> getPresences() {
		return Presences;
	}

	public void setPresences(List<Presence> presences) {
		Presences = presences;
	}
	
	
}
