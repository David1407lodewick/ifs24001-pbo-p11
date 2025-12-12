package org.delcom.app.services;

import org.delcom.app.dto.EventForm;
import org.delcom.app.entities.Event;
import org.delcom.app.entities.User;
import org.delcom.app.repositories.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    @Autowired
    private EventRepository eventRepository;

    @Autowired
    private FileStorageService fileStorageService;

    // Tambah Acara Baru
    public Event createEvent(EventForm form, User creator) {
        Event event = new Event();
        event.setTitle(form.getTitle());
        event.setDescription(form.getDescription());
        event.setEventDate(form.getEventDate());
        event.setLocation(form.getLocation());
        event.setCategory(form.getCategory());
        event.setQuota(form.getQuota());
        event.setCreatedBy(creator); // Siapa admin yang buat

        // Upload Gambar jika ada
        if (form.getPosterFile() != null && !form.getPosterFile().isEmpty()) {
            String fileName = fileStorageService.storeFile(form.getPosterFile());
            event.setPosterUrl(fileName);
        }

        return eventRepository.save(event);
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }
    
    public Event getEventById(Long id) {
        return eventRepository.findById(id).orElseThrow(() -> new RuntimeException("Event not found"));
    }

    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }
}