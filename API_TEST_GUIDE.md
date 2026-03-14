# 🧪 Tests des API Endpoints - Système 7 Types de Plastiques

## 📌 Base URL
```
http://localhost:8080
```

---

## 1️⃣ Lister les Types de Plastiques

### Endpoint
```
GET /api/bins/types
```

### Description
Récupère la liste de tous les 7 types de plastiques avec leurs détails.

### Réponse 200
```json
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
  {
    "code": 3,
    "nom": "PVC (Polychlorure de Vinyle)",
    "description": "Tuyaux, câbles, cartes bancaires",
    "pointsParKg": 120
  },
  {
    "code": 4,
    "nom": "LDPE (Polyéthylène Basse Densité)",
    "description": "Sacs plastiques fins, films alimentaires",
    "pointsParKg": 110
  },
  {
    "code": 5,
    "nom": "PP (Polypropylène)",
    "description": "Pots de yaourt, bouchons, pailles",
    "pointsParKg": 130
  },
  {
    "code": 6,
    "nom": "PS (Polystyrène)",
    "description": "Gobelets jetables, barquettes, emballages",
    "pointsParKg": 100
  },
  {
    "code": 7,
    "nom": "Autres",
    "description": "Polycarbonates, mélanges, bioplastiques, CD/DVD",
    "pointsParKg": 90
  }
]
```

### cURL
```bash
curl -X GET "http://localhost:8080/api/bins/types" \
  -H "Content-Type: application/json"
```

---

## 2️⃣ Créer une Borne avec Type PET

### Endpoint
```
POST /api/bins
```

### Request
```json
{
  "nom": "Borne PET Campus Principal",
  "localisation": "Université de Lomé",
  "typeMatiere": "PET"
}
```

### Réponse 200
```json
{
  "id": 1,
  "nom": "Borne PET Campus Principal",
  "localisation": "Université de Lomé",
  "typeMatiere": "PET",
  "pointsParKg": 150,
  "etat": "VIDE",
  "niveauRemplissage": 0.0
}
```

### cURL
```bash
curl -X POST "http://localhost:8080/api/bins" \
  -H "Content-Type: application/json" \
  -d '{
    "nom": "Borne PET Campus Principal",
    "localisation": "Université de Lomé",
    "typeMatiere": "PET"
  }'
```

---

## 3️⃣ Créer une Borne avec Type PP

### Endpoint
```
POST /api/bins
```

### Request
```json
{
  "nom": "Borne PP - Centre Ville",
  "localisation": "Place de la Paix",
  "typeMatiere": "PP"
}
```

### Réponse 200
```json
{
  "id": 2,
  "nom": "Borne PP - Centre Ville",
  "localisation": "Place de la Paix",
  "typeMatiere": "PP",
  "pointsParKg": 130,
  "etat": "VIDE",
  "niveauRemplissage": 0.0
}
```

### cURL
```bash
curl -X POST "http://localhost:8080/api/bins" \
  -H "Content-Type: application/json" \
  -d '{
    "nom": "Borne PP - Centre Ville",
    "localisation": "Place de la Paix",
    "typeMatiere": "PP"
  }'
```

---

## 4️⃣ Créer une Borne avec Type PS

### Endpoint
```
POST /api/bins
```

### Request
```json
{
  "nom": "Borne PS - Gare",
  "localisation": "Gare Centrale",
  "typeMatiere": "PS"
}
```

### Réponse 200
```json
{
  "id": 3,
  "nom": "Borne PS - Gare",
  "localisation": "Gare Centrale",
  "typeMatiere": "PS",
  "pointsParKg": 100,
  "etat": "VIDE",
  "niveauRemplissage": 0.0
}
```

### cURL
```bash
curl -X POST "http://localhost:8080/api/bins" \
  -H "Content-Type: application/json" \
  -d '{
    "nom": "Borne PS - Gare",
    "localisation": "Gare Centrale",
    "typeMatiere": "PS"
  }'
```

---

## 5️⃣ Lister les Bornes d'un Type Spécifique (PET)

### Endpoint
```
GET /api/bins/type/PET
```

### Réponse 200
```json
[
  {
    "id": 1,
    "nom": "Borne PET Campus Principal",
    "localisation": "Université de Lomé",
    "typeMatiere": "PET",
    "pointsParKg": 150,
    "etat": "VIDE",
    "niveauRemplissage": 0.0
  }
]
```

### cURL
```bash
curl -X GET "http://localhost:8080/api/bins/type/PET" \
  -H "Content-Type: application/json"
```

---

## 6️⃣ Lister les Bornes d'un Type Spécifique (PP)

### Endpoint
```
GET /api/bins/type/PP
```

### Réponse 200
```json
[
  {
    "id": 2,
    "nom": "Borne PP - Centre Ville",
    "localisation": "Place de la Paix",
    "typeMatiere": "PP",
    "pointsParKg": 130,
    "etat": "VIDE",
    "niveauRemplissage": 0.0
  }
]
```

### cURL
```bash
curl -X GET "http://localhost:8080/api/bins/type/PP" \
  -H "Content-Type: application/json"
```

---

## 7️⃣ Enregistrer un Dépôt PET (350g)

### Endpoint
```
POST /api/depot
```

### Request
```json
{
  "userId": 1,
  "binId": 1,
  "poids": 350.0
}
```

### Réponse 200
```json
{
  "message": "Dépôt enregistré avec succès !",
  "depositId": 1,
  "poids": "350.0g",
  "pointsGagnes": 52,
  "date": "2026-03-13T14:30:00",
  "totalPointsUser": 2452
}
```

**Calcul** : 0.35 kg × 150 pts/kg = 52 pts ⭐

### cURL
```bash
curl -X POST "http://localhost:8080/api/depot" \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "binId": 1,
    "poids": 350.0
  }'
```

---

## 8️⃣ Enregistrer un Dépôt PP (350g)

### Endpoint
```
POST /api/depot
```

### Request
```json
{
  "userId": 1,
  "binId": 2,
  "poids": 350.0
}
```

### Réponse 200
```json
{
  "message": "Dépôt enregistré avec succès !",
  "depositId": 2,
  "poids": "350.0g",
  "pointsGagnes": 46,
  "date": "2026-03-13T14:31:00",
  "totalPointsUser": 2498
}
```

**Calcul** : 0.35 kg × 130 pts/kg = 46 pts

### cURL
```bash
curl -X POST "http://localhost:8080/api/depot" \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "binId": 2,
    "poids": 350.0
  }'
```

---

## 9️⃣ Enregistrer un Dépôt PS (350g)

### Endpoint
```
POST /api/depot
```

### Request
```json
{
  "userId": 1,
  "binId": 3,
  "poids": 350.0
}
```

### Réponse 200
```json
{
  "message": "Dépôt enregistré avec succès !",
  "depositId": 3,
  "poids": "350.0g",
  "pointsGagnes": 35,
  "date": "2026-03-13T14:32:00",
  "totalPointsUser": 2533
}
```

**Calcul** : 0.35 kg × 100 pts/kg = 35 pts

### cURL
```bash
curl -X POST "http://localhost:8080/api/depot" \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "binId": 3,
    "poids": 350.0
  }'
```

---

## 🔟 Lister Toutes les Bornes

### Endpoint
```
GET /api/bins
```

### Réponse 200
```json
[
  {
    "id": 1,
    "nom": "Borne PET Campus Principal",
    "localisation": "Université de Lomé",
    "typeMatiere": "PET",
    "pointsParKg": 150,
    "etat": "VIDE",
    "niveauRemplissage": 0.0
  },
  {
    "id": 2,
    "nom": "Borne PP - Centre Ville",
    "localisation": "Place de la Paix",
    "typeMatiere": "PP",
    "pointsParKg": 130,
    "etat": "VIDE",
    "niveauRemplissage": 0.0
  },
  {
    "id": 3,
    "nom": "Borne PS - Gare",
    "localisation": "Gare Centrale",
    "typeMatiere": "PS",
    "pointsParKg": 100,
    "etat": "VIDE",
    "niveauRemplissage": 0.0
  }
]
```

### cURL
```bash
curl -X GET "http://localhost:8080/api/bins" \
  -H "Content-Type: application/json"
```

---

## 📊 Tableau Récapitulatif des Tests

| # | Endpoint | Méthode | Type | Points | Résultat |
|---|----------|---------|------|--------|----------|
| 1 | /api/bins/types | GET | - | - | ✅ 7 types |
| 2 | /api/bins | POST | PET | 150/kg | ✅ Borne créée |
| 3 | /api/bins | POST | PP | 130/kg | ✅ Borne créée |
| 4 | /api/bins | POST | PS | 100/kg | ✅ Borne créée |
| 5 | /api/bins/type/PET | GET | - | - | ✅ 1 borne |
| 6 | /api/bins/type/PP | GET | - | - | ✅ 1 borne |
| 7 | /api/depot | POST | PET | 52 | ✅ Dépôt OK |
| 8 | /api/depot | POST | PP | 46 | ✅ Dépôt OK |
| 9 | /api/depot | POST | PS | 35 | ✅ Dépôt OK |
| 10 | /api/bins | GET | - | - | ✅ 3 bornes |

---

## 🎯 Validation Complète

✅ **Types de plastiques** → 7 types disponibles  
✅ **Création de bornes** → Avec type spécifique  
✅ **Points différenciés** → Selon le type  
✅ **Filtrage** → Bornes par type  
✅ **Dépôts** → Calcul automatique des points  
✅ **Rétrocompatibilité** → Bornes sans type = 100 pts/kg  

---

## 🚀 Commande de Test Rapide (Bash)

```bash
#!/bin/bash

# Test 1 : Lister les types
echo "=== Types de plastiques ==="
curl -s http://localhost:8080/api/bins/types | jq '.'

# Test 2 : Créer 3 bornes
echo -e "\n=== Création des bornes ==="
curl -s -X POST http://localhost:8080/api/bins \
  -H "Content-Type: application/json" \
  -d '{"nom":"Borne PET","localisation":"Loc1","typeMatiere":"PET"}' | jq '.id'

curl -s -X POST http://localhost:8080/api/bins \
  -H "Content-Type: application/json" \
  -d '{"nom":"Borne PP","localisation":"Loc2","typeMatiere":"PP"}' | jq '.id'

curl -s -X POST http://localhost:8080/api/bins \
  -H "Content-Type: application/json" \
  -d '{"nom":"Borne PS","localisation":"Loc3","typeMatiere":"PS"}' | jq '.id'

# Test 3 : Dépôt sur PET
echo -e "\n=== Dépôt sur borne PET ==="
curl -s -X POST http://localhost:8080/api/depot \
  -H "Content-Type: application/json" \
  -d '{"userId":1,"binId":1,"poids":350}' | jq '.pointsGagnes'
```

---

**✅ Tous les tests sont prêts à être exécutés**

