package com.iset.backendecommerce.entities;
import jakarta.persistence.*;

@Entity
@Table(name = "produits")
public class Produit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idProd;

    @Column(nullable = false, length = 100)
    private String libelle;

    @Column(nullable = false)
    private float pu;

    private String image;

    @Column(nullable = false)
    private int qte;

    // Many products belong to one category
    @ManyToOne
    @JoinColumn(name = "categorie_id")
    private Categorie categorie;

    // --- Constructors ---
    public Produit() {
    }

    public Produit(Long idProd, String libelle, float pu, String image, int qte, Categorie categorie) {
        this.idProd = idProd;
        this.libelle = libelle;
        this.pu = pu;
        this.image = image;
        this.qte = qte;
        this.categorie = categorie;
    }

    // --- Getters and Setters ---
    public Long getIdProd() {
        return idProd;
    }

    public void setIdProd(Long idProd) {
        this.idProd = idProd;
    }

    public String getLibelle() {
        return libelle;
    }

    public void setLibelle(String libelle) {
        this.libelle = libelle;
    }

    public float getPu() {
        return pu;
    }

    public void setPu(float pu) {
        this.pu = pu;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public int getQte() {
        return qte;
    }

    public void setQte(int qte) {
        this.qte = qte;
    }

    public Categorie getCategorie() {
        return categorie;
    }

    public void setCategorie(Categorie categorie) {
        this.categorie = categorie;
    }

    @Override
    public String toString() {
        return "Produit{" +
                "idProd=" + idProd +
                ", libelle='" + libelle + '\'' +
                ", pu=" + pu +
                ", image='" + image + '\'' +
                ", qte=" + qte +
                '}';
    }
}
