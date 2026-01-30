package com.school.little.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data // <--- Ensure this is here
public class FeeRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Long studentId;
    private double totalFeeAmount;
    private double amountPaid;
    private double balanceAmount;
    private String paymentStatus;
}