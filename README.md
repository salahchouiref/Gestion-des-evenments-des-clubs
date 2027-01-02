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
- API de test : http://localhost:8080/api/test
- Événements à venir (US02) : http://localhost:8080/evenements (API : `GET /api/evenements`)
- E-mails de rappel (US06), boîte de test : http://localhost:8025
- Créer un événement (US01) : http://localhost:8080/evenements/nouveau

| Besoin | Commande |
| --- | --- |
| Arrêter | `docker compose down` |
| Arrêter et effacer la base | `docker compose down -v` |
| Voir les logs de l'API | `docker compose logs -f api` |
| Ouvrir la base en SQL | `docker compose exec db psql -U clubs` |

Port 8080 ou 5432 déjà pris : copier `.env.example` en `.env` et changer `API_PORT` ou `DB_PORT`.

## Architecture

Backend Spring Boot 4 (Java 21), base PostgreSQL 17, migrations Flyway, pages Thymeleaf et Tailwind CSS 4.

```
src/main/java/ma/isga/clubs/
├── controller/   routes HTTP, aucune logique métier
├── service/      règles métier et transactions
├── repository/   accès à la base (Spring Data JPA)
├── entity/       tables de la base
└── dto/          objets JSON reçus et renvoyés par l'API
src/main/frontend/app.css   styles Tailwind et classes communes (carte, champ, bouton...)
src/main/resources/
├── application.yml
├── templates/    pages HTML Thymeleaf (layout.html : en-tête et menu communs)
├── static/       JavaScript
└── db/migration/ scripts SQL Flyway
```

Une requête traverse toujours `controller → service → repository`. Une entité ne sort jamais de l'API : on renvoie un DTO.

### Routes

- **Pages** (`/evenements/...`) : un `@Controller` renvoie le nom d'un template, qui réutilise `layout.html`. Exemple : `EvenementPageController` et `templates/evenements/nouveau.html`.
- **API** (`/api/...`) : un `@RestController` renvoie du JSON. Exemple : `EvenementController`.

### Modifier la base

Ajouter un nouveau fichier `V2__description.sql`, `V3__...` dans `src/main/resources/db/migration` pour chaque changement. Ne jamais modifier un script déjà poussé : Flyway refuserait de démarrer chez les autres.

## API

`POST /api/evenements` crée un événement et répond `201` :

```json
{"titre": "Hackathon", "dateDebut": "2027-03-15T18:00:00Z", "lieu": "Amphi A", "description": "24 h de code"}
```

`description` est facultative et `dateDebut` doit être dans le futur. Si un champ est invalide, la réponse est `400` avec un message par champ dans `erreurs`.

## Développer sans reconstruire l'image

Avec un JDK 21 ou plus récent installé, lancer seulement la base dans Docker :

```
docker compose up -d db mail
./mvnw spring-boot:run
```

Sous Windows (PowerShell), utiliser `.\mvnw.cmd` à la place de `./mvnw`.

Maven télécharge Node et génère le CSS Tailwind tout seul. Pour voir les changements de style sans relancer Maven, laisser tourner dans un autre terminal (Node installé) :

```
npm run css:watch
```

Une classe Tailwind n'est générée que si elle est écrite en entier dans un template ou un fichier JavaScript.

## Tests

`./mvnw test` : certains tests créent leur propre PostgreSQL temporaire, Docker doit donc être lancé.
