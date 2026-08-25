package com.hiresense.service;

import java.util.List;
import com.hiresense.entity.JobApplication;

public interface JobApplicationService {

    // 🔹 Apply for job
    JobApplication apply(JobApplication app);

    // 🔥 Get all applications of a user
    List<JobApplication> getUserApplications(Integer userId);

    // 🔥 Get all applications for a job (recruiter view)
    List<JobApplication> getJobApplications(Integer jobId);
}