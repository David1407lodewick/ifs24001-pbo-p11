package org.delcom.app.repositories;

import org.delcom.app.entities.AuthToken;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AuthTokenRepository extends JpaRepository<AuthToken, UUID> {
    // Cari token string untuk validasi
    Optional<AuthToken> findByToken(String token);
    
    // Hapus token milik user tertentu (Logout)
    void deleteByUserId(UUID userId);
}