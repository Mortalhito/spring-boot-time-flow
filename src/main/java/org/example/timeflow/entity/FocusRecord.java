package org.example.timeflow.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;


import java.time.LocalDateTime;

@Entity
@Table(name = "focus_records")
@Data
public class FocusRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String date;  // 格式: 2025-12-23

    private String time;  // 格式: 14:30:05

    @Column(name = "focus_minutes")
    private Integer focusMinutes;

    private Boolean isSynced = false;


    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @CreationTimestamp
    private LocalDateTime createTime;
}