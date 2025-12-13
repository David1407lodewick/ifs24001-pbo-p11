package org.delcom.app.entities;

import org.junit.jupiter.api.Test;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

class UserTests {

    @Test
    void testUserCreation() {
        // PERBAIKAN: Gunakan Constructor Kosong + Setter
        // Agar tidak error mencari constructor yang tidak ada
        User user = new User();
        user.setId(UUID.randomUUID());
        user.setName("Budi");
        user.setEmail("budi@kampus.ac.id");
        user.setPassword("password123");
        user.setRole(Role.MAHASISWA);

        assertNotNull(user.getId());
        assertEquals("Budi", user.getName());
        assertEquals("budi@kampus.ac.id", user.getEmail());
        assertEquals(Role.MAHASISWA, user.getRole());
    }

    @Test
    void testSetUserRole() {
        // PERBAIKAN: Gunakan Setter juga di sini
        User user = new User();
        user.setName("Panitia");
        user.setEmail("panit@kampus.ac.id");
        user.setPassword("pass");
        
        // Set Role
        user.setRole(Role.PANITIA);
        
        assertEquals(Role.PANITIA, user.getRole());
        assertEquals("Panitia", user.getName());
    }
}