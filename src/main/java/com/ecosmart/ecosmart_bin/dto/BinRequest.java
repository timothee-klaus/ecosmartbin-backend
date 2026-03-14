package com.ecosmart.ecosmart_bin.dto;

import com.ecosmart.ecosmart_bin.entity.PlasticType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO pour créer ou mettre à jour une borne
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BinRequest {
    private String nom;
    private String localisation;
    private double latitude;
    private double longitude;
}

