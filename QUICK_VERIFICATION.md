# ⚡ Vérification Rapide - Checklist 2 Minutes
## ✅ Avant de Déployer
### 1. Code Compilé ?
```bash
cd /home/klaus/Documents/Code/Backend/Spring/ecosmart_bin
mvn clean compile
# Doit afficher: [INFO] BUILD SUCCESS
```
### 2. JAR Créé ?
```bash
ls -lh target/ecosmart-bin-0.0.1-SNAPSHOT.jar
# Doit afficher: -rw-rw-r-- ... ecosmart-bin-0.0.1-SNAPSHOT.jar (53M)
```
### 3. Fichiers Créés Présents ?
```bash
ls -1 src/main/java/com/ecosmart/ecosmart_bin/entity/PlasticType.java
ls -1 src/main/java/com/ecosmart/ecosmart_bin/dto/BinRequest.java
ls -1 src/main/java/com/ecosmart/ecosmart_bin/dto/PlasticTypeDTO.java
ls -1 src/main/resources/import.sql
# Tous doivent afficher les fichiers
```
### 4. Documentation Présente ?
```bash
ls -1 PLASTIC_TYPES_GUIDE.md
ls -1 API_TEST_GUIDE.md
ls -1 IMPLEMENTATION_SUMMARY.md
ls -1 README_DEPLOYMENT.md
# Tous doivent exister
```
---
## ✅ Après Déploiement
### 1. Application Démarre ?
```bash
java -jar target/ecosmart-bin-0.0.1-SNAPSHOT.jar
# Doit afficher: ... Started EcosmartBinApplication in X.XXX seconds
```
### 2. Types Accessibles ?
```bash
curl http://localhost:8080/api/bins/types
# Doit retourner JSON avec 7 types
```
### 3. Créer une Borne ?
```bash
curl -X POST http://localhost:8080/api/bins \
  -H "Content-Type: application/json" \
  -d '{"nom":"Test","localisation":"Test","typeMatiere":"PET"}'
# Doit retourner id, typeMatiere: "PET", pointsParKg: 150
```
### 4. Lister par Type ?
```bash
curl http://localhost:8080/api/bins/type/PET
# Doit retourner tableau avec la borne créée
```
---
## 📊 Résumé Rapide
| Étape | Status | Commande de Vérification |
|-------|--------|--------------------------|
| Compile | ✅ | `mvn clean compile` |
| JAR | ✅ | `ls target/*.jar` |
| Files | ✅ | `ls src/main/java/.../PlasticType.java` |
| Docs | ✅ | `ls *.md` |
| Run | 🟡 | `java -jar target/*.jar` |
| API | 🟡 | `curl http://localhost:8080/api/bins/types` |
---
## 🎯 Points Clés à Vérifier
- ✅ 7 types dans PlasticType.java
- ✅ BinRequest pour créer bornes
- ✅ Bin.java a @PrePersist
- ✅ BinController a GET /types
- ✅ BinController a GET /type/{type}
- ✅ DepositService calcule points × bin.pointsParKg
- ✅ import.sql nettoie les NULL
- ✅ data.sql initialise les points
---
## 🚀 Go / No-Go
**GO PRODUCTION** si:
- [x] BUILD SUCCESS
- [x] Tous les fichiers présents
- [x] Documentation complète
- [x] Tests API fonctionnent
**NO-GO** si:
- [ ] BUILD ERROR
- [ ] Fichiers manquants
- [ ] Erreurs runtime
- [ ] Endpoints inaccessibles
---
**Temps moyen de vérification**: 2 minutes ⚡
