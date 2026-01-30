package com.school.little.controller;

import com.school.little.model.StudentAttendance;
import com.school.little.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin(origins = "*") // <--- ADD THIS LINE HERE
@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @PostMapping("/mark")
    public ResponseEntity<String> markAttendance(@RequestParam Long studentId, @RequestParam String status) {
        attendanceService.saveAttendance(studentId, status);
        return ResponseEntity.ok("Attendance recorded successfully");
    }

    @GetMapping("/report/{className}")
    public ResponseEntity<List<StudentAttendance>> getClassReport(@PathVariable String className) {
        return ResponseEntity.ok(attendanceService.getReportByClass(className));
    }
}
