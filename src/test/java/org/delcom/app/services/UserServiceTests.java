package org.delcom.app.services;

import org.delcom.app.dto.LoginForm;
import org.delcom.app.dto.RegisterForm;
import org.delcom.app.entities.Role;
import org.delcom.app.entities.User;
import org.delcom.app.repositories.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTests {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    // ============================
    //       REGISTER TEST
    // ============================
    @Test
    void testRegister_Success() {
        // Setup Form
        RegisterForm form = new RegisterForm();
        form.setName("User Baru");
        form.setEmail("baru@test.com");
        form.setPassword("plainpass");
        form.setRole(Role.MAHASISWA);

        // Mocking
        when(userRepository.existsByEmail(form.getEmail())).thenReturn(false);

        // PasswordEncoder.encode menghasilkan hash yang kita kontrol
        when(passwordEncoder.encode("plainpass")).thenReturn("hashed_secret_pass");

        when(userRepository.save(any(User.class))).thenAnswer(invocation -> {
            User savedUser = invocation.getArgument(0);
            savedUser.setId(java.util.UUID.randomUUID());
            return savedUser;
        });

        // Action
        User result = userService.register(form);

        // Assert
        assertNotNull(result);
        assertEquals(Role.MAHASISWA, result.getRole());
        assertEquals("baru@test.com", result.getEmail());

        // ⛔ Jangan assertEquals hash BCM langsung → gunakan matches()
        when(passwordEncoder.matches("plainpass", "hashed_secret_pass"))
                .thenReturn(true);

        assertTrue(passwordEncoder.matches("plainpass", result.getPassword()));
    }

    // ============================
    //         LOGIN TEST
    // ============================
    @Test
    void testLogin_Success() {
        LoginForm form = new LoginForm();
        form.setEmail("admin@test.com");
        form.setPassword("admin123");

        User mockUser = new User();
        mockUser.setEmail("admin@test.com");
        mockUser.setPassword("hashed_admin123");

        when(userRepository.findByEmail(form.getEmail()))
                .thenReturn(Optional.of(mockUser));

        when(passwordEncoder.matches("admin123", "hashed_admin123"))
                .thenReturn(true);

        User result = userService.login(form);

        assertNotNull(result);
        assertEquals("admin@test.com", result.getEmail());
    }
}
