package org.delcom.app.services;

import org.delcom.app.dto.DocumentationForm;
import org.delcom.app.entities.Documentation;
import org.delcom.app.entities.Event;
import org.delcom.app.repositories.DocumentationRepository;
import org.delcom.app.repositories.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DocumentationService {

    @Autowired
    private DocumentationRepository docRepository;
    
    @Autowired
    private EventRepository eventRepository;
    
    @Autowired
    private FileStorageService fileStorageService;

    public Documentation uploadDocumentation(DocumentationForm form) {
        Event event = eventRepository.findById(form.getEventId())
                .orElseThrow(() -> new RuntimeException("Event not found"));

        String fileName = fileStorageService.storeFile(form.getImageFile());

        Documentation doc = new Documentation(event, fileName, form.getCaption());
        return docRepository.save(doc);
    }

    public List<Documentation> getByEvent(Long eventId) {
        return docRepository.findByEventId(eventId);
    }
}