package com.eventattendance.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.eventattendance.entity.FacultyPermission;

public interface FacultyPermissionRepository
        extends JpaRepository<FacultyPermission, Long> {

    Optional<FacultyPermission> findByFaculty_FacultyId(String facultyId);
}