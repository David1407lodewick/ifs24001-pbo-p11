package org.delcom.app.controllers;

import org.delcom.app.entities.User;
import org.delcom.app.services.ParticipantService;
import org.delcom.app.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/participants")
public class ParticipantController {

    @Autowired
    private ParticipantService participantService;
    
    @Autowired
    private UserRepository userRepository;

    // POST /api/participants/join/{eventId}
    @PostMapping("/join/{eventId}")
    public ResponseEntity<?> joinEvent(@PathVariable Long eventId, 
                                       @RequestHeader("X-User-Id") UUID userId) {
        try {
            User user = userRepository.findById(userId)
                    .orElseThrow(() -> new RuntimeException("User not found"));
            
            participantService.registerUserToEvent(user, eventId);
            return ResponseEntity.ok("Berhasil mendaftar!");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}