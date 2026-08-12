package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.service.EmailService;

@RestController
@RequestMapping("/api/email")
public class EmailController {

    @Autowired
    private EmailService emailService;

    @PostMapping("/test")
    public String sendTestEmail() {

        emailService.sendEmail(
                "khushalchaudhari2004@gmail.com",
                "Smart Interview Management System",
                "Congratulations!\n\nYour Email Module is working successfully.\n\nRegards,\nSmart Interview Management System"
        );

        return "Test Email Sent Successfully";
    }
}