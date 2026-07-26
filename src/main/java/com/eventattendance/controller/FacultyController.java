package com.eventattendance.controller;

import java.util.List;
import com.eventattendance.repository.FacultyRepository;
import com.eventattendance.repository.SubjectRepository;
import com.eventattendance.service.AttendanceService;
import com.eventattendance.dto.AttendanceDTO;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.eventattendance.entity.Subject;

@RestController
@RequestMapping("/faculty")
@CrossOrigin("*")
public class FacultyController {

    private final AttendanceService attendanceService;

    private final SubjectRepository subjectRepository;

    private final FacultyRepository facultyRepository;

    FacultyController(FacultyRepository facultyRepository, SubjectRepository subjectRepository, AttendanceService attendanceService) {
        this.facultyRepository = facultyRepository;
        this.subjectRepository = subjectRepository;
        this.attendanceService = attendanceService;
    }
	
    @GetMapping("/{facultyId}/subjects")
    public List<Subject> getFacultySubjects(@PathVariable String facultyId) {
        return subjectRepository.findByFaculty_FacultyId(facultyId);
    }
    
   
    
    @PostMapping("/mark")
    public ResponseEntity<?> mark(
            @RequestBody List<AttendanceDTO> attendanceList) {

        System.out.println(attendanceList);

        attendanceList.forEach(attendanceService::mark);

        return ResponseEntity.ok("Attendance Marked");
    }

}