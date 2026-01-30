package com.school.little.repository;

import com.school.little.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {
    // JpaRepository gives you save(), findById(), delete(), etc. automatically
}