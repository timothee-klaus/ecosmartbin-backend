-- Migration : Nettoyer et initialiser les pointsParKg
-- Cette migration s'exécutera avant data.sql pour éviter les conflits

-- D'abord, mettre à jour les valeurs NULL en 100 (par défaut)
UPDATE bin SET points_par_kg = 100 WHERE points_par_kg IS NULL OR points_par_kg = 0;

-- Ensuite, initialiser les points selon le type de matière
UPDATE bin SET points_par_kg = 150 WHERE type_matiere = 'PET';
UPDATE bin SET points_par_kg = 140 WHERE type_matiere = 'HDPE';
UPDATE bin SET points_par_kg = 120 WHERE type_matiere = 'PVC';
UPDATE bin SET points_par_kg = 110 WHERE type_matiere = 'LDPE';
UPDATE bin SET points_par_kg = 130 WHERE type_matiere = 'PP';
UPDATE bin SET points_par_kg = 100 WHERE type_matiere = 'PS';
UPDATE bin SET points_par_kg = 90 WHERE type_matiere = 'OTHER';

