package com.school.little.service;

import com.school.little.model.StudentAttendance;
import com.school.little.repository.StudentAttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class AttendanceService {

    @Autowired
    private StudentAttendanceRepository studentRepo;

    public void saveAttendance(Long studentId, String status) {
        StudentAttendance attendance = new StudentAttendance();
        attendance.setStudentId(studentId);
        attendance.setStatus(status);
        attendance.setDate(LocalDate.now());
        studentRepo.save(attendance);
    }

    public List<StudentAttendance> getReportByClass(String className) {
        return studentRepo.findAll().stream()
                .filter(a -> a.getClassName().equalsIgnoreCase(className))
                .toList();
    }
}
