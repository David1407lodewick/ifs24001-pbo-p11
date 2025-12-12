package org.delcom.app.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "documentations")
public class Documentation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @Column(name = "image_url", nullable = false)
    private String imageUrl; // Nama file foto

    @Column(columnDefinition = "TEXT")
    private String caption;

    public Documentation() {}

    public Documentation(Event event, String imageUrl, String caption) {
        this.event = event;
        this.imageUrl = imageUrl;
        this.caption = caption;
    }

    // Getters Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }
    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }
    public String getCaption() { return caption; }
    public void setCaption(String caption) { this.caption = caption; }
}