package com.ecosmart.ecosmart_bin.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

/**
 * ============================================================
 *  CorsConfig — Configuration CORS pour cross-origin requests
 * ============================================================
 *
 *  Permet au frontend (localhost:8081) d'accéder à l'API
 *  (localhost:8080) en autorisant les requêtes cross-origin.
 *
 *  En production, remplacer "http://localhost:8081" par
 *  le domaine réel de l'application frontend.
 */
@Configuration
public class CorsConfig {

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration configuration = new CorsConfiguration();

        // ✅ Autoriser les origines
        configuration.setAllowedOrigins(Arrays.asList(
                "http://localhost:5173",    // Frontend local
                "http://localhost:3000",    // Alternative frontend
                "http://localhost:4200",    // Angular frontend
                "http://localhost:8000"     // Mobile frontend
        ));

        // ✅ Autoriser les méthodes HTTP
        configuration.setAllowedMethods(Arrays.asList(
                "GET", "POST", "PUT", "DELETE", "OPTIONS", "PATCH"
        ));

        // ✅ Autoriser les headers
        configuration.setAllowedHeaders(Arrays.asList(
                "Content-Type",
                "Authorization",
                "X-USER-ID",
                "X-Requested-With"
        ));

        // ✅ Autoriser les credentials (cookies, tokens)
        configuration.setAllowCredentials(true);

        // ✅ Durée de cache pour la preflight request (en secondes)
        configuration.setMaxAge(3600L);

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }
}

