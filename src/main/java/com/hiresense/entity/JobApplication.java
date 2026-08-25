package com.hiresense.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
	    name = "job_applications",
	    uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "job_id"})
	)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class JobApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String resume;

    // 🔥 USER
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    // 🔥 JOB
    @ManyToOne
    @JoinColumn(name = "job_id")
    private Job job;
}