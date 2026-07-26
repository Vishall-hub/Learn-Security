package com.eventattendance.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.eventattendance.entity.Department;

public interface DepartmentRepository extends JpaRepository<Department, Integer> {

    @Query("SELECT DISTINCT d.deptName FROM Department d")
    List<String> findUniqueDepartmentNames();
}
