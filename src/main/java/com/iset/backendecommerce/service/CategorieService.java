package com.iset.backendecommerce.service;

import com.iset.backendecommerce.entities.Categorie;
import com.iset.backendecommerce.repository.CategorieRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CategorieService {

    private final CategorieRepository categorieRepository;

    public CategorieService(CategorieRepository categorieRepository) {
        this.categorieRepository = categorieRepository;
    }

    public Categorie saveCategorie(Categorie categorie) {
        return categorieRepository.save(categorie);
    }

    public List<Categorie> getAllCategories() {
        return categorieRepository.findAll();
    }

    public Optional<Categorie> getCategorieById(Long id) {
        return categorieRepository.findById(id);
    }

    public void deleteCategorie(Long id) {
        categorieRepository.deleteById(id);
    }

    public Categorie getCategorieByDesignation(String designation) {
        return categorieRepository.findByDesignation(designation);
    }
}
