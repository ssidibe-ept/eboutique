package sn.edu.isepat.eboutique.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import sn.edu.isepat.eboutique.entities.Categorie;
import sn.edu.isepat.eboutique.repositories.CategorieRepository;

@Configuration
public class InitCategorie {

    @Bean
    CommandLineRunner initDatabase(CategorieRepository categorieRepository) {
        return args -> {

            String nomCategorie = "ELECTROMENAGER-AMINATA-HAROUNA";

            if (categorieRepository.findByNom(nomCategorie) == null) {
                Categorie categorie = new Categorie();
                categorie.setNom(nomCategorie);
                categorie.setDescription("Catégorie créée automatiquement");
                categorieRepository.save(categorie);

                System.out.println("Catégorie créée : " + nomCategorie);
            } else {
                System.out.println("Catégorie déjà existante.");
            }
        };
    }
}
