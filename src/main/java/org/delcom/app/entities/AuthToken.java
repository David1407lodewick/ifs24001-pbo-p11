package org.delcom.app.entities;

import java.time.LocalDateTime;
import java.util.UUID;
import jakarta.persistence.*;

@Entity
@Table(name = "auth_tokens")
public class AuthToken {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(name = "token", nullable = false, columnDefinition = "TEXT")
    private String token;

    @Column(name = "user_id", nullable = false)
    private UUID userId;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
    
    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;

    public AuthToken() {}

    public AuthToken(UUID userId, String token) {
        this.userId = userId;
        this.token = token;
    }

    // Helper check expired
    public boolean isExpired() { 
        if (expiresAt == null) return false;
        return LocalDateTime.now().isAfter(expiresAt); 
    }

    // Getters Setters
    public UUID getId() { return id; }
    public void setId(UUID id) { this.id = id; } // Tambahan setter ID (berguna untuk test)
    
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
    
    public UUID getUserId() { return userId; }
    public void setUserId(UUID userId) { this.userId = userId; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; } // Tambahan setter CreatedAt
    
    public LocalDateTime getExpiresAt() { return expiresAt; }
    
    // --- [PENTING] Ini yang memperbaiki error di Test ---
    public void setExpiresAt(LocalDateTime expiresAt) { 
        this.expiresAt = expiresAt; 
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        // Default token expired 24 jam jika belum diset manual
        if (expiresAt == null) expiresAt = LocalDateTime.now().plusDays(1);
    }
}