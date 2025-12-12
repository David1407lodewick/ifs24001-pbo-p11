package org.delcom.app.controllers;

import org.delcom.app.dto.DocumentationForm;
import org.delcom.app.entities.Documentation;
import org.delcom.app.services.DocumentationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/docs")
public class DocumentationController {

    @Autowired
    private DocumentationService docService;

    // GET /api/docs/event/{eventId} (Lihat foto acara tertentu)
    @GetMapping("/event/{eventId}")
    public List<Documentation> getDocsByEvent(@PathVariable Long eventId) {
        return docService.getByEvent(eventId);
    }

    // POST /api/docs (Upload foto)
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> uploadDoc(@ModelAttribute DocumentationForm form) {
        Documentation doc = docService.uploadDocumentation(form);
        return ResponseEntity.ok(doc);
    }
}