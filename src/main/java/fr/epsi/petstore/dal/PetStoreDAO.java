package fr.epsi.petstore.dal;

import java.util.List;
import fr.epsi.petstore.bo.Animal;
import fr.epsi.petstore.bo.PetStore;
import jakarta.persistence.EntityManager;

/**
 * DAO spécifique pour l'entité PetStore.
 */
public class PetStoreDAO extends DAO<PetStore, Long> {

    public PetStoreDAO() {
        super(PetStore.class);
    }

    public List<Animal> findAnimalsByPetStoreId(Long petStoreId) {
        EntityManager em = getEntityManager();
        try {
            return em.createQuery(
                    "SELECT a FROM Animal a WHERE a.petStore.id = :storeId", Animal.class)
                    .setParameter("storeId", petStoreId)
                    .getResultList();
        } finally {
            em.close();
        }
    }
}