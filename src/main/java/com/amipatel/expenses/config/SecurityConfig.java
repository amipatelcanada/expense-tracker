package com.amipatel.expenses.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())                          // OK for an API used by Postman
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/actuator/health").permitAll()   // anyone can check health
                        .requestMatchers("/api/admin/**").hasRole("ADMIN") // only admins
                        .anyRequest().authenticated())                     // everything else: must log in
                .httpBasic(Customizer.withDefaults());                 // login with username + password
        return http.build();
    }

    // practice users; real apps store BCrypt-hashed passwords or use a login provider
    @Bean
    UserDetailsService users() {
        return new InMemoryUserDetailsManager(
                User.withUsername("asha").password("{noop}pass123").roles("USER").build(),
                User.withUsername("ravi").password("{noop}pass123").roles("USER").build(),
                User.withUsername("admin").password("{noop}admin123").roles("USER", "ADMIN").build());
    }
}