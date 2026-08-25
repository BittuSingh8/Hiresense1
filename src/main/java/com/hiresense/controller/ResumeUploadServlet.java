package com.hiresense.controller;

import java.io.IOException;
import java.io.InputStream;

import com.hiresense.service.AffindaService;
import com.hiresense.service.UserService;
import com.hiresense.entity.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import org.json.JSONObject;
import org.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.context.support.SpringBeanAutowiringSupport;

@WebServlet("/uploadResume")
@MultipartConfig
public class ResumeUploadServlet extends HttpServlet {

    @Autowired
    private UserService userService;

    private AffindaService affindaService = new AffindaService();

    @Override
    public void init() throws ServletException {
        // 🔥 Important for Spring injection in Servlet
        SpringBeanAutowiringSupport.processInjectionBasedOnCurrentContext(this);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        try {
            // 1. File receive
            Part filePart = request.getPart("resume");
            InputStream fileContent = filePart.getInputStream();
            String fileName = filePart.getSubmittedFileName();

            // 2. API call
            String apiResponse = affindaService.sendResume(fileContent, fileName);
            System.out.println("API RESPONSE: " + apiResponse);

            if (apiResponse == null || apiResponse.isEmpty()) {
                response.getWriter().println("Empty API response");
                return;
            }

            JSONObject json = new JSONObject(apiResponse);

            if (!json.has("data")) {
                response.getWriter().println("Invalid API response");
                return;
            }

            JSONObject data = json.getJSONObject("data");

            // 🔹 Name
            String name = data.has("name")
                    ? data.getJSONObject("name").optString("raw", "N/A")
                    : "N/A";

            // 🔹 Email
            String email = "";
            if (data.has("emails")) {
                JSONArray emails = data.getJSONArray("emails");
                if (emails.length() > 0) {
                    email = emails.getString(0);
                }
            }

            // 🔹 Skills
            StringBuilder skillsBuilder = new StringBuilder();

            if (data.has("skills")) {
                JSONArray skillsArray = data.getJSONArray("skills");

                for (int i = 0; i < skillsArray.length(); i++) {
                    String skill = skillsArray.getJSONObject(i).optString("name", "");

                    if (!skill.isEmpty()) {
                        skillsBuilder.append(skill);

                        if (i < skillsArray.length() - 1) {
                            skillsBuilder.append(", ");
                        }
                    }
                }
            }

            String skills = skillsBuilder.toString();

            // 🔥🔥🔥 CORRECT DB SAVE (Spring Service) 🔥🔥🔥

            HttpSession session = request.getSession();
            User user = (User) session.getAttribute("user");

            if (user != null) {

                // ✔ Service call (NO DAO)
                userService.updateSkills(user.getId(), skills);

                // ✔ Session update
                user.setSkills(skills);
                session.setAttribute("user", user);

                System.out.println("Skills saved via Service: " + skills);

            } else {
                System.out.println("User not found in session");
            }

            // 🔥🔥🔥 END 🔥🔥🔥

            // 3. Send to JSP
            request.setAttribute("name", name);
            request.setAttribute("email", email);
            request.setAttribute("skills", skills);

            request.getRequestDispatcher("result.jsp").forward(request, response);

        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Error: " + e.getMessage());
        }
    }
}