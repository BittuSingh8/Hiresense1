package com.hiresense.service;

import com.hiresense.entity.Job;
import com.hiresense.repository.JobRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class JobServiceImpl implements JobService {

    @Autowired
    private JobRepository jobRepository;

    @Override
    public Job createJob(Job job) {
        return jobRepository.save(job);
    }

    @Override
    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }

    // 🔥 MATCH CALCULATION (SAFE + OPTIMIZED)
    public int calculateMatch(String userSkills, String jobSkills) {

        if (userSkills == null || jobSkills == null) return 0;

        Set<String> userSet = new HashSet<>();
        Set<String> jobSet = new HashSet<>();

        for (String u : userSkills.toLowerCase().split(",")) {
            if (!u.trim().isEmpty()) {
                userSet.add(u.trim());
            }
        }

        for (String j : jobSkills.toLowerCase().split(",")) {
            if (!j.trim().isEmpty()) {
                jobSet.add(j.trim());
            }
        }

        if (jobSet.isEmpty()) return 0;

        int matchCount = 0;

        for (String skill : userSet) {
            if (jobSet.contains(skill)) {
                matchCount++;
            }
        }

        return (matchCount * 100) / jobSet.size();
    }

    // 🔥 FINAL MATCHING WITH SORTING + SCORE
    @Override
    public List<Job> getMatchingJobs(String userSkills) {

        List<Job> jobs = jobRepository.findByRecruiter_ActiveTrue();

        // 🔥 Store job + score
        List<Map.Entry<Job, Integer>> scoredJobs = new ArrayList<>();

        for (Job job : jobs) {

            String jobSkills = job.getRequiredSkills();

            if (jobSkills == null || jobSkills.isEmpty()) continue;

            int match = calculateMatch(userSkills, jobSkills);

            if (match >= 40) { // 🔥 flexible threshold
                scoredJobs.add(new AbstractMap.SimpleEntry<>(job, match));
            }
        }

        // 🔥 Sort by match descending
        scoredJobs.sort((a, b) -> b.getValue() - a.getValue());

        // 🔥 Extract sorted jobs
        List<Job> matchedJobs = new ArrayList<>();

        for (Map.Entry<Job, Integer> entry : scoredJobs) {

            Job job = entry.getKey();

            // 🔥 OPTIONAL: attach match score (if field exists)
            // job.setMatchScore(entry.getValue());

            matchedJobs.add(job);
        }

        return matchedJobs;
    }
}