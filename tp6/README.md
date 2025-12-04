# TP6 - Gestion des Étudiants avec Spring Boot et Swagger

## Description du Projet

Ce projet est une application **Spring Boot** complète dédiée à la gestion des étudiants. Elle implémente une API REST avec documentation **Swagger/OpenAPI** pour faciliter les tests et l'intégration.

### Fonctionnalités principales :
- ✅ **Créer** un nouvel étudiant
- ✅ **Lire** les informations des étudiants
- ✅ **Modifier** les données des étudiants
- ✅ **Supprimer** un étudiant
- ✅ **Compter** le nombre total d'étudiants
- ✅ **Analyser** les étudiants par année de naissance
- ✅ **Documentation interactive** avec Swagger UI

## Technologies Utilisées

| Technologie | Version | Description |
|------------|---------|-------------|
| **Java** | 17 | Langage de programmation |
| **Spring Boot** | 3.5.7 | Framework web |
| **Spring Data JPA** | 3.5.7 | Gestion de la persistence |
| **MySQL** | Latest | Base de données |
| **Swagger/OpenAPI** | 2.7.0 | Documentation API |
| **Maven** | 3.x | Gestionnaire de dépendances |

## Structure du Projet

```
tp6/
├── src/
│   ├── main/
│   │   ├── java/com/example/studentmanagement/
│   │   │   ├── controllers/      # Contrôleurs REST
│   │   │   ├── entity/           # Modèles de données
│   │   │   ├── repository/       # Couche d'accès aux données
│   │   │   ├── services/         # Logique métier
│   │   │   └── Tp6SpringBootSwaggerApplication.java  # Point d'entrée
│   │   └── resources/
│   │       └── application.properties  # Configuration
│   └── test/
│       └── java/com/example/studentmanagement/  # Tests unitaires
├── pom.xml                # Configuration Maven
└── README.md              # Ce fichier
```

## Modèle de Données

### Entité Student

```java
@Entity
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nom;        // Nom de famille
    private String prenom;     // Prénom
    @Temporal(TemporalType.DATE)
    private Date dateNaissance;  // Date de naissance
}
```

## Endpoints API

### 1. Créer un étudiant
```
POST /students/save
Content-Type: application/json

{
  "nom": "Dupont",
  "prenom": "Jean",
  "dateNaissance": "2000-05-15"
}
```

### 2. Récupérer tous les étudiants
```
GET /students/all
```

### 3. Supprimer un étudiant
```
DELETE /students/delete/{id}
```

### 4. Compter les étudiants
```
GET /students/count
```

### 5. Analyser par année de naissance
```
GET /students/byYear
```

## Configuration de la Base de Données

Modifiez le fichier `src/main/resources/application.properties` :

```properties
spring.application.name=TP6_SpringBoot_Swagger
spring.datasource.url=jdbc:mysql://localhost:3306/studentdb?serverTimezone=UTC
spring.datasource.username=root
spring.datasource.password=root

spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.hibernate.ddl-auto=update
```

## Installation et Démarrage

### Prérequis
- Java 17 ou supérieur
- MySQL Server en cours d'exécution
- Maven 3.6 ou supérieur

### Étapes d'installation

1. **Cloner le projet** (ou télécharger les fichiers)
   ```bash
   cd tp6
   ```

2. **Créer la base de données MySQL**
   ```sql
   CREATE DATABASE studentdb;
   ```

3. **Construire le projet**
   ```bash
   mvn clean install
   ```

4. **Lancer l'application**
   ```bash
   mvn spring-boot:run
   ```

5. **Accéder à l'application**
   - API REST : http://localhost:8080
   - Swagger UI : http://localhost:8080/swagger-ui.html
   - OpenAPI JSON : http://localhost:8080/v3/api-docs

## Architecture Couches

### 1. **Couche Présentation (Controllers)**
Gère les requêtes HTTP et les réponses.

### 2. **Couche Métier (Services)**
Contient la logique applicative et les règles métier.

### 3. **Couche Données (Repository)**
Gère l'accès à la base de données via JPA.

### 4. **Couche Modèle (Entity)**
Définit les entités de la base de données.

## Exemples de Requêtes

### Ajouter un étudiant
```bash
curl -X POST http://localhost:8080/students/save \
  -H "Content-Type: application/json" \
  -d '{"nom":"Martin","prenom":"Sophie","dateNaissance":"1999-12-25"}'
```

### Lister tous les étudiants
```bash
curl http://localhost:8080/students/all
```

### Supprimer un étudiant
```bash
curl -X DELETE http://localhost:8080/students/delete/1
```

## Tests

Exécuter les tests unitaires :
```bash
mvn test
```

## Dépannage

### Problème : Connexion MySQL refusée
**Solution :** Vérifiez que MySQL est démarré et les identifiants sont corrects dans `application.properties`

### Problème : Port 8080 déjà utilisé
**Solution :** Modifiez le port dans `application.properties`
```properties
server.port=8081
```

### Problème : Table non créée
**Solution :** Assurez-vous que `spring.jpa.hibernate.ddl-auto=update` est activé

## Contributions

Les améliorations et contributions sont les bienvenues ! N'hésitez pas à :
- Signaler des bugs
- Proposer de nouvelles fonctionnalités
- Améliorer la documentation

## Licence

Ce projet est fourni à titre éducatif.

---

**Créé le :** Décembre 2024  
**Dernière mise à jour :** Décembre 2024
