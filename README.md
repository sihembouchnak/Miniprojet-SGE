# SGE - Système de Gestion des Étudiants

Ce projet est une application Spring Boot pour la gestion des étudiants, des filières, des modules, des notes et des bulletins.

## Fonctionnalités ajoutées

- Gestion de l'entité `Note` avec persistante en base MySQL.
- CRUD REST pour les notes avec calcul automatique de la moyenne après ajout, modification ou suppression.
- Interface Thymeleaf pour consulter les bulletins de notes.
- Protection des routes et des vues selon les rôles `ADMIN` et `USER`.

## Prérequis

- Java 17
- Maven
- MySQL

## Configuration

1. Créez une base de données MySQL `sge_db`.
2. Mettez à jour `src/main/resources/application.properties` avec vos identifiants MySQL si nécessaire.

Exemple :

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/sge_db
spring.datasource.username=votre_user
spring.datasource.password=votre_password
```

Le projet utilise également `spring.jpa.hibernate.ddl-auto=update` pour créer et mettre à jour le schéma automatiquement.

## Lancer l'application

À la racine du projet :

```bash
./mvnw spring-boot:run
```

L'application sera disponible sur `http://localhost:8083`.

## API Notes

- `POST /notes` : ajouter une note
- `GET /notes/etudiant/{id}` : lister les notes d'un étudiant
- `GET /notes/module/{id}` : lister les notes d'un module
- `GET /notes/moyenne/{etudiantId}` : calculer la moyenne d'un étudiant
- `PUT /notes/{id}` : modifier une note
- `DELETE /notes/{id}` : supprimer une note

## Vues Thymeleaf

- `GET /bulletins` : liste des bulletins
- `GET /bulletins/{etudiantId}` : détail d'un bulletin

## Sécurité

- `/auth/**` : accessible sans authentification
- `/filieres/**`, `/modules/**`, `/notes/**` (POST/PUT/DELETE) : rôle `ADMIN` uniquement
- `/etudiants/**`, `/notes/**` (GET), `/bulletins/**` : rôles `ADMIN` et `USER`

## Notes

- Le bouton `Ajouter une note` est affiché uniquement pour les utilisateurs avec le rôle `ADMIN`.
- Le nom de l'utilisateur connecté s'affiche dans l'en-tête des vues.
- Un bouton de déconnexion est présent dans le pied de page.
