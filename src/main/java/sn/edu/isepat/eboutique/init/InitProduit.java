package sn.edu.isepat.eboutique.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import lombok.RequiredArgsConstructor;

import sn.edu.isepat.eboutique.entities.ProduitKadidia;
import sn.edu.isepat.eboutique.entities.Categorie;
import sn.edu.isepat.eboutique.repositories.ProduitRepository;
import sn.edu.isepat.eboutique.repositories.CategorieRepository;

import java.math.BigDecimal;

@Component
@RequiredArgsConstructor
public class InitProduit implements CommandLineRunner {

    private final ProduitRepository produitRepository;
    private final CategorieRepository categorieRepository;

    @Override
    public void run(String... args) {

        String nomCategorie = "ELECTROMENAGER-VOTRENOM-PRENOM";

        // Vérifier si la catégorie existe
        Categorie categorie = categorieRepository.findByNom(nomCategorie);

        if (categorie != null) {

            // Vérifier si le produit existe déjà
            if (produitRepository.findAll().isEmpty()) {

                ProduitKadidia produit = new ProduitKadidia();
                produit.setNom("Refrigerateur Samsung");
                produit.setDescription("Réfrigérateur grande capacité");
                produit.setPrix(new BigDecimal("350000"));
                produit.setQuantite(10);
                produit.setCategorie(categorie);

                produitRepository.save(produit);

                System.out.println("Produit créé avec succès !");
            } else {
                System.out.println("Produit déjà existant.");
            }

        } else {
            System.out.println("Catégorie non trouvée !");
        }
    }
}