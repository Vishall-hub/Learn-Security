package com.eventattendance.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eventattendance.entity.StudentSubject;

public interface StudentSubjectRepository
        extends JpaRepository<StudentSubject, Long> {

    List<StudentSubject>
    findBySubjectSubjectId(Long subjectId);
}


