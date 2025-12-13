package org.delcom.app.entities;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DocumentationTests {

    @Test
    void testDocumentationEntity() {
        Event event = new Event();
        event.setTitle("Acara Seru");

        Documentation doc = new Documentation(event, "foto1.jpg", "Keseruan acara");

        assertEquals("foto1.jpg", doc.getImageUrl());
        assertEquals("Keseruan acara", doc.getCaption());
        assertEquals(event, doc.getEvent());
    }
}