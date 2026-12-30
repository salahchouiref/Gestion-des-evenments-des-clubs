# Gestion-des-evenments-des-clubs

Application qui centralise la création, l'inscription et les rappels des événements des clubs de l'école.
Projet fil rouge, ISGA, Développement Agile.

Équipe : Salah Chouiref, Nouhayla Hajjaji, Anass Elghanjaoui, Salaheddine Benchraa.

## Démarrer

Seul prérequis : [Docker Desktop](https://www.docker.com/products/docker-desktop/), lancé. Java, Maven et PostgreSQL ne sont pas à installer.

```
git clone https://github.com/salahchouiref/Gestion-des-evenments-des-clubs.git
cd Gestion-des-evenments-des-clubs
docker compose up --build
```

- État de l'application : http://localhost:8080/actuator/health
- Événements à venir : http://localhost:8080/api/evenements (liste vide au départ)

| Besoin | Commande |
| --- | --- |
| Arrêter | `docker compose down` |
| Arrêter et effacer la base | `docker compose down -v` |
| Voir les logs de l'API | `docker compose logs -f api` |
| Ouvrir la base en SQL | `docker compose exec db psql -U clubs` |

Port 8080 ou 5432 déjà pris : copier `.env.example` en `.env` et changer `API_PORT` ou `DB_PORT`.

## Architecture

Backend Spring Boot 4 (Java 21), base PostgreSQL 17, migrations Flyway.

```
src/main/java/ma/isga/clubs/
├── controller/   routes HTTP, aucune logique métier
├── service/      règles métier et transactions
├── repository/   accès à la base (Spring Data JPA)
├── entity/       tables de la base
└── dto/          objets JSON reçus et renvoyés par l'API
src/main/resources/
├── application.yml
└── db/migration/ scripts SQL Flyway
```

Une requête traverse toujours `controller → service → repository`. Une entité ne sort jamais de l'API : on renvoie un DTO.
`EvenementController` et ses classes servent de modèle pour les prochaines user stories.

### Modifier la base

Ajouter un nouveau fichier `V2__description.sql`, `V3__...` dans `db/migration`. Ne jamais modifier un script déjà poussé : Flyway refuserait de démarrer chez les autres.

## Développer sans reconstruire l'image

Avec un JDK 21 ou plus récent installé, lancer seulement la base dans Docker :

```
docker compose up -d db
./mvnw spring-boot:run
```

Sous Windows (PowerShell), utiliser `.\mvnw.cmd` à la place de `./mvnw`.

## Tests

`./mvnw test` : les tests créent leur propre PostgreSQL temporaire, Docker doit donc être lancé.
