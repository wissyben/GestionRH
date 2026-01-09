package com.example.demo.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.demo.Entities.Conge;

public interface CongeRepositories extends JpaRepository<Conge,Long>{

	List<Conge> findByStatut(String statut);
	
	long countByStatut(String statut);
	long countByStatutNot(String statut);

}
