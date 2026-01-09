package com.example.demo.Repositories;

import java.util.List;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.Entities.Offre;

public interface OffreRepositories extends JpaRepository<Offre,Long>{

	@Query("SELECT o FROM Offre o WHERE " +
	           "LOWER(o.titre) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
	           "LOWER(o.description) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	List<Offre> searchByKeyword(@Param("keyword") String keyword);

    // Recherche par type uniquement
    List<Offre> findByType(String type);

    // Recherche par mot-clé et type
    @Query("SELECT o FROM Offre o WHERE " +
           "(LOWER(o.titre) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
           "LOWER(o.type) LIKE LOWER(CONCAT('%', :keyword, '%'))) AND o.type = :type")
    List<Offre> searchByKeywordAndType(@Param("keyword") String keyword, @Param("type") String type);
    
    @Query("SELECT o FROM Offre o WHERE o.type IN :types")
    List<Offre> findByTypeIn(@Param("types") List<String> types);

}
