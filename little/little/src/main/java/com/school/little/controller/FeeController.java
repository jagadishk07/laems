package com.school.little.controller;

import com.school.little.model.FeeRecord;
import com.school.little.repository.FeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/fees")
public class FeeController {

    @Autowired
    private FeeRepository feeRepository;

    @GetMapping("/{studentId}")
    public FeeRecord getFeeStatus(@PathVariable Long studentId) {
        return feeRepository.findByStudentId(studentId);
    }
}