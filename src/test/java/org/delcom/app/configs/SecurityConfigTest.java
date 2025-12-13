package org.delcom.app.configs;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class SecurityConfigTest {

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private SecurityFilterChain securityFilterChain;

    @Test
    void testPasswordEncoderBeanExists() {
        // Pastikan bean password encoder berhasil dibuat
        assertNotNull(passwordEncoder);
        
        // Test fungsi hash password
        String raw = "password123";
        String encoded = passwordEncoder.encode(raw);
        
        assertNotEquals(raw, encoded);
        assertTrue(passwordEncoder.matches(raw, encoded));
    }

    @Test
    void testSecurityChainLoaded() {
        // Pastikan konfigurasi security berhasil dimuat
        assertNotNull(securityFilterChain);
    }
}