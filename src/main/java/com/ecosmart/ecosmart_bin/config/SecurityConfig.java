package com.ecosmart.ecosmart_bin.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            // ✅ Activer la configuration CORS (utilise le bean corsConfigurationSource défini dans CorsConfig)
            .cors(Customizer.withDefaults())
            
            // ✅ Désactiver CSRF (inutile pour une API stateless)
            .csrf(AbstractHttpConfigurer::disable)
            
            // ✅ Autoriser toutes les requêtes (l'authentification est gérée manuellement via X-USER-ID dans les controllers)
            // Cela permet d'éviter que Spring Security ne bloque les endpoints publics comme /api/auth/login
            .authorizeHttpRequests(auth -> auth
                .anyRequest().permitAll()
            );

        return http.build();
    }
}

