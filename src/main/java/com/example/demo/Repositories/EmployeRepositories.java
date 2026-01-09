package com.example.demo.Repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.Entities.Employe;

public interface EmployeRepositories extends JpaRepository<Employe,Long>{

	@Query("SELECT e FROM Employe e WHERE " +
		       "LOWER(e.nom_Employe) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
		       "LOWER(e.prenom_Employe) LIKE LOWER(CONCAT('%', :keyword, '%'))")
		List<Employe> searchByKeyword(@Param("keyword") String keyword);
	
	List<Employe> findByDepartementIgnoreCase(String departement);
	
	@Query(value = "SELECT * FROM employe ORDER BY RAND() LIMIT 6", nativeQuery = true)
	List<Employe> findSixRandomEmployes();
	
	// Méthode pour l'authentification
    @Query("SELECT e FROM Employe e WHERE e.email_Employe = :email AND e.motDePasse = :password")
    Optional<Employe> login(@Param("email") String email, @Param("password") String password);


}
