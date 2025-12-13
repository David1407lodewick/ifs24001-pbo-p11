package org.delcom.app.services;

import org.delcom.app.dto.EventForm;
import org.delcom.app.entities.Event;
import org.delcom.app.entities.User;
import org.delcom.app.repositories.EventRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockMultipartFile;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class EventServiceTest {

    @Mock
    private EventRepository eventRepository;

    @Mock
    private FileStorageService fileStorageService;

    @InjectMocks
    private EventService eventService;

    @Test
    void testCreateEvent() {
        // Setup Form
        EventForm form = new EventForm();
        form.setTitle("Seminar AI");
        form.setEventDate(LocalDateTime.now().plusDays(5));
        form.setQuota(100);

        // Simulasi File Upload
        MockMultipartFile file = new MockMultipartFile("poster", "test.jpg", "image/jpeg", "content".getBytes());
        form.setPosterFile(file);

        User creator = new User();
        creator.setName("Admin");

        // Mocking behavior
        when(fileStorageService.storeFile(file)).thenReturn("uuid-test.jpg");
        when(eventRepository.save(any(Event.class))).thenAnswer(i -> {
            Event e = i.getArgument(0);
            e.setId(1L);
            return e;
        });

        // Action
        Event result = eventService.createEvent(form, creator);

        // Assert
        assertNotNull(result);
        assertEquals("Seminar AI", result.getTitle());
        assertEquals("uuid-test.jpg", result.getPosterUrl()); // Pastikan URL gambar tersimpan
        assertEquals(creator, result.getCreatedBy());
    }
}