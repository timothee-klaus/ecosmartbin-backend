// DepositRequest.java
package com.ecosmart.ecosmart_bin.dto;

import lombok.Data;
import com.ecosmart.ecosmart_bin.entity.PlasticType;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * DTO pour l'enregistrement d'un dépôt de plastique.
 * Utilisé par l'endpoint POST /api/depot.
 *
 * Corps attendu :
 * {
 *   "numero_carte": 645251,
 *   "binId": 1,
 *   "poids": 500,
 *   "typePlastique": "PET"
 * }
 *
 * Le champ typePlastique est obligatoire et doit être l'une des valeurs :
 * PET, HDPE, PVC, LDPE, PP, PS, OTHER
 */
@Data
public class DepositRequest {
    private String numeroCarte;
    private Long binId;
    private double poids; // en grammes
    @Schema(description = "Type de plastique", example = "PET", allowableValues = {"PET", "HDPE", "PVC", "LDPE", "PP", "PS", "OTHER"})
    private PlasticType typePlastique; // obligatoire pour attribuer les points
}