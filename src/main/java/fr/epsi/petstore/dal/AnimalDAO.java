package fr.epsi.petstore.dal;

import fr.epsi.petstore.bo.Animal;

/**
 * DAO spécifique pour l'entité Animal.
 */
public class AnimalDAO extends DAO<Animal, Long> {

    public AnimalDAO() {
        super(Animal.class);
    }
}