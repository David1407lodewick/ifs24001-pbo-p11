package org.delcom.app.dto;

import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class EventFormTest {

    @Test
    void testEventForm() {
        // 1. Setup Data Dummy
        EventForm form = new EventForm();
        form.setTitle("Seminar Tech");
        form.setDescription("Belajar Java Spring Boot");
        form.setCategory("Seminar");
        form.setQuota(100);
        form.setLocation("Aula Kampus");
        
        LocalDateTime now = LocalDateTime.now();
        form.setEventDate(now);

        // 2. Simulasi Upload File Gambar
        MultipartFile mockFile = new MockMultipartFile("poster", "test.jpg", "image/jpeg", "bytes".getBytes());
        form.setPosterFile(mockFile);

        // 3. Validasi Getter
        assertEquals("Seminar Tech", form.getTitle());
        assertEquals("Belajar Java Spring Boot", form.getDescription());
        assertEquals("Seminar", form.getCategory());
        assertEquals(100, form.getQuota());
        assertEquals("Aula Kampus", form.getLocation());
        assertEquals(now, form.getEventDate());
        assertNotNull(form.getPosterFile());
        assertEquals("test.jpg", form.getPosterFile().getOriginalFilename());
    }
}