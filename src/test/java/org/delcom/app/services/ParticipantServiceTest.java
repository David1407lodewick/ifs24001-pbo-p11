package org.delcom.app.services;

import org.delcom.app.entities.Event;
import org.delcom.app.entities.Participant;
import org.delcom.app.entities.User;
import org.delcom.app.repositories.EventRepository;
import org.delcom.app.repositories.ParticipantRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ParticipantServiceTest {

    @Mock
    private ParticipantRepository participantRepository;

    @Mock
    private EventRepository eventRepository;

    @InjectMocks
    private ParticipantService participantService;

    @Test
    void testRegisterUserToEvent_Success() {
        Long eventId = 1L;
        User user = new User();
        user.setId(UUID.randomUUID());

        Event event = new Event();
        event.setId(eventId);
        event.setQuota(100);

        // Mocking
        when(eventRepository.findById(eventId)).thenReturn(Optional.of(event));
        when(participantRepository.existsByUserIdAndEventId(user.getId(), eventId)).thenReturn(false);
        when(participantRepository.countByEventId(eventId)).thenReturn(50L); // Kuota masih ada (50/100)

        // Action
        participantService.registerUserToEvent(user, eventId);

        // Assert: Pastikan save dipanggil 1x
        verify(participantRepository, times(1)).save(any(Participant.class));
    }

    @Test
    void testRegisterUserToEvent_FullQuota() {
        Long eventId = 1L;
        User user = new User();
        user.setId(UUID.randomUUID());

        Event event = new Event();
        event.setId(eventId);
        event.setQuota(100);

        // Mocking: Kuota penuh (100/100)
        when(eventRepository.findById(eventId)).thenReturn(Optional.of(event));
        when(participantRepository.existsByUserIdAndEventId(user.getId(), eventId)).thenReturn(false);
        when(participantRepository.countByEventId(eventId)).thenReturn(100L); 

        // Assert: Harus throw error
        assertThrows(RuntimeException.class, () -> {
            participantService.registerUserToEvent(user, eventId);
        });
        
        // Save TIDAK boleh dipanggil
        verify(participantRepository, never()).save(any());
    }
}