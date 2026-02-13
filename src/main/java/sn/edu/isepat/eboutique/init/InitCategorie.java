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
    public void run(String ...args) throws Exception {
        System.out.println("###Initialisation des Categories");

        Categorie Electromenager_Abdoulaye_SAMBA = new Categorie();
        Electromenager_Abdoulaye_SAMBA.setNom("Machine à passer");
        Electromenager_Abdoulaye_SAMBA.setDescription("Des machines de hauts qualités");

        categorieRepository.save(Electromenager_Abdoulaye_SAMBA);
    }
}
