package org.delcom.app.dto;

import org.delcom.app.entities.Role;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RegisterFormTests {

    @Test
    void testRegisterForm_SetterGetterWorks() {
        RegisterForm form = new RegisterForm();
        form.setName("Maba 2024");
        form.setEmail("maba@kampus.ac.id");
        form.setPassword("rahasia");
        form.setRole(Role.MAHASISWA);

        assertNotNull(form);
        assertEquals("Maba 2024", form.getName());
        assertEquals("maba@kampus.ac.id", form.getEmail());
        assertEquals("rahasia", form.getPassword());
        assertEquals(Role.MAHASISWA, form.getRole());
    }
}
