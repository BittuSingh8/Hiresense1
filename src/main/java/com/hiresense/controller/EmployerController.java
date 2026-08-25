package com.hiresense.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.hiresense.entity.Job;

@Controller
@RequestMapping("/employer")
public class EmployerController {

    // 🔹 ================= VIEW APPLICANTS =================
    @GetMapping("/applicants")
    public String applicants(@RequestParam int jobId,
                             @RequestParam(defaultValue = "applied") String status,
                             Model model) {

        // 🔥 Dummy Job (match entity fields only)
        Job job = new Job();
        job.setId(jobId);
        job.setTitle("Java Developer");
        job.setCompany("Infosys");
        job.setLocation("Bhopal");
        job.setSalary("4 LPA");
        job.setRequiredSkills("Java, Spring Boot");
        job.setDescription("Backend Developer role");

        // 🔥 Dummy Applicants (simple object)
        List<DummyApplication> applicants = new ArrayList<>();

        DummyApplication a1 = new DummyApplication();
        a1.setId(1);
        a1.setUserName("Bittu Singh");
        a1.setStatus("applied");
        a1.setScore(75);
        a1.setResumePath("resume1.pdf");
        a1.setAppliedAt("2026-04-25");

        applicants.add(a1);

        // 🔥 Model data
        model.addAttribute("job", job);
        model.addAttribute("applicants", applicants);
        model.addAttribute("selectedStatus", status);

        return "applicants";
    }

    // 🔹 ================= UPDATE STATUS =================
    @PostMapping("/update-status")
    public String updateStatus(@RequestParam int appId,
                               @RequestParam int jobId,
                               @RequestParam String status) {

        System.out.println("App " + appId + " → " + status);

        return "redirect:/employer/applicants?jobId=" + jobId;
    }

    // 🔹 ================= DOWNLOAD RESUME =================
    @GetMapping("/download-resume")
    public ResponseEntity<?> download(@RequestParam int appId) {

        return ResponseEntity.ok("Download resume for appId: " + appId);
    }

    // 🔥 Inner class (temporary)
    public static class DummyApplication {
        private int id;
        private String userName;
        private String status;
        private int score;
        private String resumePath;
        private String appliedAt;

        // getters & setters
        public int getId() { return id; }
        public void setId(int id) { this.id = id; }

        public String getUserName() { return userName; }
        public void setUserName(String userName) { this.userName = userName; }

        public String getStatus() { return status; }
        public void setStatus(String status) { this.status = status; }

        public int getScore() { return score; }
        public void setScore(int score) { this.score = score; }

        public String getResumePath() { return resumePath; }
        public void setResumePath(String resumePath) { this.resumePath = resumePath; }

        public String getAppliedAt() { return appliedAt; }
        public void setAppliedAt(String appliedAt) { this.appliedAt = appliedAt; }
    }
}