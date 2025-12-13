package org.delcom.app.entities;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

public class EventTests {

    @Test
    void testEventEntity() {
        Event event = new Event();
        event.setTitle("Seminar Java");
        event.setCategory("Seminar");
        event.setQuota(100);
        event.setEventDate(LocalDateTime.now().plusDays(7));

        assertEquals("Seminar Java", event.getTitle());
        assertEquals("Seminar", event.getCategory());
        assertEquals(100, event.getQuota());
        assertNotNull(event.getEventDate());
    }
}