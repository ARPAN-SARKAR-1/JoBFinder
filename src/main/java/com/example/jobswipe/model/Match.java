package com.example.jobswipe.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "matches")
public class Match {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long matchId;

    private Long employeeId;
    private Long employerId;
    private Long jobId;
    private LocalDateTime timestamp = LocalDateTime.now();
}
