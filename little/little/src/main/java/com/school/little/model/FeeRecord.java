package com.school.little.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Table(name = "fee_records")
@Data
public class FeeRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long studentId;

    private Double totalFeeAmount;

    private Double amountPaid;

    private Double balanceAmount;

    private String paymentStatus; // "PAID", "PARTIAL", "PENDING"

    private LocalDateTime lastPaymentDate;

    private String receiptNumber;
} // <-- This brace was likely missing
