package com.sergiomartinez.backendtechnicaltest.common.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {

        return http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/swagger-ui/**", "/swagger-ui.html", "/v3/api-docs/**", "/error")
                        .permitAll()
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/student/**"
                        ).hasAnyRole("MANAGER","ASSISTANT")
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/student/**"
                        ).hasRole("MANAGER")
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/student/**"
                        ).hasRole("MANAGER")
                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/student/**"
                        ).hasRole("MANAGER")
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults())
                .build();
    }
}
