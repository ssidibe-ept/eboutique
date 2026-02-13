package sn.edu.isepat.eboutique.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import sn.edu.isepat.eboutique.entities.ProduitNiangPaya;
import sn.edu.isepat.eboutique.repositories.ProduitNiangPayaRepository;

@Component
public class InitProduit implements CommandLineRunner {

    private final ProduitNiangPayaRepository produitNiangPayaRepository;

    public InitProduit(ProduitNiangPayaRepository produitNiangPayaRepository) {
        this.produitNiangPayaRepository = produitNiangPayaRepository;
    }

    @Override
    public void run(String... args) {
        System.out.println("Initialisation des produits...");

        // Soit vous supprimez l'ancien et créez le nouveau
        if (produitNiangPayaRepository.count() > 0) {
            produitNiangPayaRepository.deleteAll();
        }

        // Créer le produit avec les nouvelles valeurs
        ProduitNiangPaya paya = new ProduitNiangPaya();
        paya.setNom("micro-four");
        paya.setDescription("tres puissant");
        produitNiangPayaRepository.save(paya);

        System.out.println("Produit 'micro-four' sauvegardé avec succès !");
    }
}