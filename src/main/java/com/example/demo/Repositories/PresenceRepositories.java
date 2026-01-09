package com.example.demo.Repositories;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.Entities.Presence;

public interface PresenceRepositories extends JpaRepository<Presence,Long>{

	// Recherche par nom (partiel, insensible à la casse)
    @Query("SELECT p FROM Presence p WHERE LOWER(p.employe.nom_Employe) LIKE LOWER(CONCAT('%', :nom, '%'))")
    List<Presence> findByEmployeNom(@Param("nom") String nom);

    // Recherche par date exacte
    @Query("SELECT p FROM Presence p WHERE p.date = :date")
    List<Presence> findByDatet(@Param("date") Date date);

    // Recherche combinée par nom ET date
    @Query("SELECT p FROM Presence p WHERE LOWER(p.employe.nom_Employe) LIKE LOWER(CONCAT('%', :nom, '%')) AND p.date = :date")
    List<Presence> findByEmployeNomAndDate(@Param("nom") String nom, @Param("date") Date date);
}
