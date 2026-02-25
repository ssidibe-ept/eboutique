package sn.edu.isepat.eboutique.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isepat.eboutique.entities.ProduitKadidia;

public interface ProduitRepository extends JpaRepository<ProduitKadidia, Integer> {
}