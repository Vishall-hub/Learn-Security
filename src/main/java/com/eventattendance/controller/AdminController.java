package com.eventattendance.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.eventattendance.dto.StudentRequest;
import com.eventattendance.entity.Event;
import com.eventattendance.entity.Faculty;
import com.eventattendance.entity.Student;
import com.eventattendance.repository.DepartmentRepository;
import com.eventattendance.repository.EventRepository;
import com.eventattendance.repository.FacultyRepository;
import com.eventattendance.repository.StudentRepository;

@RestController
@RequestMapping("/admin")
@CrossOrigin("*")
public class AdminController {

    @Autowired
    private FacultyRepository facultyRepo;

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private EventRepository eventRepo;

    @Autowired
    private DepartmentRepository departmentRepository;

    @GetMapping("/dashboard")
    public Map<String, Object> dashboard(@RequestParam String role) {

        if (!role.equals("ADMIN")) {
            throw new RuntimeException("Access Denied! Only ADMIN allowed.");
        }

        Map<String, Object> data = new HashMap<>();
        data.put("message", "Welcome Admin Dashboard");
        data.put("totalStudents", studentRepo.count());
        data.put("totalFaculty", facultyRepo.count());

        return data;
    }

    @PostMapping("/createFaculty")
    public Faculty createFaculty(@RequestParam String role,
                                 @RequestBody Faculty faculty) {
    	
    	 if (!role.equals("ADMIN")) {
             throw new RuntimeException("Access Denied! Only ADMIN can create Faculty");
         }

         return facultyRepo.save(faculty);
     }

     @GetMapping("/departments")
     public List<String> getUniqueDepartments() {
         return departmentRepository.findUniqueDepartmentNames();
     }

     // ===================== STUDENT APIs =====================

     @PostMapping("/students")
     public Student addStudent(@RequestBody Student student) {
         return studentRepo.save(student);
     }

     @DeleteMapping("/students/{id}")
     public String deleteStudent(@PathVariable String id) {

         studentRepo.deleteById(id);
         return "Student Deleted Successfully";
     }

     // ===================== FACULTY APIs =====================

     @PostMapping("/faculty")
     public Faculty addFaculty(@RequestBody Faculty faculty) {
         return facultyRepo.save(faculty);
     }

     @DeleteMapping("/faculty/{id}")
     public String deleteFaculty(@PathVariable String id) {

         facultyRepo.deleteById(id);

         return "Faculty Deleted Successfully";
     }

     // ===================== EVENT APIs =====================

     @PostMapping("/events")
     public Event createEvent(@RequestBody Event event) {
         return eventRepo.save(event);
     }
     
     @PostMapping("/events/{eventId}/assign/{facultyId}")
     public String assignCoordinator(@PathVariable Long eventId,
                                     @PathVariable String facultyId) {

         Event event = eventRepo.findById(eventId)
                 .orElseThrow(() -> new RuntimeException("Event Not Found"));

         Faculty faculty = facultyRepo.findById(facultyId)
                 .orElseThrow(() -> new RuntimeException("Faculty Not Found"));

         event.setCoordinator(faculty);

         eventRepo.save(event);

         return "Coordinator Assigned Successfully";
     }

     @PostMapping("/faculty/{facultyId}/event-access")
     public String giveEventAccess(@PathVariable String facultyId) {

         Faculty faculty = facultyRepo.findById(facultyId)
                 .orElseThrow(() -> new RuntimeException("Faculty Not Found"));

         return "Event Attendance Access Granted To Faculty : " + faculty.getFacultyId();
     }
         
     @PostMapping("/attendance/{attendanceId}/verify")
     public String verifyAttendance(@PathVariable Long attendanceId) {

         return "Attendance Verified Successfully : " + attendanceId;
     }
     
    
     
     
 }