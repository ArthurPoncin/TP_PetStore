# TP PetStore – JPA / Hibernate

---

## Prérequis

- Java 17+
- Maven 3.8+
- Docker & Docker Compose

---

## Lancer la base de données

```bash
docker compose up -d
```

Pour démarrer un Postgress avec une db `petstore` (user : `petstore`, password : `petstore`).

---

## Lancer l'application

```bash
mvn exec:java
```

Un menu console s'affiche :

1. **Afficher les animaux d'une animalerie** – requête JPQL par ID
2. **Lister les animaleries** – affiche les IDs disponibles
3. **Quitter**

---

## Structure du projet

```
src/main/java/fr/epsi/petstore/
├── bo/       – Entités JPA (Animal, Cat, Fish, PetStore, Product, Address)
├── dal/      – DAOs et JPAUtil
├── service/  – PetStoreService (logique métier)
└── ihm/      – Menu console
```
