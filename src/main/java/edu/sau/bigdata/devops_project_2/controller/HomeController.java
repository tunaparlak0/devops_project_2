package edu.sau.bigdata.devops_project_2.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
public class HomeController {
    @GetMapping("/")
    public String home() {
        return "<html>" +
                "<head><meta charset='UTF-8'><title>Medical System</title></head>" +
                "<body style='font-family:\"Segoe UI\",Tahoma,Geneva,Verdana,sans-serif; background-color:#f4f7f6; margin:0; display:flex; justify-content:center; align-items:center; height:100vh;'>" +
                "  <div style='background:white; padding:40px; border-radius:15px; box-shadow: 0 10px 25px rgba(0,0,0,0.1); text-align:center; max-width:600px;'>" +
                "    <h1 style='color:#2c3e50; margin-bottom:10px;'>Medical Management System</h1>" +
                "    <p style='font-size:18px; color:#7f8c8d;'>System Status: <span style='color:#27ae60; font-weight:bold;'>● Online on AWS EC2</span></p>" +
                "    <hr style='border:0; height:1px; background:#eee; margin:25px 0;'>" +
                "    <div style='display:flex; gap:15px; justify-content:center; flex-wrap:wrap;'>" +
                "      <a href='/patients' style='padding:15px 25px; background:#3498db; color:white; text-decoration:none; border-radius:8px; font-weight:bold; transition:0.3s;'>View Patients</a>" +
                "      <a href='/doctors' style='padding:15px 25px; background:#95a5a6; color:white; text-decoration:none; border-radius:8px; font-weight:bold; transition:0.3s;'>View Doctors</a>" +
                "      <a href='/appointments' style='padding:15px 25px; background:#95a5a6; color:white; text-decoration:none; border-radius:8px; font-weight:bold; transition:0.3s;'>View Appointments</a>" +
                "    </div>" +
                "    <p style='margin-top:30px; font-size:12px; color:#bdc3c7;'>SWE304 DevOps Project - Cloud Deployment with Docker</p>" +
                "  </div>" +
                "</body></html>";
    }
}