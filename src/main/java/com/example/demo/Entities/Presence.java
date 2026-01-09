package com.example.demo.Entities;

import java.sql.Date;
import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Presence {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id_Presence;
	private Date date;
	private LocalTime heurs_arrivee;
	private LocalTime heurs_depart;

	@ManyToOne
	@JoinColumn(name = "employe_id")
	private Employe employe;
	
	@ManyToOne
	private Stagiaire stagiaire;

	public Presence(long id_Presence, Date date, LocalTime heurs_arrivee, LocalTime heurs_depart, Employe employe,
			Stagiaire stagiaire) {
		super();
		this.id_Presence = id_Presence;
		this.date = date;
		this.heurs_arrivee = heurs_arrivee;
		this.heurs_depart = heurs_depart;
		this.employe = employe;
		this.stagiaire = stagiaire;
	}

	public Presence() {
		super();
	}

	public long getId_Presence() {
		return id_Presence;
	}

	public void setId_Presence(long id_Presence) {
		this.id_Presence = id_Presence;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public LocalTime getHeurs_arrivee() {
		return heurs_arrivee;
	}

	public void setHeurs_arrivee(LocalTime heurs_arrivee) {
		this.heurs_arrivee = heurs_arrivee;
	}

	public LocalTime getHeurs_depart() {
		return heurs_depart;
	}

	public void setHeurs_depart(LocalTime heurs_depart) {
		this.heurs_depart = heurs_depart;
	}

	public Employe getEmploye() {
		return employe;
	}

	public void setEmploye(Employe employe) {
		this.employe = employe;
	}

	public Stagiaire getStagiaire() {
		return stagiaire;
	}

	public void setStagiaire(Stagiaire stagiaire) {
		this.stagiaire = stagiaire;
	}
	
	

}
