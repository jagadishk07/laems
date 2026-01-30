package com.school.little.repository;

import com.school.little.model.FeeRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FeeRepository extends JpaRepository<FeeRecord, Long> {
    FeeRecord findByStudentId(Long studentId);
}
