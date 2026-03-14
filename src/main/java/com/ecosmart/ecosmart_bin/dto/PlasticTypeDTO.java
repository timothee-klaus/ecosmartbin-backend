package com.ecosmart.ecosmart_bin.dto;

import com.ecosmart.ecosmart_bin.entity.PlasticType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO pour afficher les informations sur un type de plastique
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlasticTypeDTO {
    private int code;
    private String nom;
    private String description;
    private int pointsParKg;
    
    public static PlasticTypeDTO from(PlasticType type) {
        return new PlasticTypeDTO(
            type.getCode(),
            type.getNom(),
            type.getDescription(),
            type.getPointsParKg()
        );
    }
}

