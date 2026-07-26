package com.eventattendance.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.eventattendance.entity.Subject;
import com.eventattendance.entity.Student;
import com.eventattendance.entity.StudentSubject;
import com.eventattendance.repository.SubjectRepository;
import com.eventattendance.repository.StudentSubjectRepository;

@RestController
@RequestMapping("/subjects")
@CrossOrigin(origins = "http://localhost:5173")
public class SubjectController {  

    @Autowired
    private SubjectRepository subjectRepository;

    @Autowired
    private StudentSubjectRepository studentSubjectRepository;

    @GetMapping("/faculty/{facultyId}")
    public List<Subject> getFacultySubjects(
            @PathVariable String facultyId){

        return subjectRepository
                .findByFaculty_FacultyId(facultyId);
    }

    @GetMapping("/{subjectId}/students")
    public List<Student> getStudentsBySubject(
            @PathVariable Long subjectId){

        List<StudentSubject> mappings =
                studentSubjectRepository
                .findBySubjectSubjectId(subjectId);

       
        return mappings.stream()
                .map(ss -> ss.getStudent())
                .toList();
    }
}