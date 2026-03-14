-- Initialisation des bornes avec les 7 types de plastique et leurs pointsParKg

-- PET (Polyéthylène Téréphtalate) : 150 points/kg
-- HDPE (Polyéthylène Haute Densité) : 140 points/kg
-- PVC (Polychlorure de Vinyle) : 120 points/kg
-- LDPE (Polyéthylène Basse Densité) : 110 points/kg
-- PP (Polypropylène) : 130 points/kg
-- PS (Polystyrène) : 100 points/kg
-- OTHER (Autres, polycarbonates, mélanges) : 90 points/kg

-- Mise à jour des bornes existantes si elles ont un typeMatiere
UPDATE bin SET points_par_kg = COALESCE(points_par_kg, 150)
WHERE type_matiere = 'PET' OR (type_matiere IS NULL AND nom ILIKE '%PET%');

UPDATE bin SET points_par_kg = COALESCE(points_par_kg, 140)
WHERE type_matiere = 'HDPE' OR (type_matiere IS NULL AND nom ILIKE '%HDPE%');

UPDATE bin SET points_par_kg = COALESCE(points_par_kg, 120)
WHERE type_matiere = 'PVC' OR (type_matiere IS NULL AND nom ILIKE '%PVC%');

UPDATE bin SET points_par_kg = COALESCE(points_par_kg, 110)
WHERE type_matiere = 'LDPE' OR (type_matiere IS NULL AND nom ILIKE '%LDPE%');

UPDATE bin SET points_par_kg = COALESCE(points_par_kg, 130)
WHERE type_matiere = 'PP' OR (type_matiere IS NULL AND nom ILIKE '%PP%');

UPDATE bin SET points_par_kg = COALESCE(points_par_kg, 100)
WHERE type_matiere = 'PS' OR (type_matiere IS NULL AND nom ILIKE '%PS%');

UPDATE bin SET points_par_kg = COALESCE(points_par_kg, 90)
WHERE type_matiere = 'OTHER' OR type_matiere IS NULL;

-- Si aucune valeur par défaut trouvée, attribuer 100 points/kg (par sécurité)
UPDATE bin SET points_par_kg = 100 WHERE points_par_kg IS NULL OR points_par_kg = 0;



