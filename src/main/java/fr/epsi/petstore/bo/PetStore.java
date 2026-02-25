package fr.epsi.petstore.bo;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

/**
 * Entité JPA représentant une animalerie.
 */
@Entity
@Table(name = "petstore")
public class PetStore {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String managerName;

    @OneToOne
    @JoinColumn(name = "address_id", nullable = false)
    private Address address;

    @ManyToMany
    @JoinTable(name = "petstore_product", joinColumns = @JoinColumn(name = "petstore_id"), inverseJoinColumns = @JoinColumn(name = "product_id"))
    private Set<Product> products = new HashSet<>();

    @OneToMany(mappedBy = "petStore", cascade = jakarta.persistence.CascadeType.ALL, orphanRemoval = true)
    private List<Animal> animals = new ArrayList<>();

    public PetStore() {
    }

    public PetStore(String name, String managerName) {
        this.name = name;
        this.managerName = managerName;
    }

    public void addAnimal(Animal animal) {
        animals.add(animal);
        animal.setPetStore(this);
    }

    public void removeAnimal(Animal animal) {
        animals.remove(animal);
        animal.setPetStore(null);
    }

    public void addProduct(Product product) {
        products.add(product);
        product.getPetStores().add(this);
    }

    public void removeProduct(Product product) {
        products.remove(product);
        product.getPetStores().remove(this);
    }

    public void assignAddress(Address address) {
        if (this.address != null) {
            this.address.setPetStore(null);
        }
        this.address = address;
        if (address != null) {
            address.setPetStore(this);
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public Address getAddress() {
        return address;
    }

    public void setAddress(Address address) {
        this.address = address;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public List<Animal> getAnimals() {
        return animals;
    }

    public void setAnimals(List<Animal> animals) {
        this.animals = animals;
    }

    @Override
    public String toString() {
        return "PetStore [id=" + id + ", name=" + name + ", managerName=" + managerName + "]";
    }
}
