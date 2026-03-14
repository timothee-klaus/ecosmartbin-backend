package com.ecosmart.ecosmart_bin.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "plastic_points")
public class PlasticPoint {
    @Id
    @Enumerated(EnumType.STRING)
    @Column(name = "type", unique = true, nullable = false)
    private PlasticType type;

    @Column(name = "points_par_kg", nullable = false)
    private int pointsParKg;
}

