package com.ecosmart.ecosmart_bin.entity;

/**
 * Énumération des 7 principaux codes de recyclage de plastique
 * Chaque type a ses propres points attribués par kg
 */
public enum PlasticType {
    
    PET(1, "PET (Polyéthylène Téréphtalate)", "Bouteilles d'eau, boissons gazeuses", 5),
    HDPE(2, "HDPE (Polyéthylène Haute Densité)", "Bidons de lait, flacons de détergent", 8),
    PVC(3, "PVC (Polychlorure de Vinyle)", "Tuyaux, câbles, cartes bancaires", 3),
    LDPE(4, "LDPE (Polyéthylène Basse Densité)", "Sacs plastiques fins, films alimentaires", 4),
    PP(5, "PP (Polypropylène)", "Pots de yaourt, bouchons, pailles", 6),
    PS(6, "PS (Polystyrène)", "Gobelets jetables, barquettes, emballages", 4),
    OTHER(7, "Autres", "Polycarbonates, mélanges, bioplastiques, CD/DVD", 1);

    private final int code;
    private final String nom;
    private final String description;
    private final int pointsParKg;

    PlasticType(int code, String nom, String description, int pointsParKg) {
        this.code = code;
        this.nom = nom;
        this.description = description;
        this.pointsParKg = pointsParKg;
    }

    public int getCode() {
        return code;
    }

    public String getNom() {
        return nom;
    }

    public String getDescription() {
        return description;
    }

    public int getPointsParKg() {
        return pointsParKg;
    }

    public int getPoints() {
        return pointsParKg;
    }

    /**
     * Retourne le type de plastique basé sur le code numérique
     */
    public static PlasticType fromCode(int code) {
        for (PlasticType type : PlasticType.values()) {
            if (type.code == code) {
                return type;
            }
        }
        return OTHER; // Par défaut
    }
}

