package com.school.little.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "student_attendance")
@Data
public class StudentAttendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long studentId;
    
    private String studentName;
    
    private String className; // e.g., "10th Grade", "Section A"

    private LocalDate date;

    private String status; // Present, Absent, Late

    private String recordedBy; // Name of the teacher who took attendance
}
