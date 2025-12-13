package org.delcom.app.dto;

import org.springframework.web.multipart.MultipartFile;
import java.time.LocalDateTime;
import org.springframework.format.annotation.DateTimeFormat;

public class EventForm {
    private String title;
    private String description;
    
    // Anotasi ini WAJIB agar sinkron dengan input HTML <input type="datetime-local">
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) 
    private LocalDateTime eventDate;
    
    private String location;
    private String category;
    private Integer quota;
    
    private MultipartFile posterFile; 

    // Getters and Setters (Pastikan Generate Getter Setter Lengkap!)
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public LocalDateTime getEventDate() { return eventDate; }
    public void setEventDate(LocalDateTime eventDate) { this.eventDate = eventDate; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public Integer getQuota() { return quota; }
    public void setQuota(Integer quota) { this.quota = quota; }
    
    public MultipartFile getPosterFile() { return posterFile; }
    public void setPosterFile(MultipartFile posterFile) { this.posterFile = posterFile; }
}