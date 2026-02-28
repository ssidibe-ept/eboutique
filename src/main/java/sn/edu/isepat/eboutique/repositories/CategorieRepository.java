package sn.edu.isepat.eboutique.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isepat.eboutique.entities.Categorie;

public interface CategorieRepository extends JpaRepository<Categorie, Long> {
    // Vérifie si une catégorie existe déjà par son nom
    boolean existsByNom(String nom);

    // Permet de récupérer une catégorie par son nom
    Categorie findByNom(String nom);
}
