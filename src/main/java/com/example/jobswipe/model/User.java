package com.example.jobswipe.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;
    private String role; // "employee" or "employer"
    private String bio;
    private String skills; // Stored as JSON string or comma-separated
    private String experience;
    private String profileImageUrl;
}
