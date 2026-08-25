package com.hiresense.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hiresense.entity.Job;
import com.hiresense.entity.User;
import com.hiresense.repository.UserRepository;
import com.hiresense.service.JobService;

import java.util.*;

@RestController
@RequestMapping("/api/jobs")
@CrossOrigin
public class JobController {

    @Autowired
    private JobService jobService;

    @Autowired
    private UserRepository userRepository;

    // 🔥 CREATE JOB
    @PostMapping("/create")
    public String createJob(
            @RequestParam String email,
            @RequestBody Job job) {

        User recruiter = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 🔥 VALIDATION (same as before)
        if (job.getRequiredSkills() == null || job.getRequiredSkills().isEmpty()) {
            throw new RuntimeException("Job skills are required");
        }

        // 🔥 NEW LOGIC: recruiter skills merge (duplicate safe)
        String newSkills = job.getRequiredSkills().toLowerCase();

        Set<String> skillSet = new HashSet<>();

        // existing recruiter skills
        if (recruiter.getSkills() != null) {
            for (String s : recruiter.getSkills().toLowerCase().split(",")) {
                skillSet.add(s.trim());
            }
        }

        // new job skills
        for (String s : newSkills.split(",")) {
            skillSet.add(s.trim());
        }

        // convert back to string
        String updatedSkills = String.join(",", skillSet);

        recruiter.setSkills(updatedSkills);
        userRepository.save(recruiter);

        // 🔥 original flow (unchanged)
        job.setRecruiter(recruiter);
        jobService.createJob(job);

        return "Job Saved Successfully ✅";
    }

    // 🔥 GET ALL JOBS
    @GetMapping("/all")
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }

    // 🔥 MATCHING JOBS
    @GetMapping("/match")
    public List<Job> getMatchingJobs(@RequestParam String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        String skills = user.getSkills();

        if (skills == null || skills.isEmpty()) {
            throw new RuntimeException("User skills not found");
        }

        return jobService.getMatchingJobs(skills);
    }
}