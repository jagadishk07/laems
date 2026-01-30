package com.school.little.service;

import com.school.little.model.FeeRecord;
import com.school.little.repository.FeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class FeeService {

    @Autowired
    private FeeRepository feeRepository;

    public void processPayment(Long studentId, Double payment) {
        FeeRecord record = feeRepository.findByStudentId(studentId);

        if (record != null) {
            double newPaidAmount = record.getAmountPaid() + payment;
            record.setAmountPaid(newPaidAmount);
            record.setBalanceAmount(record.getTotalFeeAmount() - newPaidAmount);

            if (record.getBalanceAmount() <= 0) {
                record.setPaymentStatus("PAID");
            } else {
                record.setPaymentStatus("PARTIAL");
            }

            feeRepository.save(record);
        }
    }
}
