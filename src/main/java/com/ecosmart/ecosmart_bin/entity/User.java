package com.ecosmart.ecosmart_bin.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {
    @Column(name = "created_at")
    private java.time.LocalDateTime createdAt;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;
    private String prenom;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String password;

    private int points;
    private String role; // USER, ADMIN, AGENT
    private String telephone;


    // ✅ Champ API : numéro de carte étudiant (optionnel, unique en base)
    // Permet la connexion par carte au lieu de l'email
    // Exemple : "645251"
    @Column(name = "numero_carte", unique = true)
    private String numeroCarte;

    // ✅ AJOUT 2 — flag étudiant vérifié
    // Si true → les points sont multipliés x2 à chaque dépôt
    private boolean estEtudiant;
}