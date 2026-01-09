package com.example.demo.Entities;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Contrat {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id_Contrat;
	private String type_contrat;
	private Date date_debut;
	private Date date_fin;

	@ManyToOne
	private Employe employe;

	public Contrat(long id_Contrat, String type_contrat, Date date_debut, Date date_fin, Employe employe) {
		super();
		this.id_Contrat = id_Contrat;
		this.type_contrat = type_contrat;
		this.date_debut = date_debut;
		this.date_fin = date_fin;
		this.employe = employe;
	}

	public Contrat() {
		super();
	}

	public long getId_Contrat() {
		return id_Contrat;
	}

	public void setId_Contrat(long id_Contrat) {
		this.id_Contrat = id_Contrat;
	}

	public String getType_contrat() {
		return type_contrat;
	}

	public void setType_contrat(String type_contrat) {
		this.type_contrat = type_contrat;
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

	public Employe getEmploye() {
		return employe;
	}

	public void setEmploye(Employe employe) {
		this.employe = employe;
	}
	
	
	
}
