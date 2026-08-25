package com.hiresense.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.hiresense.entity.User;
import com.hiresense.repository.UserRepository;

import jakarta.servlet.http.HttpSession;

@Controller
public class ForgotPasswordController {

    @Autowired
    private UserRepository userRepo;

    // 🔥 OTP storage (email → otp)
    private Map<String, String> otpStorage = new HashMap<>();

    // 🔹 ================= FORGOT PASSWORD PAGE =================
    @GetMapping("/forgotPassword")
    public String forgotPage() {
        return "forgotPassword";
    }

    // 🔹 ================= SEND OTP =================
    @PostMapping("/forgot-password")
    public String sendOtp(@RequestParam String email, HttpSession session) {

        User user = userRepo.findByEmail(email).orElse(null);

        // ❌ Email not found
        if (user == null) {
            return "redirect:/forgotPassword?error=1";
        }

        // 🔥 Generate 6-digit OTP
        String otp = String.valueOf(new Random().nextInt(900000) + 100000);

        // 🔥 Store OTP
        otpStorage.put(email, otp);

        // 👉 Demo: console print (replace with email sending later)
        System.out.println("OTP for " + email + " = " + otp);

        // 🔥 Save email in session
        session.setAttribute("email", email);

        return "redirect:/otp";
    }

    // 🔹 ================= OTP PAGE =================
    @GetMapping("/otp")
    public String otpPage(HttpSession session) {

        // 🔐 Security check
        if (session.getAttribute("email") == null) {
            return "redirect:/forgotPassword";
        }

        return "otp";
    }

    // 🔹 ================= VERIFY OTP =================
    @PostMapping("/verify-otp")
    public String verifyOtp(@RequestParam String otp, HttpSession session) {

        String email = (String) session.getAttribute("email");

        // ❌ Invalid session or OTP mismatch
        if (email == null || !otp.equals(otpStorage.get(email))) {
            return "redirect:/otp?error=1";
        }

        return "redirect:/resetPassword";
    }

    // 🔹 ================= RESET PASSWORD PAGE =================
    @GetMapping("/resetPassword")
    public String resetPage(HttpSession session) {

        // 🔐 Security check
        if (session.getAttribute("email") == null) {
            return "redirect:/forgotPassword";
        }

        return "resetPassword";
    }

    // 🔹 ================= SAVE NEW PASSWORD =================
    @PostMapping("/reset-password")
    public String resetPassword(@RequestParam String password,
                                HttpSession session) {

        String email = (String) session.getAttribute("email");

        // ❌ Session missing
        if (email == null) {
            return "redirect:/forgotPassword";
        }

        User user = userRepo.findByEmail(email).orElse(null);

        if (user != null) {
            user.setPassword(password); // 🔥 (next step: hash password)
            userRepo.save(user);
        }

        // 🔥 Cleanup
        otpStorage.remove(email);
        session.invalidate();

        return "redirect:/login?reset=1";
    }
}