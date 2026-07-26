package com.eventattendance.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eventattendance.entity.Attendance;
import com.eventattendance.entity.EventAttendance;
import com.eventattendance.repository.AttendanceRepository;
import com.eventattendance.repository.EventAttendanceRepository;

@RestController
@RequestMapping("/student")
@CrossOrigin("*")
public class StudentController {

    @Autowired
    private AttendanceRepository attendanceRepository;

    @Autowired
    private EventAttendanceRepository eventAttendanceRepository;

    // ================= VIEW NORMAL ATTENDANCE =================

    @GetMapping("/attendance/{studentId}")
    public List<Attendance> getAttendance(@PathVariable String studentId) {

        return attendanceRepository.findByStudentStudentId(studentId);
    }

    // ================= VIEW EVENT ATTENDANCE =================

    @GetMapping("/attendance/event/{studentId}")
    public List<EventAttendance> getEventAttendance(@PathVariable String studentId) {

        return eventAttendanceRepository.findByStudentStudentId(studentId);
    }

    // ================= ATTENDANCE PERCENTAGE =================

    @GetMapping("/attendance/percentage/{studentId}")
    public Map<String, Object> getAttendancePercentage(@PathVariable String studentId) {

        List<Attendance> attendanceList =
                attendanceRepository.findByStudentStudentId(studentId);

        int totalClasses = attendanceList.size();

        long presentClasses = attendanceList.stream()
                .filter(a -> a.getStatus() != null &&
                        "PRESENT".equalsIgnoreCase(a.getStatus().trim()))
                .count();

        double percentage = (totalClasses > 0)
                ? ((double) presentClasses / totalClasses) * 100
                : 0;

        Map<String, Object> response = new HashMap<>();
        response.put("studentId", studentId);
        response.put("totalClasses", totalClasses);
        response.put("presentClasses", presentClasses);
        response.put("attendancePercentage", percentage);

        return response;
    }
}