
package com.hiresense.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.hiresense.entity.User;
import com.hiresense.repository.UserRepository;
import com.hiresense.service.UserService;

import jakarta.servlet.http.HttpSession;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepo;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register";
    }

    @PostMapping("/login")
    public String login(@RequestParam String email,
                        @RequestParam String password,
                        HttpSession session) {

        User user = new User();
        user.setEmail(email);
        user.setPassword(password);

        User loggedUser = userService.login(user);

        if (loggedUser == null) {
            return "redirect:/login?error=1";
        }

        session.setAttribute("userId", loggedUser.getId());
        session.setAttribute("userRole", loggedUser.getRole());
        session.setAttribute("userName", loggedUser.getName());
        session.setAttribute("user", loggedUser);

        String role = loggedUser.getRole();

        if ("ADMIN".equalsIgnoreCase(role)) {
            return "redirect:/adminPanel";
        } else if ("RECRUITER".equalsIgnoreCase(role)) {
            return "redirect:/employer/dashboard";
        } else if ("USER".equalsIgnoreCase(role)) {
            return "redirect:/jobs";
        }

        return "redirect:/login?roleerror=1";
    }

    @PostMapping("/register")
    public String register(User user) {

        if (userRepo.findByEmail(user.getEmail()).isPresent()) {
            return "redirect:/register?duplicate=1";
        }

        if (user.getRole() == null || user.getRole().trim().isEmpty()) {
            user.setRole("USER");
        }

        userService.register(user);

        return "redirect:/login?registered=1";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/adminPanel")
    public String adminPanel() {
        return "adminPanel";
    }

    @GetMapping("/jobs")
    public String jobsPage() {
        return "userDashboard";
    }

    @GetMapping("/employer/dashboard")
    public String employerDashboard() {
        return "employerDashboard";
    
}}
