package fr.epsi.petstore.dal;

import fr.epsi.petstore.bo.Address;

/**
 * DAO spécifique pour l'entité Address.
 */
public class AddressDAO extends DAO<Address, Long> {

    public AddressDAO() {
        super(Address.class);
    }
}