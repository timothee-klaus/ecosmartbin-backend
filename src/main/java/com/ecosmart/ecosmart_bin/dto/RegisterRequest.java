package com.ecosmart.ecosmart_bin.dto;

import lombok.Data;

@Data
public class RegisterRequest {
    private String nom;
    private String prenom;
    private String email;
    private String password;
    private String telephone;

    // ✅ Champ API : numéro de carte étudiant (optionnel)
    private String numeroCarte;
}