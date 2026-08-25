package com.hiresense.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hiresense.entity.Job;

public interface JobRepository extends JpaRepository<Job, Integer> {

    List<Job> findByRecruiter_ActiveTrue();

    // 🔥 Skill-based search
    List<Job> findByRequiredSkillsContainingIgnoreCase(String skill);
}