package com.school.little.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SystemController {

    @GetMapping("/api/status")
    public String getStatus() {
        return "School Management System is Online and the Backend is healthy!";
    }
}
