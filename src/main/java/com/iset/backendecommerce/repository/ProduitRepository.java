package com.iset.backendecommerce.repository;

import com.iset.backendecommerce.entities.Produit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProduitRepository extends JpaRepository<Produit, Long> {
    List<Produit> findByLibelleContainingIgnoreCase(String libelle);
}
