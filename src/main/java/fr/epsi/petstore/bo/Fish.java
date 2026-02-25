package fr.epsi.petstore.bo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;

/**
 * Entité JPA représentant un poisson.
 * Hérite de Animal.
 */
@Entity
@Table(name = "fish")
public class Fish extends Animal {

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private FishLivEnv livingEnv;

    public Fish() {
    }

    public Fish(java.util.Date birth, String couleur, PetStore petStore, FishLivEnv livingEnv) {
        super(birth, couleur, petStore);
        this.livingEnv = livingEnv;
    }

    public FishLivEnv getLivingEnv() {
        return livingEnv;
    }

    public void setLivingEnv(FishLivEnv livingEnv) {
        this.livingEnv = livingEnv;
    }

    @Override
    public String toString() {
        return "Fish [id=" + getId() + ", birth=" + getBirth() + ", couleur=" + getCouleur()
                + ", livingEnv=" + livingEnv + "]";
    }
}
