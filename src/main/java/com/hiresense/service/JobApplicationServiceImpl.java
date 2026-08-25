package com.hiresense.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hiresense.entity.JobApplication;
import com.hiresense.repository.JobApplicationRepository;

@Service
public class JobApplicationServiceImpl implements JobApplicationService {

    @Autowired
    private JobApplicationRepository repo;

    // 🔹 APPLY JOB
    @Override
    public JobApplication apply(JobApplication app) {

        // 🔥 Null safety
        if (app.getUser() == null || app.getJob() == null) {
            throw new RuntimeException("Invalid application data");
        }

        Integer userId = app.getUser().getId();
        Integer jobId = app.getJob().getId();

        // 🔥 Duplicate check
        Optional<JobApplication> existing =
                repo.findByUser_IdAndJob_Id(userId, jobId);

        if (existing.isPresent()) {
            throw new RuntimeException("Already applied for this job ❌");
        }

        return repo.save(app);
    }

    // 🔥 USER: Get all applied jobs
    @Override
    public List<JobApplication> getUserApplications(Integer userId) {

        if (userId == null) {
            throw new RuntimeException("User ID cannot be null");
        }

        return repo.findByUser_Id(userId);
    }

    // 🔥 RECRUITER: Get applicants for a job
    @Override
    public List<JobApplication> getJobApplications(Integer jobId) {

        if (jobId == null) {
            throw new RuntimeException("Job ID cannot be null");
        }

        return repo.findByJob_Id(jobId);
    }
}