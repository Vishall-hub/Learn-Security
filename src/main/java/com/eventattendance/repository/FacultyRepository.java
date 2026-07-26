package com.eventattendance.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eventattendance.entity.Faculty;
import com.eventattendance.entity.Subject;

public interface FacultyRepository extends JpaRepository<Faculty, String> {

	Faculty findByFacultyId(String facultyId);
}
