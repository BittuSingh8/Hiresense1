package com.hiresense.entity;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "jobs")

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // 🔹 Job Title
    @NotBlank(message = "Title is required")
    private String title;

    // 🔹 Company Name
    @NotBlank(message = "Company is required")
    private String company;

    // 🔹 Location
    @NotBlank(message = "Location is required")
    private String location;

    // 🔹 Required Skills (comma separated)
    @Column(columnDefinition = "TEXT")
    @Size(max = 2000)
    private String requiredSkills;

    // 🔹 Job Description
    @Column(columnDefinition = "TEXT")
    private String description;

    // 🔹 Salary / Package
    private String salary;

    // 🔹 Posted Date
    private LocalDateTime postedDate;

    // 🔥 Auto set date before insert
    @PrePersist
    public void prePersist() {
        this.postedDate = LocalDateTime.now();
    }

    // 🔹 Recruiter (User who posted job)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "recruiter_id", nullable = false)
    @JsonIgnore
    private User recruiter;
}