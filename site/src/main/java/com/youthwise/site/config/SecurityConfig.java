package com.youthwise.site.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable()) // disable CSRF for testing with Postman
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/api/auth/**").permitAll() // allow registration + OTP APIs
                        .requestMatchers("/api/roles/**").permitAll() // allow registration + OTP APIs
                        .requestMatchers("/api/causes/**").permitAll() // allow registration + OTP APIs

                        .anyRequest().authenticated() // protect other endpoints
                )
                .formLogin(form -> form.disable()) // disable form login
                .httpBasic(httpBasic -> httpBasic.disable()); // disable HTTP Basic auth

        return http.build();
    }
}
