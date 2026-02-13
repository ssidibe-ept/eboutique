package sn.edu.isepat.eboutique.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import sn.edu.isepat.eboutique.entities.ProduitNiangPaya;

public interface ProduitNiangPayaRepository extends JpaRepository<ProduitNiangPaya, Integer> {
    // Pas besoin de code supplémentaire
}