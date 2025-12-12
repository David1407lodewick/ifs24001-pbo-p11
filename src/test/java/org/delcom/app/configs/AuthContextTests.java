package org.delcom.app.configs;

import org.delcom.app.entities.Role;
import org.delcom.app.entities.User;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AuthContextTests {

    @Test
    void testSetAndGetCurrentUser() {
        // 1. Siapkan User Dummy
        User user = new User();
        user.setName("Budi");
        user.setEmail("budi@kampus.ac.id");
        user.setRole(Role.MAHASISWA);

        // 2. Simpan ke Context
        AuthContext context = new AuthContext();
        context.setCurrentUser(user);

        // 3. Cek apakah tersimpan
        assertTrue(context.isAuthenticated());
        assertNotNull(context.getCurrentUser());
        assertEquals("Budi", context.getCurrentUser().getName());
        assertEquals(Role.MAHASISWA, context.getCurrentUser().getRole());
    }

    @Test
    void testUnauthenticated() {
        AuthContext context = new AuthContext();
        // Belum set user
        assertFalse(context.isAuthenticated());
        assertNull(context.getCurrentUser());
    }
}