package com.hiresense.service;

import com.hiresense.entity.User;

public interface UserService {

    // 🔹 Register
    boolean register(User user);

    // 🔹 Login (🔥 return User instead of boolean)
    User login(User user);

    // 🔥 NEW: Update skills (Affinda integration)
    void updateSkills(Integer userId, String skills);
}