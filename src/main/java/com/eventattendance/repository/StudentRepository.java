package com.eventattendance.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.eventattendance.entity.Student;

public interface StudentRepository extends JpaRepository<Student, String> {
}

