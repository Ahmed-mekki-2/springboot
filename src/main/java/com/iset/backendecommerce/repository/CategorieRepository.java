package com.iset.backendecommerce.repository;

import com.iset.backendecommerce.entities.Categorie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategorieRepository extends JpaRepository<Categorie, Long> {

    // Example: you can add custom query methods if needed
    Categorie findByDesignation(String designation);
}
