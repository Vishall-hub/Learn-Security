package com.eventattendance.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.eventattendance.entity.EventAttendance;

@Repository
public interface EventAttendanceRepository extends JpaRepository<EventAttendance, Long> {

	List<EventAttendance> findByStudentStudentId(String studentId);

}