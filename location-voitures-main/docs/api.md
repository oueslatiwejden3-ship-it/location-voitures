# API REST : AutoLoc (location-voitures)

Base URL : `http://localhost:8089/api`

## Architecture

| Couche | Package | Contenu |
|---|---|---|
| Domaine | `com.example.demo.domaine` | 9 entités JPA + 4 enums |
| Repository | `com.example.demo.repositories` | Un `JpaRepository<Entité, Long>` par entité (CRUD, tri, pagination) |
| Service | `com.example.demo.services` (+ `impl`) | Interface `IXxxService` + `XxxServiceImpl` (`@Service`, `@Transactional`) |
| Contrôleur | `com.example.demo.controllers` | `XxxRestController` (`@RestController`) |
| Erreurs | `com.example.demo.exceptions` | `GlobalExceptionHandler` : 404 si l'id n'existe pas, 400 si la règle métier est violée |

## Endpoints

Même schéma pour les 9 ressources : `agences`, `employes`, `vehicules`, `equipements`, `clients`, `reservations`, `contrats`, `paiements`, `maintenances`.

| Méthode | Chemin | Effet | Code |
|---|---|---|---|
| POST | `/{ressource}/add` | Création | 201 |
| GET | `/{ressource}/all` | Liste | 200 |
| GET | `/{ressource}/get/{id}` | Détail | 200 / 404 |
| PUT | `/{ressource}/update` | Modification (l'id est dans le corps) | 200 / 404 |
| DELETE | `/{ressource}/delete/{id}` | Suppression | 204 / 404 |

## Exemples de corps JSON

```json
POST /api/vehicules/add
{ "immatriculation": "123 TU 4567", "marque": "Peugeot", "modele": "208",
  "categorie": "CITADINE", "tarifJournalier": 90,
  "agence": { "idAgence": 1 }, "equipements": [ { "idEquipement": 1 } ] }

POST /api/reservations/add   (le contrat et ses paiements sont créés en cascade)
{ "dateDebut": "2026-11-01", "dateFin": "2026-11-05",
  "vehicule": { "idVehicule": 1 }, "client": { "idClient": 1 },
  "contrat": { "dateSignature": "2026-10-30", "montantTotal": 360, "valide": true,
               "paiements": [ { "montant": 100, "modePaiement": "CARTE" } ] } }

POST /api/paiements/add
{ "montant": 260, "modePaiement": "ESPECES", "idContrat": 1 }
```

## Règles métier dans les services

| Service | Règle |
|---|---|
| Tous | `update` recharge l'entité et ne copie que ses champs simples et ses `@ManyToOne` : un corps JSON incomplet ne vide pas les collections (important avec `orphanRemoval` sur Contrat). |
| Tous | Les références (`agence`, `vehicule`, `client`, `equipements`, `idContrat`) sont vérifiées en base : un id inconnu renvoie 404 au lieu d'une erreur SQL. |
| Vehicule | Statut par défaut `DISPONIBLE`. À la suppression, réservations et maintenances gardent leur historique (FK mise à null). |
| Agence | À la suppression, véhicules et employés sont détachés, pas supprimés. |
| Client | Date d'inscription par défaut = aujourd'hui. Les réservations sont conservées à la suppression. |
| Reservation | Statut par défaut `EN_ATTENTE`. `dateFin` doit être après `dateDebut` (400). Supprimer la réservation supprime son contrat et ses paiements (cascade ALL). |
| Paiement | Doit être rattaché à un contrat existant (`idContrat`), il passe par `Contrat.addPaiement`. Le supprimer le retire du contrat (`orphanRemoval`). |
| Maintenance | `dateFin` doit être après `dateDebut` (400). |
| Equipement | À la suppression, il est retiré de chaque véhicule (Vehicule est le côté propriétaire de la table de jointure). |

## Sérialisation JSON

Toutes les associations sont LAZY et bidirectionnelles (voir `fetch-strategy.md`). Sans précaution, Jackson boucle à l'infini ou échoue sur les proxys Hibernate.

| Choix | Raison |
|---|---|
| `@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})` sur chaque entité | Un proxy LAZY se sérialise comme l'entité réelle. |
| `@JsonIgnore` sur les collections inverses (`Agence.vehicules`, `Agence.employes`, `Client.reservations`, `Vehicule.reservations`, `Equipement.vehicules`) | Coupe les cycles. On passe par l'autre côté pour lire ces données. |
| `@JsonIgnoreProperties("vehicule")` sur `Vehicule.maintenances`, `"contrat"` sur `Contrat.reservation`, `"reservation"` sur `Reservation.contrat` | Le côté parent montre ses enfants sans renvoyer vers lui-même. |
| `Paiement.contrat` exposé comme `idContrat` | Jackson 3 n'arrive pas à construire le désérialiseur du cycle Paiement → Contrat → paiements avec des propriétés ignorées. Un id suffit pour rattacher un paiement. |
| `spring.jackson.constructor-detector=explicit-only` | Jackson 3 utilisait le `@AllArgsConstructor` de Lombok : les champs absents du JSON arrivaient à `null` au lieu de leur valeur par défaut. |

## Tests

`./mvnw test` tourne sur H2 en mémoire (`src/test/resources/application.properties`), MySQL n'a pas besoin d'être démarré.

| Classe | Couverture |
|---|---|
| `ContratPaiementCascadeTest` | Cascade PERSIST, REMOVE et `orphanRemoval` Contrat → Paiement |
| `LocationApiTest` | Parcours complet via MockMvc (agence, équipement, véhicule, employé, client, réservation + contrat + paiement, suppressions en cascade), update, 404, 400 |
