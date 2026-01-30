package com.school.little.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "student_marks")
@Data
public class StudentMarks {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long studentId;
    
    private String subjectName; // e.g., Mathematics, Science

    private Double marksObtained;

    private Double totalMarks; // e.g., 100

    private String examType; // e.g., "Quarterly", "Finals"

    private String academicYear; // e.g., "2025-2026"
}
