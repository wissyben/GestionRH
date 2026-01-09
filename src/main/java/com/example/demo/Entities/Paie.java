package com.example.demo.Entities;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Paie {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id_Paie;
	private int mois;
	private int annee;
	private Double salaire_net;
	private Double prime;
	private String statut_paiement;

	@ManyToOne
	private Employe employe;

	public Paie(long id_Paie, int mois, int annee, Double salaire_net, Double prime, String statut_paiement,
			Employe employe) {
		super();
		this.id_Paie = id_Paie;
		this.mois = mois;
		this.annee = annee;
		this.salaire_net = salaire_net;
		this.prime = prime;
		this.statut_paiement = statut_paiement;
		this.employe = employe;
	}

	public Paie() {
		super();
	}

	public long getId_Paie() {
		return id_Paie;
	}

	public void setId_Paie(long id_Paie) {
		this.id_Paie = id_Paie;
	}

	public int getMois() {
		return mois;
	}

	public void setMois(int mois) {
		this.mois = mois;
	}

	public int getAnnee() {
		return annee;
	}

	public void setAnnee(int annee) {
		this.annee = annee;
	}

	public Double getSalaire_net() {
		return salaire_net;
	}

	public void setSalaire_net(Double salaire_net) {
		this.salaire_net = salaire_net;
	}

	public Double getPrime() {
		return prime;
	}

	public void setPrime(Double prime) {
		this.prime = prime;
	}

	public String getStatut_paiement() {
		return statut_paiement;
	}

	public void setStatut_paiement(String statut_paiement) {
		this.statut_paiement = statut_paiement;
	}

	public Employe getEmploye() {
		return employe;
	}

	public void setEmploye(Employe employe) {
		this.employe = employe;
	}
	
	
}
