package com.example.demo.Entities;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;

@Entity
public class Employe {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id_Employe;
	private String nom_Employe;
	private String prenom_Employe;
	private String email_Employe;
	private String motDePasse;
	private String telphone;
	private Date date_embauche;
	private String post;
	private String role;
	private Double salaire;
	private String statut;
	private String departement;
	private String type;

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@OneToMany(mappedBy="employe")
	private List<Notification> Notifications =new ArrayList<Notification>();
	
	@OneToMany(mappedBy="employe")
	private List<Contrat> Contrats =new ArrayList<Contrat>();
	
	@OneToMany(mappedBy="employe")
	private List<Presence> Presences =new ArrayList<Presence>();
	
	@ManyToMany
	@JoinTable(name="employe-Evaluation",joinColumns=@JoinColumn(name="id_Employe"),inverseJoinColumns=@JoinColumn(name="id_Evaluation"))
	private List<Evaluation> Evaluations;
	
	@ManyToMany
	@JoinTable(name="employe-Formation",joinColumns=@JoinColumn(name="id_Employe"),inverseJoinColumns=@JoinColumn(name="id_Formation"))
	private List<Formation> Formations;
	
	@OneToMany(mappedBy="employe")
	private List<Conge> Conges =new ArrayList<Conge>();
	
	@OneToMany(mappedBy="employe")
	private List<Paie> Paies =new ArrayList<Paie>();

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public List<Formation> getFormations() {
		return Formations;
	}

	public void setFormations(List<Formation> formations) {
		Formations = formations;
	}

	public Employe(long id_Employe, String nom_Employe, String prenom_Employe, String email_Employe, String motDePasse,
			String telphone, Date date_embauche, String post, String role, Double salaire, String statut,
			String departement, String type, List<Notification> notifications, List<Contrat> contrats,
			List<Presence> presences, List<Evaluation> evaluations, List<Formation> formations, List<Conge> conges,
			List<Paie> paies) {
		super();
		this.id_Employe = id_Employe;
		this.nom_Employe = nom_Employe;
		this.prenom_Employe = prenom_Employe;
		this.email_Employe = email_Employe;
		this.motDePasse = motDePasse;
		this.telphone = telphone;
		this.date_embauche = date_embauche;
		this.post = post;
		this.role = role;
		this.salaire = salaire;
		this.statut = statut;
		this.departement = departement;
		this.type = type;
		Notifications = notifications;
		Contrats = contrats;
		Presences = presences;
		Evaluations = evaluations;
		Formations = formations;
		Conges = conges;
		Paies = paies;
	}

	public Employe() {
		super();
	}

	public String getMotDePasse() {
		return motDePasse;
	}

	public void setMotDePasse(String motDePasse) {
		this.motDePasse = motDePasse;
	}

	public long getId_Employe() {
		return id_Employe;
	}

	public void setId_Employe(long id_Employe) {
		this.id_Employe = id_Employe;
	}

	public String getNom_Employe() {
		return nom_Employe;
	}

	public void setNom_Employe(String nom_Employe) {
		this.nom_Employe = nom_Employe;
	}

	public String getPrenom_Employe() {
		return prenom_Employe;
	}

	public void setPrenom_Employe(String prenom_Employe) {
		this.prenom_Employe = prenom_Employe;
	}

	public String getEmail_Employe() {
		return email_Employe;
	}

	public void setEmail_Employe(String email_Employe) {
		this.email_Employe = email_Employe;
	}

	public String getTelphone() {
		return telphone;
	}

	public void setTelphone(String telphone) {
		this.telphone = telphone;
	}

	public Date getDate_embauche() {
		return date_embauche;
	}

	public void setDate_embauche(Date date_embauche) {
		this.date_embauche = date_embauche;
	}

	public String getPost() {
		return post;
	}

	public void setPost(String post) {
		this.post = post;
	}

	public Double getSalaire() {
		return salaire;
	}

	public void setSalaire(Double salaire) {
		this.salaire = salaire;
	}

	public String getStatut() {
		return statut;
	}

	public void setStatut(String statut) {
		this.statut = statut;
	}

	public String getDepartement() {
		return departement;
	}

	public void setDepartement(String departement) {
		this.departement = departement;
	}

	public List<Notification> getNotifications() {
		return Notifications;
	}

	public void setNotifications(List<Notification> notifications) {
		Notifications = notifications;
	}

	public List<Contrat> getContrats() {
		return Contrats;
	}

	public void setContrats(List<Contrat> contrats) {
		Contrats = contrats;
	}

	public List<Presence> getPresences() {
		return Presences;
	}

	public void setPresences(List<Presence> presences) {
		Presences = presences;
	}

	public List<Evaluation> getEvaluations() {
		return Evaluations;
	}

	public void setEvaluations(List<Evaluation> evaluations) {
		Evaluations = evaluations;
	}

	public List<Conge> getConges() {
		return Conges;
	}

	public void setConges(List<Conge> conges) {
		Conges = conges;
	}

	public List<Paie> getPaies() {
		return Paies;
	}

	public void setPaies(List<Paie> paies) {
		Paies = paies;
	}
	
	
}
