package com.hiresense.service;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;

public class AffindaService {

    private static final String API_KEY = "aff_10c825dc7a9f05de0e487b8fcf11c29b65dac4e4";
    private static final String API_URL = "https://api.affinda.com/v2/resumes";

    public String sendResume(InputStream fileStream, String fileName) {

        String boundary = "----WebKitFormBoundary7MA4YWxkTrZu0gW";
        HttpURLConnection conn = null;

        try {
            URL url = new URL(API_URL);
            conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setRequestProperty("Authorization", "Bearer " + API_KEY);
            conn.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + boundary);
            conn.setDoOutput(true);

            OutputStream os = conn.getOutputStream();
            PrintWriter writer = new PrintWriter(new OutputStreamWriter(os, "UTF-8"), true);

            // 🔹 File part start
            writer.append("--" + boundary).append("\r\n");
            writer.append("Content-Disposition: form-data; name=\"file\"; filename=\"" + fileName + "\"\r\n");
            writer.append("Content-Type: application/pdf\r\n\r\n").flush();

            byte[] buffer = new byte[4096];
            int bytesRead;

            while ((bytesRead = fileStream.read(buffer)) != -1) {
                os.write(buffer, 0, bytesRead);
            }

            os.flush();
            writer.append("\r\n").flush();

            // 🔹 End boundary
            writer.append("--" + boundary + "--\r\n");
            writer.close();

            int status = conn.getResponseCode();

            InputStream is = (status >= 200 && status < 300)
                    ? conn.getInputStream()
                    : conn.getErrorStream();

            BufferedReader br = new BufferedReader(new InputStreamReader(is));
            StringBuilder response = new StringBuilder();

            String line;
            while ((line = br.readLine()) != null) {
                response.append(line);
            }

            br.close();

            System.out.println("Status: " + status);
            System.out.println("Response: " + response);

            return response.toString();

        } catch (Exception e) {
            e.printStackTrace();
            return "{\"error\":\"Failed to parse resume\"}";
        } finally {
            if (conn != null) conn.disconnect();
        }
    }
}