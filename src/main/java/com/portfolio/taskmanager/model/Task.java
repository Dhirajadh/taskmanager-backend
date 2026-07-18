package com.portfolio.taskmanager.model;
 
import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;
 
@Entity
@Table(name = "tasks")
@Data
public class Task {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @Column(nullable = false)
    private String title;
 
    private String description;
 
    @Column(nullable = false)
    private String priority = "MEDIUM";
 
    @Column(nullable = false)
    private String status = "PENDING";
 
    private LocalDate dueDate;
 
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;
 
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}