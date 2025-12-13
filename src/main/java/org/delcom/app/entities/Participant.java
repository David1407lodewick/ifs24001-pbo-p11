package org.delcom.app.entities;

import java.time.LocalDateTime;
import jakarta.persistence.*;

@Entity
@Table(name = "participants", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"user_id", "event_id"}) // Satu user hanya boleh daftar 1x per acara
})
public class Participant {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @Column(name = "registered_at", nullable = false)
    private LocalDateTime registeredAt;

    private String status; // REGISTERED, CANCELED, ATTENDED

    public Participant() {}

    public Participant(User user, Event event) {
        this.user = user;
        this.event = event;
        this.status = "REGISTERED";
    }

    // Getters Setters
    public Long getId() { return id; }
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    public Event getEvent() { return event; }
    public void setEvent(Event event) { this.event = event; }
    public LocalDateTime getRegisteredAt() { return registeredAt; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    @PrePersist
    protected void onCreate() { registeredAt = LocalDateTime.now(); }
}