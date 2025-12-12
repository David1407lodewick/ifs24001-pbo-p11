package org.delcom.app.services;

import org.delcom.app.entities.AuthToken;
import org.delcom.app.repositories.AuthTokenRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthTokenServiceTests {

    @Mock
    private AuthTokenRepository authTokenRepository;

    @InjectMocks
    private AuthTokenService authTokenService;

    @Test
    void testCreateToken() {
        UUID userId = UUID.randomUUID();

        when(authTokenRepository.save(any(AuthToken.class))).thenAnswer(i -> i.getArgument(0));

        AuthToken result = authTokenService.createToken(userId);

        assertNotNull(result);
        assertNotNull(result.getToken());
        assertEquals(userId, result.getUserId());
    }

    @Test
    void testValidateToken_Success() {
        String tokenStr = "valid-token";
        AuthToken mockToken = new AuthToken(UUID.randomUUID(), tokenStr);
        mockToken.setExpiresAt(LocalDateTime.now().plusHours(1)); // Belum expired

        when(authTokenRepository.findByToken(tokenStr)).thenReturn(Optional.of(mockToken));

        AuthToken result = authTokenService.validateToken(tokenStr);
        assertNotNull(result);
    }

    @Test
    void testValidateToken_Expired() {
        String tokenStr = "expired-token";
        AuthToken mockToken = new AuthToken(UUID.randomUUID(), tokenStr);
        mockToken.setExpiresAt(LocalDateTime.now().minusHours(1)); // Sudah expired

        when(authTokenRepository.findByToken(tokenStr)).thenReturn(Optional.of(mockToken));

        AuthToken result = authTokenService.validateToken(tokenStr);
        assertNull(result, "Token expired harus return null");
    }
}