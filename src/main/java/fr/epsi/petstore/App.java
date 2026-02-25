package fr.epsi.petstore;

import fr.epsi.petstore.ihm.Menu;

/**
 * Point d'entrée de l'application PetStore.
 * Lance le menu console interactif.
 */
public class App {

    public static void main(String[] args) {
        new Menu().start();
    }
}
