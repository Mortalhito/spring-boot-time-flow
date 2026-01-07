package org.example.timeflow.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "calendar_events")
@Data
public class CalendarEvent {
    @Id
    private String id;

    @Column(nullable = false)
    private String title;

    private String date;
    private String priority; // "high", "medium", "low"
    private String time;
    private String description;

    @Column(name = "reminder_enabled")
    private Boolean reminderEnabled = false;

    private String reminderTime;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @CreationTimestamp
    private LocalDateTime createTime;

    @UpdateTimestamp
    private LocalDateTime updateTime;

    @PrePersist
    public void prePersist() {
        if (this.id == null) {
            this.id = String.valueOf(System.currentTimeMillis());
        }
    }
}