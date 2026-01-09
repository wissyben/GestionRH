package com.example.demo.Entities;


import java.sql.Date;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Formation {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id_Formation;
	private String titre;
	private String description;
	private String type;
	private Date date_debut;
	private Date date_fin;
	private String status;
	private String link;
	
	@ManyToMany(mappedBy="Formations")
	private List<Employe> employe;
	
	public Formation(long id_Formation, String titre, String description, String type, Date date_debut, Date date_fin,
			String status, String link, List<Employe> employe) {
		super();
		this.id_Formation = id_Formation;
		this.titre = titre;
		this.description = description;
		this.type = type;
		this.date_debut = date_debut;
		this.date_fin = date_fin;
		this.status = status;
		this.link = link;
		this.employe = employe;
	}

	public long getId_Formation() {
		return id_Formation;
	}

	public String getLink() {
		return link;
	}

	public void setLink(String link) {
		this.link = link;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void setId_Formation(long id_Formation) {
		this.id_Formation = id_Formation;
	}

	public String getTitre() {
		return titre;
	}

	public void setTitre(String titre) {
		this.titre = titre;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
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

	public List<Employe> getEmploye() {
		return employe;
	}

	public void setEmploye(List<Employe> employe) {
		this.employe = employe;
	}

	public Formation() {
		super();
	}
	
	
}
