package sn.edu.isepat.eboutique;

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
        Categorie electromenager_Sarr_fatou = new Categorie();
        electromenager_Sarr_fatou.setDescription("tres puissant");
        electromenager_Sarr_fatou.setNom("micro-onde");
        categorieRepository.save(electromenager_Sarr_fatou);
    }
}