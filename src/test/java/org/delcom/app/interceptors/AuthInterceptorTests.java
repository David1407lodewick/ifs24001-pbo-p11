package org.delcom.app.interceptors;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.delcom.app.configs.AuthContext;
import org.delcom.app.entities.AuthToken;
import org.delcom.app.entities.User;
import org.delcom.app.repositories.UserRepository;
import org.delcom.app.services.AuthTokenService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthInterceptorTests {

    @Mock
    private AuthTokenService authTokenService;

    @Mock
    private UserRepository userRepository;

    @Mock
    private AuthContext authContext;

    @Mock
    private HttpServletRequest request;

    @Mock
    private HttpServletResponse response;

    @Mock
    private Object handler;

    @InjectMocks
    private AuthInterceptor authInterceptor;

    @Test
    void testPreHandle_WithValidToken() throws Exception {
        // 1. SETUP DATA
        String tokenString = "valid-token-123";
        UUID userId = UUID.randomUUID();
        
        AuthToken mockToken = new AuthToken(userId, tokenString);
        User mockUser = new User();
        mockUser.setId(userId);
        mockUser.setName("Test User");

        // 2. SIMULASI REQUEST & DATABASE
        // Pura-pura request membawa header Authorization
        when(request.getHeader("Authorization")).thenReturn("Bearer " + tokenString);
        
        // Pura-pura service memvalidasi token sukses
        when(authTokenService.validateToken(tokenString)).thenReturn(mockToken);
        
        // Pura-pura database menemukan user
        when(userRepository.findById(userId)).thenReturn(Optional.of(mockUser));

        // 3. JALANKAN INTERCEPTOR
        boolean result = authInterceptor.preHandle(request, response, handler);

        // 4. VERIFIKASI
        assertTrue(result); // Request harus diteruskan (return true)
        
        // Pastikan User diset ke AuthContext
        verify(authContext, times(1)).setCurrentUser(mockUser);
    }

    @Test
    void testPreHandle_WithInvalidToken() throws Exception {
        // 1. SETUP: Token Ngawur
        String tokenString = "invalid-token";

        // 2. SIMULASI
        when(request.getHeader("Authorization")).thenReturn("Bearer " + tokenString);
        
        // Service bilang token null (tidak valid)
        when(authTokenService.validateToken(tokenString)).thenReturn(null);

        // 3. JALANKAN
        boolean result = authInterceptor.preHandle(request, response, handler);

        // 4. VERIFIKASI
        assertTrue(result); // Tetap true (karena security level controller yang nolak nanti)
        
        // Pastikan AuthContext TIDAK diisi
        verify(authContext, never()).setCurrentUser(any());
        // Database user tidak boleh dipanggil
        verify(userRepository, never()).findById(any());
    }

    @Test
    void testPreHandle_NoToken() throws Exception {
        // 1. SETUP: Tidak ada header
        when(request.getHeader("Authorization")).thenReturn(null);

        // 2. JALANKAN
        boolean result = authInterceptor.preHandle(request, response, handler);

        // 3. VERIFIKASI
        assertTrue(result);
        verify(authContext, never()).setCurrentUser(any());
    }
}