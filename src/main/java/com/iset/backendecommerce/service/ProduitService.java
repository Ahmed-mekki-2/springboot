package com.iset.backendecommerce.service;

import com.iset.backendecommerce.entities.Produit;
import com.iset.backendecommerce.repository.ProduitRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProduitService {

    private final ProduitRepository produitRepository;

    public ProduitService(ProduitRepository produitRepository) {
        this.produitRepository = produitRepository;
    }


    public Produit saveProduit(Produit produit) {
        return produitRepository.save(produit);
    }

    public List<Produit> getAllProduits() {
        return produitRepository.findAll();
    }


    public Optional<Produit> getProduitById(Long id) {
        return produitRepository.findById(id);
    }


    public void deleteProduit(Long id) {
        produitRepository.deleteById(id);
    }


    public List<Produit> getProduitsByLibelle(String libelle) {
        return produitRepository.findByLibelleContainingIgnoreCase(libelle);
    }
}
