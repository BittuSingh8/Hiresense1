package com.hiresense.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.hiresense.entity.User;
import com.hiresense.repository.UserRepository;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin
public class AdminController {

    @Autowired
    private UserRepository userRepository;

    // 🔥 BLOCK RECRUITER
    @PutMapping("/block")
    public String blockRecruiter(@RequestParam String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found ❌"));

        // 🔥 Only recruiter block allowed
        if (!user.getRole().equals("RECRUITER")) {
            return "Only recruiter can be blocked ❌";
        }

        // 🔥 Already blocked check
        if (!user.isActive()) {
            return "Recruiter already blocked ❌";
        }

        user.setActive(false);
        userRepository.save(user);

        return "Recruiter blocked successfully ❌";
    }

    // 🔥 UNBLOCK RECRUITER
    @PutMapping("/unblock")
    public String unblockRecruiter(@RequestParam String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found ❌"));

        // 🔥 Only recruiter unblock allowed
        if (!user.getRole().equals("RECRUITER")) {
            return "Only recruiter can be unblocked ❌";
        }

        // 🔥 Already active check
        if (user.isActive()) {
            return "Recruiter already active ✔";
        }

        user.setActive(true);
        userRepository.save(user);

        return "Recruiter unblocked successfully ✔";
    }
}