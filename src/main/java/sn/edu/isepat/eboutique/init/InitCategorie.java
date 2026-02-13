package sn.edu.isepat.eboutique.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import sn.edu.isepat.eboutique.entities.Categorie;
import sn.edu.isepat.eboutique.repositories.CategorieRepository;


@Component
public class InitCategorie implements CommandLineRunner{

    private final CategorieRepository categorieRepository;

    public InitCategorie(CategorieRepository categorieRepository) {
        this.categorieRepository = categorieRepository;
    }

    @Override
    public void run(String... args)throws Exception {
        System.out.println("initialisation des categories");

        Categorie ELECTROMENAGER_FAYE_DIEYNABA=new Categorie();
        ELECTROMENAGER_FAYE_DIEYNABA.setNom("Machine à Laver  ") ;
        ELECTROMENAGER_FAYE_DIEYNABA.setDescription("machine a laver 7kg automatique");

        categorieRepository.save(ELECTROMENAGER_FAYE_DIEYNABA);

    }




}
