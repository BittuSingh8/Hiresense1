package com.hiresense.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.hiresense.entity.JobApplication;

public interface JobApplicationRepository extends JpaRepository<JobApplication, Integer> {

    Optional<JobApplication> findByUser_IdAndJob_Id(Integer userId, Integer jobId);

    List<JobApplication> findByUser_Id(Integer userId);

    List<JobApplication> findByJob_Id(Integer jobId);
}