# Documentation Complète de l’API Ecosmart Bin (mars 2026)

---

## Authentification

### 1. Inscription Utilisateur/Étudiant
- **Endpoint** : `POST /api/auth/register`
- **Body JSON** :
```json
{
  "nom": "Martin",
  "prenom": "Alex",
  "email": "alex.martin@email.com",
  "telephone": "0601020304",
  "password": "secret",
  "numeroCarte": "645251" // optionnel
}
```
- **Réponse 200** :
```json
{
  "id": 1,
  "nom": "Martin",
  "prenom": "Alex",
  "email": "alex.martin@email.com",
  "telephone": "0601020304",
  "points": 0,
  "role": "USER",
  "numero_carte": "645251",
  "date_creation": "2023-01-01T00:00:00Z"
}
```

### 1b. Inscription Admin
- **Procédure** :
  - Il n’existe pas d’endpoint public dédié à l’inscription d’un admin.
  - Pour créer un admin, il faut :
    1. Créer un utilisateur via `/api/auth/register` (voir ci-dessus).
    2. Modifier manuellement le champ `role` de l’utilisateur en base de données pour le passer à `"ADMIN"`.
  - **Remarque** : Seuls les utilisateurs avec `role = "ADMIN"` ont accès aux endpoints d’administration.

### 2. Connexion
- **Endpoint** : `POST /api/auth/login`
- **Body JSON** :
```json
{
  "email": "alex.martin@email.com",
  "password": "secret"
}
```
- **Réponse 200** :
```json
{
  "id": 1,
  "nom": "Martin",
  "prenom": "Alex",
  "email": "alex.martin@email.com",
  "telephone": "0601020304",
  "points": 0,
  "role": "USER",
  "numero_carte": "645251",
  "date_creation": "2023-01-01T00:00:00Z",
  "token": "eyJhbGciOiJIUzI1NiIsInR..."
}
```

---

## Utilisateur connecté

### 3. Détails de mon compte
- **Endpoint** : `GET /api/users/me`
- **Réponse 200** :
```json
{
  "id": 1,
  "nom": "Martin",
  "prenom": "Alex",
  "email": "alex.martin@email.com",
  "telephone": "0601020304",
  "points": 0,
  "role": "USER",
  "numeroCarte": "645251",
  "estEtudiant": true
}
```

### 4. Mettre à jour mon compte
- **Endpoint** : `PUT /api/users/me`
- **Body JSON** :
```json
{
  "nom": "Martin",
  "prenom": "Alex",
  "email": "alex.martin@email.com",
  "telephone": "0601020304",
  "password": "newsecret"
}
```
- **Réponse 200** :
```json
{
  "id": 1,
  "nom": "Martin",
  "prenom": "Alex",
  "email": "alex.martin@email.com",
  "telephone": "0601020304",
  "points": 0,
  "role": "USER",
  "numeroCarte": "645251",
  "estEtudiant": true
}
```

---

## Récompenses

### 5. Lister mes récompenses
- **Endpoint** : `GET /api/rewards/me`
- **Réponse 200** :
```json
[
  {
    "id": 1,
    "nom": "Bon d'achat 5000 FCFA",
    "description": "Valable dans les supermarchés partenaires",
    "pointsRequis": 50,
    "disponible": true
  },
  ...
]
```

### 6. Échanger une récompense
- **Endpoint** : `POST /api/rewards/claim`
- **Body JSON** :
```json
{
  "rewardId": 1
}
```
- **Réponse 200** :
```json
{
  "id": 1,
  "userId": 1,
  "rewardId": 1,
  "dateEchange": "2026-03-13T11:00:00Z",
  "statut": "EN_ATTENTE"
}
```

---

## Dépôts

### 7. Faire un dépôt
- **Endpoint** : `POST /api/deposits`
- **Body JSON** :
```json
{
  "binId": 1,
  "poids": 350.0
}
```
- **Réponse 200** :
```json
{
  "id": 12,
  "userId": 1,
  "binId": 1,
  "poids": 350.0,
  "pointsGagnes": 3,
  "dateDepot": "2026-03-13T11:00:00Z"
}
```

---

## Bornes (Terminals)

### 8. Créer une borne (Admin)
- **Endpoint** : `POST /api/bins`
- **Body JSON** :
```json
{
  "nom": "Borne Campus",
  "localisation": "Université de Lomé",
  "latitude": 6.1722,
  "longitude": 1.2314
}
```
- **Réponse 200** :
```json
{
  "id": 1,
  "nom": "Borne Campus",
  "localisation": "Université de Lomé",
  "etat": "VIDE",
  "niveauRemplissage": 0.0
}
```

### 9. Lister toutes les bornes
- **Endpoint** : `GET /api/bins`
- **Réponse 200** :
```json
[
  {
    "id": 1,
    "nom": "Borne Campus",
    "localisation": "Université de Lomé",
    "etat": "VIDE",
    "niveauRemplissage": 0.0
  },
  ...
]
```

### 10. Détail d’une borne
- **Endpoint** : `GET /api/bins/{id}`
- **Réponse 200** :
```json
{
  "id": 1,
  "nom": "Borne Campus",
  "localisation": "Université de Lomé",
  "etat": "VIDE",
  "niveauRemplissage": 0.0
}
```

### 11. Mettre à jour une borne (Admin)
- **Endpoint** : `PUT /api/bins/{id}`
- **Body JSON** :
```json
{
  "nom": "Borne Campus Modifiée",
  "localisation": "Université de Lomé - Bloc B",
  "latitude": 6.1722,
  "longitude": 1.2314
}
```
- **Réponse 200** :
```json
{
  "id": 1,
  "nom": "Borne Campus Modifiée",
  "localisation": "Université de Lomé - Bloc B",
  "etat": "VIDE",
  "niveauRemplissage": 0.0
}
```
- **Remarque** : Cet endpoint est à implémenter si besoin de modification complète d’une borne.

### 12. Mettre à jour le niveau de remplissage (IoT)
- **Endpoint** : `PUT /api/bins/{id}/niveau?niveau=75.5`
- **Réponse 200** :
```json
{
  "id": 1,
  "nom": "Borne Campus",
  "localisation": "Université de Lomé",
  "etat": "PARTIEL",
  "niveauRemplissage": 75.5
}
```

### 13. Lister les bornes pleines
- **Endpoint** : `GET /api/bins/pleines`
- **Réponse 200** :
```json
[
  {
    "id": 2,
    "nom": "Borne Marché",
    "localisation": "Marché central",
    "etat": "PLEIN",
    "niveauRemplissage": 95.0
  },
  ...
]
```

### 14. Supprimer une borne (Admin)
- **Endpoint** : `DELETE /api/bins/{id}`
- **Réponse 200** :
```json
{
  "message": "Borne supprimée avec succès"
}
```

---

## Administration (Dashboard, gestion utilisateurs/dépôts)

### 15. Statistiques globales (Dashboard multi-utilisateurs)
- **Endpoint** : `GET /api/admin/stats`
- **Réponse 200** :
```json
{
  "totalUtilisateurs": 120,
  "totalDepots": 450,
  "totalPlastiqueGrammes": 125000.0,
  "totalPlastiqueKg": 125.0,
  "totalBornes": 8,
  "bornesPleines": 2
}
```

### 16. Lister tous les utilisateurs (admin)
- **Endpoint** : `GET /api/admin/users`
- **Réponse 200** :
```json
[
  {
    "id": 1,
    "nom": "Martin",
    "prenom": "Alex",
    "email": "alex.martin@email.com",
    "telephone": "0601020304",
    "points": 2450,
    "role": "USER",
    "numeroCarte": "645251",
    "estEtudiant": true
  },
  ...
]
```

### 17. Détail d’un utilisateur
- **Endpoint** : `GET /api/admin/users/{id}`
- **Réponse 200** :
```json
{
  "id": 1,
  "nom": "Martin",
  "prenom": "Alex",
  "email": "alex.martin@email.com",
  "telephone": "0601020304",
  "points": 2450,
  "role": "USER",
  "numeroCarte": "645251",
  "estEtudiant": true
}
```

### 18. Lister tous les dépôts
- **Endpoint** : `GET /api/admin/deposits`
- **Réponse 200** :
```json
[
  {
    "id": 12,
    "userId": 1,
    "binId": 2,
    "poids": 350.0,
    "pointsGagnes": 3,
    "dateDepot": "2026-03-13T11:00:00Z"
  },
  ...
]
```

### 19. Journal d’activité global (à implémenter)
- **Endpoint** : `/api/admin/activity-log` (exemple)
- **Description** : Permettrait de lister toutes les actions importantes (création/suppression de bornes, dépôts, échanges de récompenses, etc.)
- **Statut** : Non implémenté, à ajouter si besoin.

---

## Gestion admin des récompenses

### 20. Créer une récompense
- **Endpoint** : `POST /api/rewards`
- **Body JSON** :
```json
{
  "nom": "Bon d'achat 5000 FCFA",
  "description": "Valable dans les supermarchés partenaires",
  "pointsRequis": 50
}
```
- **Réponse 200** :
```json
{
  "id": 1,
  "nom": "Bon d'achat 5000 FCFA",
  "description": "Valable dans les supermarchés partenaires",
  "pointsRequis": 50,
  "disponible": true
}
```

### 21. Modifier une récompense (à implémenter)
- **Endpoint** : `PUT /api/rewards/{id}`
- **Body JSON** :
```json
{
  "nom": "Nouveau nom",
  "description": "Nouvelle description",
  "pointsRequis": 60
}
```
- **Réponse 200** :
```json
{
  "id": 1,
  "nom": "Nouveau nom",
  "description": "Nouvelle description",
  "pointsRequis": 60,
  "disponible": true
}
```
- **Statut** : Non implémenté, à ajouter si besoin.

### 22. Supprimer une récompense (à implémenter)
- **Endpoint** : `DELETE /api/rewards/{id}`
- **Réponse 200** :
```json
{
  "message": "Récompense supprimée avec succès"
}
```
- **Statut** : Non implémenté, à ajouter si besoin.

### 23. Modération des claims d’échange (à implémenter)
- **Endpoint** : `/api/rewards/moderate-claim` (exemple)
- **Description** : Permettrait à l’admin de valider/refuser les échanges de récompenses (statut EN_ATTENTE → VALIDE/REFUSE)
- **Statut** : Non implémenté, à ajouter si besoin.

---

## Gestion des erreurs

### 24. Erreurs communes
- **401 Unauthorized** : Accès non autorisé, token manquant ou invalide.
- **403 Forbidden** : Accès interdit, action non permise pour cet utilisateur.
- **404 Not Found** : Ressource demandée introuvable.
- **500 Internal Server Error** : Erreur serveur, veuillez réessayer plus tard.

---

## Remarques importantes
- **Inscription admin** : pas d'endpoint public, il faut modifier le champ `role` en base après inscription.
- **Endpoints d'administration** : `/api/admin/*` sont réservés aux admins (vérifier le champ `role`).
- **Pas de token d'authentification** : utiliser l'id utilisateur dans le header `X-USER-ID` pour `/users/me` et `/users/me/stats`. Pour les autres endpoints, l'id utilisateur est passé dans l'URL ou le body.
- **URL de base** : `http://localhost:8080` en développement.
- **Endpoints marqués "à implémenter"** : non présents dans le backend actuel, à ajouter selon les besoins du projet.

---

## Configuration CORS

### Frontend et développement multi-serveurs
- **Configuration CORS** : Activée pour autoriser les requêtes depuis :
  - `http://localhost:8081` (frontend principal)
  - `http://localhost:3000` (alternative frontend)
  - `http://localhost:4200` (Angular frontend)
- **Méthodes autorisées** : `GET`, `POST`, `PUT`, `DELETE`, `OPTIONS`, `PATCH`
- **Headers autorisés** : `Content-Type`, `Authorization`, `X-USER-ID`, `X-Requested-With`
- **Credentials** : Autorisés (cookies, tokens)
- **Cache preflight** : 3600 secondes (1 heure)

**En production** : Remplacer les origines locales par le domaine réel de l'application frontend dans `CorsConfig.java`.

---

Pour toute question ou besoin d'extension, demander la doc ou l'implémentation correspondante.

