package org.delcom.app.entities;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class AuthTokenTests {

    @Test
    void testTokenCreationAndExpiration() {
        UUID userId = UUID.randomUUID();
        AuthToken token = new AuthToken(userId, "token-string-123");

        // Trigger PrePersist manual jika testing tanpa database
        // Atau kita set manual untuk simulasi
        token.setExpiresAt(LocalDateTime.now().plusDays(1));

        assertNotNull(token.getToken());
        assertFalse(token.isExpired(), "Token baru seharusnya tidak expired");
    }

    @Test
    void testExpiredLogic() {
        AuthToken token = new AuthToken();
        // Method ini sekarang sudah bisa dipanggil karena sudah ditambahkan di Entity
        token.setExpiresAt(LocalDateTime.now().minusDays(1));

        assertTrue(token.isExpired(), "Token dengan tanggal lampau harusnya expired");
    }
}