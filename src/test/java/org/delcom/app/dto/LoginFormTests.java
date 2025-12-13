package org.delcom.app.dto;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LoginFormTests {

    @Test
    void testLoginForm_SetterGetterWorks() {
        LoginForm form = new LoginForm();
        form.setEmail("admin@kampus.ac.id");
        form.setPassword("admin123");

        assertNotNull(form);
        assertEquals("admin@kampus.ac.id", form.getEmail());
        assertEquals("admin123", form.getPassword());
    }
}
