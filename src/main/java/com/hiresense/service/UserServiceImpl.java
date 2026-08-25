
package com.hiresense.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.hiresense.entity.User;
import com.hiresense.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private BCryptPasswordEncoder passwordEncoder;

    // ================= REGISTER =================
    @Override
    public boolean register(User user) {

        // Duplicate email check
        if (userRepository.findByEmail(user.getEmail()).isPresent()) {
            throw new RuntimeException("User already exists");
        }

        // Role validation
        String role = user.getRole();

        if (role == null || role.trim().isEmpty()) {
            role = "USER";
        } else {
            role = role.trim().toUpperCase();
        }

        if (!role.equals("USER")
                && !role.equals("RECRUITER")
                && !role.equals("ADMIN")) {
            throw new RuntimeException("Invalid role");
        }

        user.setRole(role);

        // Encrypt password
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepository.save(user);

        System.out.println("User registered successfully: " + user.getEmail());

        return true;
    }

    // ================= LOGIN =================
    @Override
    public User login(User user) {

        Optional<User> dbUser = userRepository.findByEmail(user.getEmail());

        if (dbUser.isPresent()) {

            User existingUser = dbUser.get();

            // Password check
            if (passwordEncoder.matches(
                    user.getPassword(),
                    existingUser.getPassword())) {

                // Blocked user check
                if (!existingUser.isActive()) {
                    throw new RuntimeException("User is blocked by admin");
                }

                System.out.println("Login successful: "
                        + existingUser.getEmail());

                System.out.println("Role: "
                        + existingUser.getRole());

                return existingUser;
            }
        }

        return null;
    }

    // ================= UPDATE SKILLS =================
    @Override
    public void updateSkills(Integer userId, String skills) {

        Optional<User> optionalUser =
                userRepository.findById(userId);

        if (optionalUser.isPresent()) {

            User user = optionalUser.get();

            user.setSkills(skills);

            userRepository.save(user);

            System.out.println(
                    "Skills updated successfully: "
                            + skills);

        } else {
            throw new RuntimeException("User not found");
        }
    }
}
