package sn.edu.isepat.eboutique.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import sn.edu.isepat.eboutique.entities.Categorie;
import sn.edu.isepat.eboutique.repositories.CategorieRepository;

@Component
public class InitCategorie implements CommandLineRunner {

    private final CategorieRepository categorieRepository;

    public InitCategorie(CategorieRepository categorieRepository) {
        this.categorieRepository = categorieRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        Categorie electromenager_Niang_Paya = new Categorie();
        electromenager_Niang_Paya.setDescription("tres puissant");
        electromenager_Niang_Paya.setNom("frigo");
        categorieRepository.save(electromenager_Niang_Paya);
        System.out.println("Catégorie sauvegardée avec succès !");
    }
}