package com.hiresense.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.hiresense.entity.User;
import com.hiresense.service.UserService;

import jakarta.servlet.http.HttpSession;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/resume")
public class ResumeController {

    @Autowired
    private UserService userService;

    // 🔹 ================= UPLOAD + PARSE =================
    @PostMapping("/upload")
    public String uploadResume(@RequestParam("file") MultipartFile file,
                               HttpSession session,
                               Model model) {

        try {

            // 🔐 Check login
            User user = (User) session.getAttribute("user");
            if (user == null) {
                return "redirect:/login";
            }

            // 🔥 TODO: Replace with Affinda parsing
            String skills = "Java, Spring Boot, HTML, CSS";

            // convert to list
            List<String> skillsList = Arrays.asList(skills.split(", "));

            // 🔥 Save in DB
            userService.updateSkills(user.getId(), skills);

            // 🔥 Update session
            user.setSkills(skills);
            session.setAttribute("user", user);

            // 🔥 Send data to JSP
            model.addAttribute("personalDetails",
                    user.getName() + " | " + user.getEmail());

            model.addAttribute("skillsList", skillsList);
            model.addAttribute("summary", "Auto generated summary from resume");
            model.addAttribute("education", "Detected education details");
            model.addAttribute("workExperience", "Detected work experience");

            return "resume-details";

        } catch (Exception e) {
            e.printStackTrace();
            model.addAttribute("error", "Error processing resume");
            return "resume-details";
        }
    }

    // 🔹 ================= VIEW PAGE =================
    @GetMapping("/details")
    public String showResume(Model model, HttpSession session) {

        User user = (User) session.getAttribute("user");

        if (user == null) {
            return "redirect:/login";
        }

        // 🔥 Fetch from DB (skills)
        String skills = user.getSkills();

        List<String> skillsList = skills != null
                ? Arrays.asList(skills.split(", "))
                : null;

        model.addAttribute("personalDetails",
                user.getName() + " | " + user.getEmail());

        model.addAttribute("skillsList", skillsList);
        model.addAttribute("summary", "Stored summary");
        model.addAttribute("education", "Stored education");
        model.addAttribute("workExperience", "Stored work experience");

        return "resume-details";
    }
}