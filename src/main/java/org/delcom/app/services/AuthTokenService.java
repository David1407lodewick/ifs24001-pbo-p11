package org.delcom.app.services;

import java.util.UUID;
import org.delcom.app.entities.AuthToken;
import org.delcom.app.repositories.AuthTokenRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthTokenService {

    private final AuthTokenRepository authTokenRepository;

    public AuthTokenService(AuthTokenRepository authTokenRepository) {
        this.authTokenRepository = authTokenRepository;
    }

    /**
     * Membuat Token baru saat user berhasil Login
     */
    @Transactional
    public AuthToken createToken(UUID userId) {
        // Generate random string untuk token
        String tokenString = UUID.randomUUID().toString();
        
        // Buat object entity (Expires otomatis diatur di Entity @PrePersist)
        AuthToken authToken = new AuthToken(userId, tokenString);
        
        return authTokenRepository.save(authToken);
    }

    /**
     * Validasi Token: Cek apakah token ada di DB dan belum kadaluarsa.
     * Dipanggil oleh Interceptor/Filter setiap ada request masuk.
     */
    @Transactional(readOnly = true)
    public AuthToken validateToken(String tokenString) {
        return authTokenRepository.findByToken(tokenString)
                .filter(token -> !token.isExpired()) // Filter: hanya lolos jika TIDAK expired
                .orElse(null); // Return null jika token tidak ketemu atau sudah expired
    }

    /**
     * Logout: Menghapus semua token milik user tersebut
     */
    @Transactional
    public void deleteAuthToken(UUID userId) {
        authTokenRepository.deleteByUserId(userId);
    }
}