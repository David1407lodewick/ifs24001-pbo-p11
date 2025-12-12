package org.delcom.app.dto;

import org.springframework.web.multipart.MultipartFile;

public class DocumentationForm {
    private Long eventId; // Foto ini untuk acara ID berapa?
    private String caption;
    private MultipartFile imageFile; // File fotonya

    // Getters and Setters
    public Long getEventId() { return eventId; }
    public void setEventId(Long eventId) { this.eventId = eventId; }
    
    public String getCaption() { return caption; }
    public void setCaption(String caption) { this.caption = caption; }
    
    public MultipartFile getImageFile() { return imageFile; }
    public void setImageFile(MultipartFile imageFile) { this.imageFile = imageFile; }
}