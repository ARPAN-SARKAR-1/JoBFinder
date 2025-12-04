package com.example.jobswipe.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "jobs")
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long jobId;

    private Long employerId;
    private String title;
    private String description;
    private String skillsRequired;
    private String salary;
    private String location;
}
