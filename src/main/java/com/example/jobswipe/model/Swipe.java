package com.example.jobswipe.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "swipes")
public class Swipe {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long swipeId;

    private Long swiperId; // User who swipes
    private String role; // "employee" or "employer"
    private String targetType; // "job" or "user"
    private Long targetId;
    private String direction; // "LEFT" or "RIGHT"
    private LocalDateTime timestamp = LocalDateTime.now();
}
