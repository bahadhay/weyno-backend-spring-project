# Weyno — backend microservices (mini-projet Spring Boot)

Auteur : **Baha Dhay** — EPI Digital School, Sousse

Backend de suivi des bus de Sousse : lignes, stations, bus, voyages (départs) et notifications de retard.

## Technologies

- Spring Boot **4.2.0**, Spring Cloud **2026.0.0**, Java 17
- Config Server (profil `native`), Eureka, Spring Cloud Gateway (routage dynamique)
- Spring Data JPA + **Flyway**, MySQL / MariaDB
- **OpenFeign** (communication synchrone), **RabbitMQ** (communication asynchrone)
- Spring Security + **JWT** (JJWT 0.12)

## Microservices

| Service | Port | Base | Rôle |
|---|---|---|---|
| config-service | 9999 | — | configuration centralisée (`config-service/src/main/resources/configurations`) |
| discovery-service | 8761 | — | annuaire Eureka |
| gateway-service | 8888 | — | point d'entrée unique, routage dynamique, filtre JWT |
| bus-service | 8081 | bd-bus | parc de bus (DTO, mapper) |
| ligne-service | 8082 | bd-ligne | lignes et stations |
| voyage-service | 8083 | bd-voyage | départs ; appels OpenFeign vers bus/ligne ; producteur RabbitMQ |
| notification-service | 8084 | bd-notification | consommateur RabbitMQ ; crée les notifications en base |
| auth-service | 8085 | bd-auth | inscription, connexion, génération du JWT |

## Prérequis

- Java 17+, Maven
- MySQL/MariaDB sur `localhost:3306` (utilisateur `root`, sans mot de passe). Les bases sont créées automatiquement.
  - XAMPP : lancer une fois `/Applications/XAMPP/bin/mysql_upgrade -u root` (sinon Flyway échoue sur `mysql.proc`).
- RabbitMQ :
  ```bash
  docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:management
  ```

## Ordre de démarrage

1. config-service
2. discovery-service
3. bus-service, ligne-service, auth-service, notification-service
4. voyage-service
5. gateway-service

## Sécurité

- `GET` et `/auth-service/**` : publics.
- `POST`, `PUT`, `DELETE` : JWT obligatoire avec le rôle **ADMIN** (sinon 401 sans token, 403 sans le rôle).

Comptes de test (environnement local uniquement) :

| Utilisateur | Mot de passe | Rôle |
|---|---|---|
| admin | admin123 | ADMIN |
| passager1 | passager123 | PASSAGER |

Création d'un compte :
```http
POST http://localhost:8888/auth-service/api/auth/signup
{"username":"admin","email":"admin@weyno.tn","password":"admin123","role":"ADMIN"}
```
Connexion (renvoie le token) :
```http
POST http://localhost:8888/auth-service/api/auth/signin
{"username":"admin","password":"admin123"}
```
Puis en-tête `Authorization: Bearer <token>`.

## Principaux endpoints (via la gateway)

| Méthode | URL | Accès |
|---|---|---|
| GET | /bus-service/api/bus | public |
| POST | /bus-service/api/bus | ADMIN |
| PUT | /bus-service/api/bus/{id}/etat?etat=EN_MAINTENANCE | ADMIN |
| GET | /ligne-service/api/lignes, /ligne-service/api/lignes/{id} | public |
| POST | /ligne-service/api/lignes, /ligne-service/api/lignes/{id}/stations | ADMIN |
| GET | /voyage-service/api/voyages, /voyage-service/api/voyages/ligne/{id} | public |
| POST | /voyage-service/api/voyages | ADMIN |
| PUT | /voyage-service/api/voyages/{id}/etat?etat=RETARD&minutes=10 | ADMIN |
| GET | /notification-service/api/notifications | public |

## Scénario de démonstration

1. `GET /voyage-service/api/voyages` : chaque voyage contient son bus et sa ligne (OpenFeign).
2. `POST /voyage-service/api/voyages` avec un bus en maintenance : **409** (règle R1).
3. Connexion admin, puis `PUT /voyage-service/api/voyages/1/etat?etat=RETARD&minutes=10`.
4. `GET /notification-service/api/notifications` : la notification « Retard ligne 12 » a été créée via RabbitMQ.
5. `POST /bus-service/api/bus` sans token : **401** ; avec le token passager : **403** ; avec le token admin : **201**.

Swagger : `http://localhost:808x/swagger-ui.html` (x = 1 à 5).
