# 📚 Guide des Types de Plastiques et Attribution des Points

Ce document explique les 7 types de plastiques supportés par le système EcoSmartBin et comment les points sont attribués.

## 🎯 Vue d'ensemble

Le système recycling d'EcoSmartBin utilise les **7 codes de recyclage internationaux** pour catégoriser les plastiques. Chaque type a une valeur écologique différente, d'où des points différenciés.

## 📊 Tableau récapitulatif

| # | Code | Nom | Description | Exemples | Points/kg |
|---|------|------|-------------|----------|-----------|
| 1 | **1** | **PET** | Polyéthylène Téréphtalate | Bouteilles d'eau, jus, bières | **150** ⭐ |
| 2 | **2** | **HDPE** | Polyéthylène Haute Densité | Bidons de lait, flacons de détergent | **140** |
| 3 | **3** | **PVC** | Polychlorure de Vinyle | Tuyaux, câbles, cartes bancaires | **120** |
| 4 | **4** | **LDPE** | Polyéthylène Basse Densité | Sacs plastiques fins, films alimentaires | **110** |
| 5 | **5** | **PP** | Polypropylène | Pots de yaourt, bouchons, pailles, contenants | **130** |
| 6 | **6** | **PS** | Polystyrène | Gobelets jetables, barquettes, emballages | **100** |
| 7 | **7** | **OTHER** | Autres / Variés | Polycarbonates, mélanges, bioplastiques | **90** |

## 🏆 Classement des Points

Du plus au moins valorisé :

```
1. PET    → 150 pts/kg  (bouteilles d'eau, très commun et recyclable)
2. PP     → 130 pts/kg  (polypropylène, bon taux de recyclage)
3. HDPE   → 140 pts/kg  (bidons de lait, bonne qualité de matière)
4. PVC    → 120 pts/kg  (polychlorure, plus difficile à recycler)
5. LDPE   → 110 pts/kg  (sacs fins, moins dense)
6. PS     → 100 pts/kg  (polystyrène, très friable)
7. OTHER  → 90 pts/kg   (mélanges, plus complexes)
```

## 💡 Pourquoi ces valeurs ?

### Haut rendement (150-140 pts/kg)
- **PET** : Très présent, facile à trier, recyclable à 100%
- **HDPE** : Bon taux de recyclage, matière de qualité

### Bon rendement (130-110 pts/kg)
- **PP** : Courant, bonne qualité de matière recycle
- **LDPE** : Moins dense mais toujours valuable

### Rendement normal (100-90 pts/kg)
- **PS** : Friable, plus complexe à recycler
- **OTHER** : Mélanges, nécessite un tri supplémentaire

## 🔍 Reconnaissance des plastiques

### Sur les emballages
Chaque produit en plastique porte un **triangle avec un chiffre** :

```
    ▲
   /1\    = PET
  /___\
```

Ce chiffre (1 à 7) identifie le type de plastique.

### En pratique
- **Bouteilles d'eau, sodas** → PET (1) → 150 pts/kg
- **Bouteille de lait** → HDPE (2) → 140 pts/kg
- **Tuyau d'arrosage** → PVC (3) → 120 pts/kg
- **Sac plastique fin** → LDPE (4) → 110 pts/kg
- **Pot de yaourt** → PP (5) → 130 pts/kg
- **Gobelet jetable** → PS (6) → 100 pts/kg
- **CD/DVD** → OTHER (7) → 90 pts/kg

## 📱 Utilisation côté Mobile

### Avant de recycler
1. **Regarder le code** sur le plastique (1-7)
2. **Trouver la borne correspondante** sur la carte
3. **Déposer et scanner** le QR code
4. **Points = poids × points/kg du type**

### Exemple
```
Vous avez 350g de bouteille PET
→ Borne PET : 0.35 kg × 150 pts/kg = 52 points ✨
→ Borne PP : 0.35 kg × 130 pts/kg = 46 points
```

## 🌍 Impact écologique

Le classement des points reflète l'impact écologique :

| Métrique | PET | HDPE | PP | PS | LDPE | PVC | OTHER |
|----------|-----|------|----|----|------|-----|-------|
| Recyclabilité | 95% | 90% | 85% | 70% | 80% | 65% | 60% |
| Durée dégradation | 450 ans | 500 ans | 500 ans | 500+ ans | 500 ans | 1000 ans | Varié |
| Réutilisabilité | Très facile | Facile | Facile | Difficile | Moyen | Très difficile | Complexe |

**Plus haut le score de recyclabilité → Plus haut le nombre de points**

## 🎯 API Endpoints

### Lister les types disponibles
```bash
GET /api/bins/types

[
  {
    "code": 1,
    "nom": "PET (Polyéthylène Téréphtalate)",
    "description": "Bouteilles d'eau, boissons gazeuses",
    "pointsParKg": 150
  },
  ...
]
```

### Créer une borne pour un type spécifique
```bash
POST /api/bins

{
  "nom": "Borne PET - Campus",
  "localisation": "Université de Lomé",
  "typeMatiere": "PET"
}
```

### Lister les bornes d'un type
```bash
GET /api/bins/type/PET

[
  {
    "id": 1,
    "nom": "Borne PET - Campus",
    "typeMatiere": "PET",
    "pointsParKg": 150,
    "etat": "VIDE",
    "niveauRemplissage": 0
  }
]
```

## 💬 FAQ

**Q : Pourquoi PET à 150 et PS à 100 ?**
A : PET a un meilleur taux de recyclage et crée moins de déchets dans le processus.

**Q : Puis-je mélanger les plastiques dans une borne ?**
A : Non, chaque borne accepte un seul type. Vérifier le code avant de déposer.

**Q : Quel est le plastique le plus recyclé ?**
A : PET, car c'est le plus courant (bouteilles). Les points reflètent cette demande.

**Q : Comment savoir quel type est mon plastique ?**
A : Chercher le triangle avec le chiffre 1-7 sur l'emballage.

**Q : Puis-je recevoir plus de points pour un type spécifique ?**
A : Oui, choisir une borne PET plutôt que PS pour le même poids = plus de points.

## 🔗 Ressources externes

- [International Plastic Identification Code](https://en.wikipedia.org/wiki/Resin_identification_code)
- [Recycling Standards](https://www.iso.org/standard/71200.html)
- [PlasticsEurope Guide](https://www.plasticseurope.org/)

---

**Dernière mise à jour** : 2026-03-13

