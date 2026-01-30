package com.school.little.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "staff_attendance")
@Data
public class StaffAttendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String staffId; // Employee ID
    
    private String name;

    private String staffType; // "TEACHER" or "NON_TEACHING"

    private LocalDate date;

    private LocalTime checkInTime;

    private String status; // Present, On Leave, Half-day
}
