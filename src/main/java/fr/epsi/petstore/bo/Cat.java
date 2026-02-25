package fr.epsi.petstore.bo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * Entité JPA représentant un chat.
 * Hérite de Animal.
 */
@Entity
@Table(name = "cat")
public class Cat extends Animal {

    @Column(nullable = false)
    private String chipId;

    public Cat() {
    }

    public Cat(java.util.Date birth, String couleur, PetStore petStore, String chipId) {
        super(birth, couleur, petStore);
        this.chipId = chipId;
    }

    public String getChipId() {
        return chipId;
    }

    public void setChipId(String chipId) {
        this.chipId = chipId;
    }

    @Override
    public String toString() {
        return "Cat [id=" + getId() + ", birth=" + getBirth() + ", couleur=" + getCouleur()
                + ", chipId=" + chipId + "]";
    }
}
