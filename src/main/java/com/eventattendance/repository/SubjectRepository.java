package com.eventattendance.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eventattendance.entity.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Long> {

    List<Subject> findByFaculty_FacultyId(String facultyId);
}