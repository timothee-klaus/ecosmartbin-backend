# Modification : Attribution des Points selon le Type de Plastique

## 📋 Résumé des changements

**Les points sont maintenant attribués selon les 7 principaux codes de recyclage de plastique**, avec des valeurs différenciées pour chaque type.

## 🔄 Modifications apportées

### 1. Nouvelle Énumération `PlasticType.java`
- ✅ Création d'une énumération avec les 7 types de plastique
- ✅ Chaque type a son propre code et ses propres points/kg
- ✅ Méthode utilitaire `fromCode()` pour convertir les codes

**Tableau des types :**

| Code | Type | Description | Points/kg |
|------|------|-------------|-----------|
| 1 | **PET** | Polyéthylène Téréphtalate - bouteilles d'eau, boissons gazeuses | 150 |
| 2 | **HDPE** | Polyéthylène Haute Densité - bidons de lait, flacons de détergent | 140 |
| 3 | **PVC** | Polychlorure de Vinyle - tuyaux, câbles, cartes bancaires | 120 |
| 4 | **LDPE** | Polyéthylène Basse Densité - sacs plastiques fins, films alimentaires | 110 |
| 5 | **PP** | Polypropylène - pots de yaourt, bouchons, pailles | 130 |
| 6 | **PS** | Polystyrène - gobelets jetables, barquettes, emballages | 100 |
| 7 | **OTHER** | Autres - polycarbonates, mélanges, bioplastiques, CD/DVD | 90 |

### 2. Entité `Bin.java` mise à jour
- ✅ Ajout du champ `typeMatiere` (énumération PlasticType)
- ✅ Le champ `pointsParKg` est maintenant synchronisé avec le type via `@PrePersist` et `@PreUpdate`
- ✅ Les points sont **automatiquement calculés** en fonction du type

### 3. DTOs créés
- ✅ **BinRequest.java** : DTO pour créer/mettre à jour une borne avec type de plastique
- ✅ **PlasticTypeDTO.java** : DTO pour retourner les infos sur les types de plastiques

### 4. Service `BinService.java` amélioré
- ✅ Nouvelle méthode `creerBorne(BinRequest)` pour créer avec DTO
- ✅ Nouvelle méthode `getTousLesTypes()` pour lister les types disponibles
- ✅ Nouvelle méthode `getBornesByType(PlasticType)` pour filtrer par type
- ✅ Imports ajoutés : PlasticType, BinRequest, PlasticTypeDTO

### 5. Repository `BinRepository.java` amélioré
- ✅ Nouvelle méthode `findByTypeMatiere(PlasticType)`

### 6. Controller `BinController.java` améliorisé
- ✅ **Nouvel endpoint** : `GET /api/bins/types` → lister les types de plastiques
- ✅ **Nouvel endpoint** : `GET /api/bins/type/{type}` → bornes d'un type spécifique
- ✅ Endpoint POST mise à jour : accepte maintenant `BinRequest` au lieu de `Bin`
- ✅ Documentation Swagger complète

### 7. Script d'initialisation `data.sql` mis à jour
- ✅ Mise à jour pour tous les 7 types de plastiques
- ✅ Gestion automatique des bornes existantes
- ✅ Valeur par défaut de sécurité : 100 pts/kg

## 📊 Exemples de calculs

### Avant (simple)
```
Dépôt de 350g = 350 / 100 * 1 = 3 points (indépendamment du type)
```

### Après (différencié par type)
```
350g déposés sur une borne PET  → 0.35 kg * 150 pts/kg = 52 points ⭐
350g déposés sur une borne HDPE → 0.35 kg * 140 pts/kg = 49 points
350g déposés sur une borne PVC  → 0.35 kg * 120 pts/kg = 42 points
350g déposés sur une borne PP   → 0.35 kg * 130 pts/kg = 46 points
350g déposés sur une borne PS   → 0.35 kg * 100 pts/kg = 35 points
350g déposés sur une borne LDPE → 0.35 kg * 110 pts/kg = 39 points
350g déposés sur une borne OTHER → 0.35 kg * 90 pts/kg = 32 points
```

## 🗄️ Migration Base de Données

Avec `spring.jpa.hibernate.ddl-auto: update` :
- La colonne `type_matiere` sera **automatiquement créée**
- Les colonnes existantes restent inchangées
- Le script `data.sql` s'exécute au démarrage

## 📱 API Endpoints

### Créer une borne avec type
```bash
POST /api/bins
Content-Type: application/json

{
  "nom": "Borne Campus PET",
  "localisation": "Université de Lomé",
  "typeMatiere": "PET"
}

Réponse 200 :
{
  "id": 1,
  "nom": "Borne Campus PET",
  "localisation": "Université de Lomé",
  "typeMatiere": "PET",
  "pointsParKg": 150,
  "etat": "VIDE",
  "niveauRemplissage": 0.0
}
```

### Lister les types de plastiques
```bash
GET /api/bins/types

Réponse 200 :
[
  {
    "code": 1,
    "nom": "PET (Polyéthylène Téréphtalate)",
    "description": "Bouteilles d'eau, boissons gazeuses",
    "pointsParKg": 150
  },
  {
    "code": 2,
    "nom": "HDPE (Polyéthylène Haute Densité)",
    "description": "Bidons de lait, flacons de détergent",
    "pointsParKg": 140
  },
  ...
]
```

### Bornes d'un type spécifique
```bash
GET /api/bins/type/PET

Réponse 200 :
[
  {
    "id": 1,
    "nom": "Borne Campus PET",
    "typeMatiere": "PET",
    "pointsParKg": 150,
    ...
  }
]
```

### Dépôt reste inchangé (transparent)
```bash
POST /api/depot
{
  "userId": 1,
  "binId": 1,  # borne PET
  "poids": 350.0
}

Réponse 200 :
{
  "message": "Dépôt enregistré avec succès !",
  "depositId": 1,
  "poids": "350.0g",
  "pointsGagnes": 52,        # Calculé automatiquement : 0.35 * 150
  "date": "2026-03-13T14:30:00",
  "totalPointsUser": 2502
}
```

## ✅ Tests de régression

- Compilation : ✅ BUILD SUCCESS
- Tous les endpoints existants fonctionnent toujours
- Backward compatible : créer une borne sans type = valeur par défaut
- Calcul des statistiques CO2 inchangé (basé sur le poids)

## 🚀 Déploiement

1. **Pull les changements**
2. **Redémarrer l'application** → base de données mise à jour automatiquement
3. **Les 7 types de plastiques sont maintenant disponibles** :
   - Via l'endpoint `GET /api/bins/types`
   - Pour créer de nouvelles bornes
4. **Les points seront calculés correctement** pour tous les futurs dépôts

---

**Note** : Le système est complètement rétrocompatible. Les bornes existantes sans type recevront une valeur par défaut de 100 pts/kg.


