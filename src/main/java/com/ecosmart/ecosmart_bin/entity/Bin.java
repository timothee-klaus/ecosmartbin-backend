package com.ecosmart.ecosmart_bin.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

     private String nom;
     private String localisation;
     private String etat; // VIDE / PARTIEL / PLEIN
     private double niveauRemplissage;
     private double latitude;
     private double longitude;
}
