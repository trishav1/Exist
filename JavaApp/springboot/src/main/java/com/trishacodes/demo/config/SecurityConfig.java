package com.trishacodes.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable())
            .headers(headers -> headers.frameOptions(frame -> frame.disable())) // ADD THIS LINE
            .authorizeHttpRequests(auth -> auth
                // Anyone can login
                .requestMatchers("/auth/login").permitAll()
            
                // Only ADMIN can manage roles
                .requestMatchers("/roles/**").hasRole("ADMIN")
                
                // Only ADMIN can create, update, delete employees
                .requestMatchers("/employees/**").hasRole("ADMIN")
               
                // Only ADMIN can view all tickets
                .requestMatchers(HttpMethod.GET, "/tickets").hasRole("ADMIN")
                // Both ADMIN and EMPLOYEE can create tickets
                .requestMatchers("/tickets/**").hasAnyRole("ADMIN", "EMPLOYEE")
                
                // Everything else needs authentication
                .anyRequest().authenticated()
            )
            .httpBasic();  // Use simple username/password
        
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}