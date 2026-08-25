package com.hiresense.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hiresense.entity.*;
import com.hiresense.repository.*;
import com.hiresense.service.JobApplicationService;

@RestController
@RequestMapping("/api/apply")
@CrossOrigin
public class JobApplicationController {

    @Autowired
    private JobApplicationService service;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private JobRepository jobRepository;

    // 🔥 APPLY JOB
    @PostMapping
    public JobApplication applyJob(
            @RequestParam String email,
            @RequestParam Integer jobId,
            @RequestBody JobApplication app) {

        // 🔥 user fetch
        User user = userRepository.findByEmail(email).get();

        // 🔥 ROLE CHECK
        if (!user.getRole().equals("USER")) {
            throw new RuntimeException("Only users can apply");
        }

        // 🔥 job fetch
        Job job = jobRepository.findById(jobId).get();

        // 🔥 set relations
        app.setUser(user);
        app.setJob(job);

        return service.apply(app);
    }
}