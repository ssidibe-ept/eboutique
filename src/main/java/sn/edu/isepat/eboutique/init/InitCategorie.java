package sn.edu.isepat.eboutique.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Autowired;
import sn.edu.isepat.eboutique.entities.Categorie;
import sn.edu.isepat.eboutique.repositories.CategorieRepository;

@Component
public class InitCategorie implements CommandLineRunner {

    @Autowired
    private CategorieRepository categorieRepository;

    @Override
    public void run(String... args) throws Exception {
        // Vérifier si la catégorie existe déjà
        String nomCategorie = "ELECTROMENAGER-KADIDIA-BA"; // change ton nom ici
        if (categorieRepository.findByNom(nomCategorie) == null) {
            Categorie cat = new Categorie();
            cat.setNom(nomCategorie);
            cat.setDescription("Catégorie initiale créée au démarrage");
            categorieRepository.save(cat);
            System.out.println("Catégorie " + nomCategorie + " créée avec succès !");
        } else {
            System.out.println("Catégorie " + nomCategorie + " existe déjà.");
        }
    }
}