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
public class Offre {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id_Offre;
	private String titre;
	private String description;
	private Date date;
	private Date datelim;
	private String type;
	private String departement;
	
	@OneToMany(mappedBy="offre")
	private List<Condidat> Condidats =new ArrayList<Condidat>();

	
	public Date getDatelim() {
		return datelim;
	}

	public void setDatelim(Date datelim) {
		this.datelim = datelim;
	}

	public String getDepartement() {
		return departement;
	}

	public void setDepartement(String departement) {
		this.departement = departement;
	}
	
	public Offre(long id_Offre, String titre, String description, Date date, Date datelim, String type,
			String departement, List<Condidat> condidats) {
		super();
		this.id_Offre = id_Offre;
		this.titre = titre;
		this.description = description;
		this.date = date;
		this.datelim = datelim;
		this.type = type;
		this.departement = departement;
		Condidats = condidats;
	}

	public Offre() {
		super();
	}

	public long getId_Offre() {
		return id_Offre;
	}

	public void setId_Offre(long id_Offre) {
		this.id_Offre = id_Offre;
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

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public List<Condidat> getCondidats() {
		return Condidats;
	}

	public void setCondidats(List<Condidat> condidats) {
		Condidats = condidats;
	}
	
	
	
}
