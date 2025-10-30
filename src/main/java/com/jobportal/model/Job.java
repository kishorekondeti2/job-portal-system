package com.jobportal.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Job {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @NotBlank(message = "Job title is required")
    @Column(nullable = false)
    private String title;
    
    @NotBlank(message = "Job description is required")
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @NotBlank(message = "Company name is required")
    private String companyName;
    
    @NotBlank(message = "Location is required")
    private String location;
    
    @NotNull(message = "Salary is required")
    private Double salary;
    
    @NotBlank(message = "Job type is required")
    private String jobType; // Full-time, Part-time, Contract, Internship
    
    @NotBlank(message = "Experience level is required")
    private String experienceLevel; // Entry, Mid, Senior
    
    @Column(columnDefinition = "TEXT")
    private String requirements;
    
    private LocalDateTime postedDate;
    
    private LocalDateTime deadline;
    
    @Column(nullable = false)
    private String status = "ACTIVE"; // ACTIVE, CLOSED
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employer_id", nullable = false)
    private User employer;
    
    @OneToMany(mappedBy = "job", cascade = CascadeType.ALL)
    private Set<Application> applications = new HashSet<>();
    
    @PrePersist
    protected void onCreate() {
        postedDate = LocalDateTime.now();
    }
}
