package fr.epsi.petstore.dal;

import fr.epsi.petstore.bo.Product;

/**
 * DAO spécifique pour l'entité Product.
 */
public class ProductDAO extends DAO<Product, Long> {

    public ProductDAO() {
        super(Product.class);
    }
}