package org.delcom.app.services;

import org.delcom.app.entities.Event;
import org.delcom.app.entities.Participant;
import org.delcom.app.entities.User;
import org.delcom.app.repositories.EventRepository;
import org.delcom.app.repositories.ParticipantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ParticipantService {

    @Autowired
    private ParticipantRepository participantRepository;
    
    @Autowired
    private EventRepository eventRepository;

    public void registerUserToEvent(User user, Long eventId) {
        // 1. Cek apakah acara ada
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Acara tidak ditemukan"));

        // 2. Cek apakah sudah daftar sebelumnya
        if (participantRepository.existsByUserIdAndEventId(user.getId(), eventId)) {
            throw new RuntimeException("Anda sudah terdaftar di acara ini!");
        }

        // 3. Cek Kuota
        long currentParticipants = participantRepository.countByEventId(eventId);
        if (currentParticipants >= event.getQuota()) {
            throw new RuntimeException("Kuota acara penuh!");
        }

        // 4. Simpan
        Participant participant = new Participant(user, event);
        participantRepository.save(participant);
    }
}