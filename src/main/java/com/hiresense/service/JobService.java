package com.hiresense.service;

import com.hiresense.entity.Job;
import java.util.List;

public interface JobService {

    Job createJob(Job job);

    List<Job> getAllJobs();

    List<Job> getMatchingJobs(String skills);
}