package com.example.demo.Entities;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Conge {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id_Conge;
	private Date date_debut;
	private Date date_fin;
	private String statut;
	private String type;
	private String motif;

	@ManyToOne
	private Employe employe;

	

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
	
	public Conge(long id_Conge, Date date_debut, Date date_fin, String statut, String type, String motif,
			Employe employe) {
		super();
		this.id_Conge = id_Conge;
		this.date_debut = date_debut;
		this.date_fin = date_fin;
		this.statut = statut;
		this.type = type;
		this.motif = motif;
		this.employe = employe;
	}

	public String getMotif() {
		return motif;
	}

	public void setMotif(String motif) {
		this.motif = motif;
	}

	public Conge() {
		super();
	}

	public long getId_Conge() {
		return id_Conge;
	}

	public void setId_Conge(long id_Conge) {
		this.id_Conge = id_Conge;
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

	public String getStatut() {
		return statut;
	}

	public void setStatut(String statut) {
		this.statut = statut;
	}

	public Employe getEmploye() {
		return employe;
	}

	public void setEmploye(Employe employe) {
		this.employe = employe;
	}
	
	
}
