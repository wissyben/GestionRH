package com.example.demo.Entities;

import java.sql.Date;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Evaluation {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id_Evaluation;
	private Date date;
	private Double note;
	private String commantaire;

	@ManyToMany(mappedBy="Evaluations")
	private List<Employe> employe;

	

	public Evaluation(long id_Evaluation, Date date, Double note, String commantaire, List<Employe> employe) {
		super();
		this.id_Evaluation = id_Evaluation;
		this.date = date;
		this.note = note;
		this.commantaire = commantaire;
		this.employe = employe;
	}

	public Evaluation() {
		super();
	}

	public long getId_Evaluation() {
		return id_Evaluation;
	}

	public void setId_Evaluation(long id_Evaluation) {
		this.id_Evaluation = id_Evaluation;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public Double getNote() {
		return note;
	}

	public void setNote(Double note) {
		this.note = note;
	}

	public String getCommantaire() {
		return commantaire;
	}

	public void setCommantaire(String commantaire) {
		this.commantaire = commantaire;
	}

	public List<Employe> getEmploye() {
		return employe;
	}

	public void setEmploye(List<Employe> employe) {
		this.employe = employe;
	}

	
	
	
}
