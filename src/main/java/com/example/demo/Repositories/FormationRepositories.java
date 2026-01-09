package com.example.demo.Repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.example.demo.Entities.Formation;

public interface FormationRepositories extends JpaRepository<Formation,Long> {

	@Query("SELECT f FROM Formation f WHERE " +
	           "(:keyword IS NULL OR LOWER(f.titre) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(f.description) LIKE LOWER(CONCAT('%', :keyword, '%'))) AND " +
	           "(:type IS NULL OR f.type = :type)")
	    List<Formation> findByTitreContainingIgnoreCaseOrDescriptionContainingIgnoreCaseAndType(
	            @Param("keyword") String keyword,
	            @Param("keyword") String description,
	            @Param("type") String type);
}
