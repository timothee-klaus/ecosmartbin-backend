package com.ecosmart.ecosmart_bin.controlleur;

import com.ecosmart.ecosmart_bin.dto.LoginRequest;
import com.ecosmart.ecosmart_bin.dto.RegisterRequest;
import com.ecosmart.ecosmart_bin.entity.User;
import com.ecosmart.ecosmart_bin.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentification", description = "Inscription et connexion (email ou carte étudiante)")
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    @Operation(summary = "Inscription (citoyen ou étudiant)",
            description = "Si 'numeroCarte' fourni → compte étudiant + 10 pts bonus. Points x2 par dépôt.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Inscription réussie"),
            @ApiResponse(responseCode = "400", description = "Email ou carte déjà utilisés")
    })
    @io.swagger.v3.oas.annotations.parameters.RequestBody(content = @Content(examples = {
            @ExampleObject(name = "Citoyen", value =
                    "{ \"nom\": \"Dupont\", \"prenom\": \"Jean\", \"email\": \"jean@gmail.com\", " +
                            "\"password\": \"pass123\", \"telephone\": \"+228 90000000\" }"),
            @ExampleObject(name = "Étudiant", value =
                    "{ \"nom\": \"Koffi\", \"prenom\": \"Amavi\", \"email\": \"amavi@univ.tg\", " +
                            "\"password\": \"pass123\", \"telephone\": \"+228 91000000\", " +
                            "\"numeroCarte\": \"645251\" }")
    }))
    // ✅ BUG CORRIGÉ — retourne Map<String,Object> au lieu de ResponseEntity<?>
    // L'ancien code avec <?> + .orElse() ne compilait pas
    public ResponseEntity<Map<String, Object>> register(@RequestBody RegisterRequest request) {
        try {
            User user = userService.register(request);
            Map<String, Object> response = new HashMap<>();
            response.put("id", user.getId());
            response.put("nom", user.getNom());
            response.put("prenom", user.getPrenom());
            response.put("email", user.getEmail());
            response.put("telephone", user.getTelephone());
            response.put("points", user.getPoints());
            response.put("numero_carte", user.getNumeroCarte());
            response.put("date_creation", user.getCreatedAt() != null ? user.getCreatedAt().toString() : null);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, Object> erreur = new HashMap<>();
            erreur.put("erreur", e.getMessage());
            return ResponseEntity.badRequest().body(erreur);
        }
    }

    @PostMapping("/login")
    @Operation(summary = "Connexion par email OU par carte étudiant",
            description = "Si numeroCarte fourni → priorité sur email.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Connexion réussie"),
            @ApiResponse(responseCode = "401", description = "Identifiants incorrects")
    })
    @io.swagger.v3.oas.annotations.parameters.RequestBody(content = @Content(examples = {
            @ExampleObject(name = "Par email", value =
                    "{ \"email\": \"jean@gmail.com\", \"password\": \"pass123\" }"),
            @ExampleObject(name = "Par carte étudiant", value =
                    "{ \"numeroCarte\": \"645251\", \"password\": \"pass123\" }")
    }))
    // ✅ BUG CORRIGÉ — utilise if/else au lieu de .map().orElse()
    // .map().orElse() avec ResponseEntity<?> = erreur de compilation garantie
    public ResponseEntity<Map<String, Object>> login(@RequestBody LoginRequest request) {
        Optional<User> optUser;
        if (request.getNumeroCarte() != null && !request.getNumeroCarte().isBlank()) {
            optUser = userService.loginParCarte(request.getNumeroCarte(), request.getPassword());
        } else {
            optUser = userService.loginParEmail(request.getEmail(), request.getPassword());
        }
        if (optUser.isPresent()) {
            User user = optUser.get();
            Map<String, Object> response = new HashMap<>();
            response.put("token", "eyJhbGci..."); // TODO: générer un vrai JWT
            Map<String, Object> userMap = new HashMap<>();
            userMap.put("id", user.getId());
            userMap.put("nom", user.getNom());
            userMap.put("prenom", user.getPrenom());
            userMap.put("email", user.getEmail());
            userMap.put("telephone", user.getTelephone());
            userMap.put("points", user.getPoints());
            userMap.put("numero_carte", user.getNumeroCarte());
            userMap.put("date_creation", user.getCreatedAt() != null ? user.getCreatedAt().toString() : null);
            response.put("user", userMap);
            return ResponseEntity.ok(response);
        } else {
            Map<String, Object> erreur = new HashMap<>();
            erreur.put("erreur", "Identifiants incorrects. Vérifiez votre email/carte et mot de passe.");
            return ResponseEntity.status(401).body(erreur);
        }
    }
}