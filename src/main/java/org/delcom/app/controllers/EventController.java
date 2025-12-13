package org.delcom.app.controllers;

import org.delcom.app.configs.AuthContext;
import org.delcom.app.dto.EventForm;
import org.delcom.app.entities.Event;
import org.delcom.app.entities.User;
import org.delcom.app.services.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/events")
public class EventController {

    @Autowired
    private EventService eventService;

    @Autowired
    private AuthContext authContext; // Gunakan ini untuk ambil User yang login

    @GetMapping
    public List<Event> getAllEvents() {
        return eventService.getAllEvents();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Event> getEventById(@PathVariable Long id) {
        return ResponseEntity.ok(eventService.getEventById(id));
    }

    // UPDATE PENTING DI SINI:
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> createEvent(@ModelAttribute EventForm form) {
        try {
            // 1. Ambil User dari AuthContext (Hasil cek token)
            User currentUser = authContext.getCurrentUser();
            
            if (currentUser == null) {
                return ResponseEntity.status(401).body(Map.of("error", "User tidak terautentikasi / Token expired"));
            }

            // 2. Buat Event
            Event event = eventService.createEvent(form, currentUser);
            return ResponseEntity.ok(event);
            
        } catch (Exception e) {
            e.printStackTrace(); // Agar error muncul di Console Server (IntelliJ/VSCode)
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
        return ResponseEntity.ok(Map.of("message", "Event deleted"));
    }
}