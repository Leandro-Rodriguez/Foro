package com.ejemplo.foro.security;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf().disable()
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/topicos").permitAll()   // GET público
                        .requestMatchers("/auth").permitAll()      // auth público
                        .anyRequest().authenticated()              // resto protegido
                );
        return http.build();
    }
}