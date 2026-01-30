package com.school.little.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "school_expenses")
@Data
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String title;      // e.g., "Electricity Bill"
    private String category;   // e.g., "Utilities"
    private Double amount;
    private LocalDate date = LocalDate.now();
    private String receiptUrl; // Link to the S3 bucket file
}