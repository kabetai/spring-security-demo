package com.example.demo.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

  @Bean
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
    http
        // In fully stateless API credentials used to get JWT token are not persisted.
        // Token gets saved in browser memory and it is only available to current page.
        // CSRF and XSS attacks always lead to opening the client application on a new
        // page, which can’t access the memory of the initial page used to sign in.
        // Spring Security defaults csrf enabled, so needs to be explicitly disabled
        // when
        // not needed
        .csrf(AbstractHttpConfigurer::disable)
        // Spring Security defaults to cors enabled, so needs to be explicitly disabled
        // when not needed
        .cors(cors -> cors.disable())
        .authorizeHttpRequests(auth -> {
          // Don't let Spring Security block favicon
          auth.requestMatchers("/favicon.ico", "/icons/**").permitAll();
          // Allow token endpoint for all
          auth.requestMatchers("/api/auth/token").permitAll();
          // Require authentication for everything else
          auth.anyRequest().authenticated();
        })
        .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
        .formLogin(Customizer.withDefaults())
        .oneTimeTokenLogin(Customizer.withDefaults());
    return http.build();
  }
}
