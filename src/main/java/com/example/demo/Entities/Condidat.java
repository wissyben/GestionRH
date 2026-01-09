package com.example.demo.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Condidat {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id_Condidat;
	private String nom;
	private String mail;
	private String cv;
	private String lettre_mot;
	private String status;
	private Integer score;
	
	@ManyToOne
	private Offre offre;

	public Condidat(long id_Condidat, String nom, String mail, String cv, String lettre_mot, String status,
			Integer score, Offre offre) {
		super();
		this.id_Condidat = id_Condidat;
		this.nom = nom;
		this.mail = mail;
		this.cv = cv;
		this.lettre_mot = lettre_mot;
		this.status = status;
		this.score = score;
		this.offre = offre;
	}

	public Integer getScore() {
		return score;
	}

	public void setScore(Integer score) {
		this.score = score;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public String getNom() {
		return nom;
	}

	public void setNom(String nom) {
		this.nom = nom;
	}

	public String getMail() {
		return mail;
	}

	public void setMail(String mail) {
		this.mail = mail;
	}

	public Condidat() {
		super();
	}

	public long getId_Condidat() {
		return id_Condidat;
	}

	public void setId_Condidat(long id_Condidat) {
		this.id_Condidat = id_Condidat;
	}

	public String getCv() {
		return cv;
	}

	public void setCv(String cv) {
		this.cv = cv;
	}

	public String getLettre_mot() {
		return lettre_mot;
	}

	public void setLettre_mot(String lettre_mot) {
		this.lettre_mot = lettre_mot;
	}

	public Offre getOffre() {
		return offre;
	}

	public void setOffre(Offre offre) {
		this.offre = offre;
	}
	
	
}
