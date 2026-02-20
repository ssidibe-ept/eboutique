@Configuration
public class InitCategorie {

    @Bean
    CommandLineRunner init(CategorieRepository categorieRepository) {
        return args -> {

            Categorie categorie = new Categorie();

            categorie.setNom("ELECTROMENAGER-BA-AMINATA");

            categorieRepository.save(categorie);

            System.out.println("Categorie créée !");
        };
    }
}