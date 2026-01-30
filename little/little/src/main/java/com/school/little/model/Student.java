package com.school.little.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "students")
@Data
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String name;
    private String grade;
    private String section = "A"; 
    private String parentContact;
    private LocalDate enrollmentDate = LocalDate.now();
}