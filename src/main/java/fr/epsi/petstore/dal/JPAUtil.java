package fr.epsi.petstore.dal;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Utilitaire singleton pour gérer l'EntityManagerFactory JPA.
 */
public class JPAUtil {
    private static final String PERSISTENCE_UNIT_NAME = "petstore-pu";
    private static EntityManagerFactory factory;

    private JPAUtil() {
    }

    public static EntityManagerFactory getEntityManagerFactory() {
        if (factory == null || !factory.isOpen()) {
            factory = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
        }
        return factory;
    }

    public static void close() {
        if (factory != null && factory.isOpen()) {
            factory.close();
        }
    }
}
