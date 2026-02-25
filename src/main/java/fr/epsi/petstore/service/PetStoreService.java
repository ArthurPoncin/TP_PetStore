package fr.epsi.petstore.service;

import fr.epsi.petstore.bo.*;
import fr.epsi.petstore.dal.*;

import java.util.Date;
import java.util.List;

/**
 * Service de gestion de l'animalerie.
 */
public class PetStoreService {

    private final PetStoreDAO petStoreDAO = new PetStoreDAO();
    private final AddressDAO addressDAO = new AddressDAO();
    private final AnimalDAO animalDAO = new AnimalDAO();
    private final ProductDAO productDAO = new ProductDAO();

    public void initialiserDonnees() {
        Address a1 = addressDAO.save(new Address(null, "10", "Rue des Chiens", "75000", "Paris"));
        Address a2 = addressDAO.save(new Address(null, "20", "Avenue des Chats", "69000", "Lyon"));
        Address a3 = addressDAO.save(new Address(null, "30", "Boulevard des Poissons", "33000", "Bordeaux"));

        PetStore p1 = new PetStore("Paris Pets", "Jean Dupont");
        p1.assignAddress(a1);
        p1 = petStoreDAO.save(p1);

        PetStore p2 = new PetStore("Lyon Animaux", "Jeanne Martin");
        p2.assignAddress(a2);
        p2 = petStoreDAO.save(p2);

        PetStore p3 = new PetStore("Bordeaux Aquarium", "Pierre Durand");
        p3.assignAddress(a3);
        p3 = petStoreDAO.save(p3);

        Product prod1 = productDAO.save(new Product(null, "CROQ01", "Croquettes Premium", ProdType.FOOD, 15.99));
        Product prod2 = productDAO.save(new Product(null, "JOU01", "Arbre à chat", ProdType.ACCESSORY, 45.50));
        Product prod3 = productDAO.save(new Product(null, "AQU01", "Filtre Aquarium", ProdType.CLEANING, 12.00));

        p1.addProduct(prod1);
        p1.addProduct(prod2);
        petStoreDAO.save(p1);
        p3.addProduct(prod3);
        petStoreDAO.save(p3);

        Cat c1 = new Cat(new Date(), "Roux", p1, "CHIP-999");
        Cat c2 = new Cat(new Date(), "Noir", p2, "CHIP-888");
        Cat c3 = new Cat(new Date(), "Blanc", p3, "CHIP-777");

        Fish f1 = new Fish(new Date(), "Rouge", p1, FishLivEnv.FRESH_WATER);
        Fish f2 = new Fish(new Date(), "Bleu", p3, FishLivEnv.SEA_WATER);
        Fish f3 = new Fish(new Date(), "Orange", p3, FishLivEnv.SEA_WATER);

        animalDAO.save(c1);
        animalDAO.save(c2);
        animalDAO.save(c3);
        animalDAO.save(f1);
        animalDAO.save(f2);
        animalDAO.save(f3);

        System.out.println("Données initialisées avec succès !");
    }

    public List<PetStore> listerAnimaleries() {
        return petStoreDAO.findAll();
    }

    public void afficherAnimauxDuneAnimalerie(Long petStoreId) {
        List<Animal> animaux = petStoreDAO.findAnimalsByPetStoreId(petStoreId);
        System.out.println("--- Animaux trouvés pour l'animalerie N°" + petStoreId + " ---");
        if (animaux.isEmpty()) {
            System.out.println("Aucun animal trouvé.");
        } else {
            for (Animal a : animaux) {
                System.out.println("- " + a.getClass().getSimpleName() + " : " + a.getCouleur());
            }
        }
    }
}