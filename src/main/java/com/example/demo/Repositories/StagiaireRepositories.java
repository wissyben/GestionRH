package com.example.demo.Repositories;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.Entities.Stagiaire;

public interface StagiaireRepositories extends JpaRepository<Stagiaire,Long>{

	@Query("SELECT s FROM Stagiaire s WHERE LOWER(s.nom_Stagiaire) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(s.prenom_Stagiaire) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	List<Stagiaire> findByNomOrPrenomContainingIgnoreCase(@Param("keyword") String keyword);


}
