package sn.edu.isepat.eboutique.init;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import sn.edu.isepat.eboutique.entities.ProduitDieynabaFaye;
import sn.edu.isepat.eboutique.repositories.ProduitDieynabaFayeRepository;

@Component

public class InitProduit implements CommandLineRunner {

    private final ProduitDieynabaFayeRepository produitDieynabaFayeRepository;

    public InitProduit(ProduitDieynabaFayeRepository produitDieynabaFayeRepository) {
        this.produitDieynabaFayeRepository = produitDieynabaFayeRepository;
    } .

    @Override
    public void run(String... args)throws Exception {
        System.out.println("initialisation des categories");


        ProduitDieynabaFaye mini_machine=new ProduitDieynabaFaye();
        mini_machine.setNom("mini_machine a lave");
        mini_machine.setDescription("mini machine a laver 2kg automatique");



       produitDieynabaFayeRepository.save(mini_machine);


    }

}
