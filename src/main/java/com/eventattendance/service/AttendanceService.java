package com.eventattendance.service;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.eventattendance.dto.AttendanceDTO;
import com.eventattendance.entity.Attendance;
import com.eventattendance.entity.Student;
import com.eventattendance.entity.Subject;
import com.eventattendance.repository.AttendanceRepository;
import com.eventattendance.repository.StudentRepository;
import com.eventattendance.repository.SubjectRepository;

@Service
public class AttendanceService {

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private AttendanceRepository attendanceRepository;

    public void mark(AttendanceDTO dto) {

        Subject subject = subjectRepository.findById(dto.getSubjectId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Subject not found: " + dto.getSubjectId()));

        Student student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Student not found: " + dto.getStudentId()));

        System.out.println("================================");
        System.out.println("Student ID : " + dto.getStudentId());
        System.out.println("Subject ID : " + dto.getSubjectId());
        System.out.println("Status     : " + dto.getStatus());
        System.out.println("================================");

        Attendance attendance = new Attendance();

        attendance.setSubject(subject);
        attendance.setStudent(student);
        attendance.setStatus(dto.getStatus());

        // Auto date & time
        attendance.setAttendanceDate(LocalDate.now());
        attendance.setMarkedAt(LocalDateTime.now());

        System.out.println("Date : " + attendance.getAttendanceDate());
        System.out.println("Time : " + attendance.getMarkedAt());

        Attendance savedAttendance =
                attendanceRepository.save(attendance);

        System.out.println("Saved ID   : " + savedAttendance.getId());
        System.out.println("Saved Date : " + savedAttendance.getAttendanceDate());
        System.out.println("Saved Time : " + savedAttendance.getMarkedAt());
    }
}