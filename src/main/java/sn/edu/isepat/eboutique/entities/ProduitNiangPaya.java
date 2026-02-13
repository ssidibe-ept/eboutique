package sn.edu.isepat.eboutique.entities;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
public class ProduitNiangPaya implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 100, nullable = false)
    private String nom;

    private String description;

    // Constructeur par défaut (obligatoire pour JPA)
    public ProduitNiangPaya() {
    }

    // Constructeur avec paramètres
    public ProduitNiangPaya(String nom, String description) {
        this.nom = nom;
        this.description = description;
    }

    // GETTERS ET SETTERS (ce qui manquait !!!)
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}