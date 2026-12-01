# Atelier Vehicule_DTO_Validator_Keywords

Réalisé par : **Wejden Oueslati** (Esprit)

## Question 1 : Pourquoi `VehiculeResponseDTO` contient l'`id` et le `statut`, alors que `VehiculeRequestDTO` ne les contient pas ?

- **`VehiculeRequestDTO`** contient les données que le client **envoie**. L'**`id`** est généré par la base de données (`@GeneratedValue`). Le **`statut`** est géré par le serveur : un nouveau véhicule est toujours `DISPONIBLE`. Le client ne doit donc pas pouvoir choisir ces deux valeurs.
- **`VehiculeResponseDTO`** contient les données que le serveur **renvoie**. Le client a besoin de l'`id` pour retrouver le véhicule (`GET /api/vehicules/{id}`) et du `statut` pour savoir s'il est disponible.

Séparer les DTO d'entrée et de sortie protège l'API : le client ne peut modifier que ce qu'il a le droit de modifier.

## Question 2 : Pourquoi la conversion `toDto` doit-elle s'exécuter dans la méthode `@Transactional` du service et pas dans le contrôleur ?

`toDto` accède à `vehicule.getAgence().getNom()` et à `vehicule.getEquipements()`. Ces associations sont chargées en mode **LAZY** : Hibernate ne les charge que si la **session est encore ouverte**.

- Dans le service `@Transactional`, la session est ouverte et la conversion fonctionne.
- Dans le contrôleur, la transaction est terminée et la session est fermée. On obtient alors une **`LazyInitializationException`**.

C'est aussi une bonne architecture en couches : le service renvoie des DTO et le contrôleur ne manipule jamais d'entités JPA.

## Question 3 : Pourquoi place-t-on les contraintes de validation sur le DTO de requête plutôt que sur l'entité `Vehicule` ?

- Le DTO de requête représente exactement ce que le client envoie. Les données invalides sont rejetées **dès l'entrée de l'API** (`@Valid`), avec une erreur **400** claire, champ par champ.
- Certaines règles n'existent que dans la requête. Par exemple, `agenceId` est obligatoire alors que l'entité contient un objet `Agence`, pas un `agenceId`.
- Les règles peuvent changer selon le cas (création, modification…) : on peut avoir plusieurs DTO pour une seule entité.
- On sépare les responsabilités : l'entité décrit la persistance et le DTO décrit le contrat de l'API. Valider sur l'entité ne détecterait l'erreur qu'au moment de l'enregistrement, trop tard.
  