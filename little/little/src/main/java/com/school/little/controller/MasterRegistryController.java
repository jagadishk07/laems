package com.school.little.controller;

// 1. Spring Framework Imports
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

// 2. Your Project Imports (Adjust the package names if yours are different)
import com.school.little.model.Student;
import com.school.little.model.Teacher;
import com.school.little.model.Staff;
import com.school.little.repository.StudentRepository;
import com.school.little.repository.TeacherRepository;
import com.school.little.repository.StaffRepository;

@RestController
@RequestMapping("/api/registry")
@CrossOrigin(origins = "*") 
public class MasterRegistryController {

    @Autowired 
    private StudentRepository studentRepo;
    
    @Autowired 
    private TeacherRepository teacherRepo;
    
    @Autowired 
    private StaffRepository staffRepo;

    // Enroll Student
    @PostMapping("/student")
    public ResponseEntity<Student> enrollStudent(@RequestBody Student student) {
        Student savedStudent = studentRepo.save(student);
        return ResponseEntity.ok(savedStudent);
    }

    // Hire Teacher
    @PostMapping("/teacher")
    public ResponseEntity<Teacher> hireTeacher(@RequestBody Teacher teacher) {
        return ResponseEntity.ok(teacherRepo.save(teacher));
    }

    // Add Staff
    @PostMapping("/staff")
    public ResponseEntity<Staff> addStaff(@RequestBody Staff staff) {
        return ResponseEntity.ok(staffRepo.save(staff));
    }
}