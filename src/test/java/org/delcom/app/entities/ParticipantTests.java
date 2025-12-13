package org.delcom.app.entities;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ParticipantTests {

    @Test
    void testParticipantEntity() {
        User user = new User();
        user.setName("Peserta 1");

        Event event = new Event();
        event.setTitle("Lomba Coding");

        Participant participant = new Participant(user, event);
        participant.setStatus("REGISTERED");

        assertEquals(user, participant.getUser());
        assertEquals(event, participant.getEvent());
        assertEquals("REGISTERED", participant.getStatus());
    }
}