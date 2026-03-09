package com.aluracursos.Challenge.Foro.Hub.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfigurations {
    @Bean // Marca este método como un bean de Spring
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http.csrf(csrf -> csrf.disable()) // Deshabilita la protección CSRF (común para APIs REST sin sesiones)
                .sessionManagement(sm -> sm.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) // Configura la gestión de sesiones como Stateless (sin estado, ideal para JWT)
                .authorizeHttpRequests(req -> req.anyRequest().permitAll()) // Permite TODAS las peticiones sin autenticación por ahora
                .build();
    }

}
