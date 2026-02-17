package sn.edu.isepat.eboutique.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isepat.eboutique.entities.ProduitBettySow;

public interface ProduitBettySowRepository extends JpaRepository<ProduitBettySow, Long> {
    // Vérifie si un produit existe déjà par son nom
    boolean existsByNom(String nom);
}
