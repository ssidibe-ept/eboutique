package sn.edu.isepat.eboutique.entities;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
public class Categorie implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 100, nullable = false)
    private String nom;

    private String description;

    // Constructeur par défaut
    public Categorie() {
    }

    // Constructeur avec paramètres
    public Categorie(String nom, String description) {
        this.nom = nom;
        this.description = description;
    }

    // Getters et Setters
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