package org.delcom.app.configs;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    // Bean untuk Hash Password (Wajib ada)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Konfigurasi Security Chain
    // Kita matikan CSRF dan Basic Auth bawaan karena kita pakai Token sendiri
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(csrf -> csrf.disable()) // Disable CSRF untuk API
            .authorizeHttpRequests(auth -> auth
                // Izinkan akses public ke URL ini
                .requestMatchers("/api/auth/**").permitAll() 
                .requestMatchers("/api/events/**").permitAll() // List event bisa dilihat public
                .requestMatchers("/uploads/**").permitAll() // Foto-foto wajib public
                .anyRequest().permitAll() // Sisanya dihandle manual oleh Interceptor/Filter kita
            );
            
        return http.build();
    }
}