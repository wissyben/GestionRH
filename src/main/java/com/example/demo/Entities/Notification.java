package com.example.demo.Entities;

import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Notification {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private long id_Notification;
	private String message;
	private Date date;

	@ManyToOne
	private Employe employe;

	public Notification(long id_Notification, String message, Date date, Employe employe) {
		super();
		this.id_Notification = id_Notification;
		this.message = message;
		this.date = date;
		this.employe = employe;
	}

	public Notification() {
		super();
	}

	public long getId_Notification() {
		return id_Notification;
	}

	public void setId_Notification(long id_Notification) {
		this.id_Notification = id_Notification;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	public Employe getEmploye() {
		return employe;
	}

	public void setEmploye(Employe employe) {
		this.employe = employe;
	}
	
	
}
