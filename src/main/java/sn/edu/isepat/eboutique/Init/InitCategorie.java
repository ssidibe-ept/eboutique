package sn.edu.isepat.eboutique.Init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import sn.edu.isepat.eboutique.entities.Categorie;
import sn.edu.isepat.eboutique.entities.ProduitBettySow;
import sn.edu.isepat.eboutique.repositories.CategorieRepository;
import sn.edu.isepat.eboutique.repositories.ProduitBettySowRepository;

@Component
public class InitCategorie implements CommandLineRunner {

    private final CategorieRepository categorieRepository;
    private final ProduitBettySowRepository produitRepository;

    public InitCategorie(CategorieRepository categorieRepository,
                         ProduitBettySowRepository produitRepository) {
        this.categorieRepository = categorieRepository;
        this.produitRepository = produitRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        // Vérifie si la catégorie existe déjà
        Categorie cat = categorieRepository.findByNom("ELECTROMENAGER-SOW-BETTY");
        if (cat == null) {
            cat = new Categorie();
            cat.setNom("ELECTROMENAGER-SOW-BETTY");
            categorieRepository.save(cat);
            System.out.println("Catégorie initialisée !");
        }

        // Vérifie si le produit existe déjà
        if (!produitRepository.existsByNom("ProduitBettySow")) {
            ProduitBettySow produit = new ProduitBettySow();
            produit.setNom("ProduitBettySow");
            produit.setPrix(150.0);
            produit.setCategorie(cat);
            produitRepository.save(produit);
            System.out.println("Produit initialisé !");
        }
    }
}
