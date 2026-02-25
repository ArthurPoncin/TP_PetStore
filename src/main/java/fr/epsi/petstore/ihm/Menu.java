package fr.epsi.petstore.ihm;

import java.util.List;
import java.util.Scanner;

import fr.epsi.petstore.bo.PetStore;
import fr.epsi.petstore.dal.JPAUtil;
import fr.epsi.petstore.service.PetStoreService;

/**
 * IHM en console.
 */
public class Menu {

    private final Scanner scanner = new Scanner(System.in);
    private final PetStoreService service = new PetStoreService();

    public void start() {
        if (service.listerAnimaleries().isEmpty()) {
            service.initialiserDonnees();
        }

        boolean running = true;
        while (running) {
            afficherMenu();
            String choix = scanner.nextLine().trim();
            switch (choix) {
                case "1" -> choisirAnimalerie();
                case "2" -> listerAnimaleries();
                case "0" -> running = false;
                default -> System.out.println("Choix invalide, réessayez.");
            }
        }
        JPAUtil.close();
        System.out.println("Au revoir !");
    }

    private void afficherMenu() {
        System.out.println();
        System.out.println("=== PetStore ===");
        System.out.println("1. Afficher les animaux d'une animalerie");
        System.out.println("2. Lister toutes les animaleries");
        System.out.println("0. Quitter");
        System.out.print("Votre choix : ");
    }

    private void listerAnimaleries() {
        List<PetStore> stores = service.listerAnimaleries();
        if (stores.isEmpty()) {
            System.out.println("Aucune animalerie en base.");
        } else {
            System.out.println("--- Animaleries ---");
            for (PetStore ps : stores) {
                System.out.println("  [" + ps.getId() + "] " + ps.getName()
                        + " — gérant : " + ps.getManagerName());
            }
        }
    }

    private void choisirAnimalerie() {
        listerAnimaleries();
        System.out.print("Entrez l'ID de l'animalerie : ");
        try {
            Long id = Long.parseLong(scanner.nextLine().trim());
            service.afficherAnimauxDuneAnimalerie(id);
        } catch (NumberFormatException e) {
            System.out.println("ID invalide.");
        }
    }
}
