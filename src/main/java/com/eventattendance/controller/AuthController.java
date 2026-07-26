package com.eventattendance.controller;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.eventattendance.entity.User;
import com.eventattendance.repository.UserRepository;
import com.eventattendance.dto.LoginRequest;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins = "http://localhost:5173")
public class AuthController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        Optional<User> optionalUser =
                userRepository.findByUsername(request.getUsername());

        if(optionalUser.isEmpty()) {
            return ResponseEntity.badRequest()
                    .body("User Not Found");
        }

        User user = optionalUser.get();

        System.out.println("Username = " + request.getUsername());
        System.out.println("Request Password = [" + request.getPassword() + "]");
        System.out.println("DB Password = [" + user.getPassword() + "]");

        if(!user.getPassword().equals(request.getPassword())) {
            return ResponseEntity.badRequest()
                    .body("Invalid Password");
        }

        Map<String, Object> response = new HashMap<>();

        response.put("success", true);
        response.put("userId", user.getUserId());
        response.put("username", user.getUsername());
        response.put("role", user.getRole());

        // Faculty Details
        if(user.getFaculty() != null) {
            response.put("facultyId",
                    user.getFaculty().getFacultyId());

            response.put("name",
                    user.getFaculty().getName());

            response.put("email",
                    user.getFaculty().getEmail());
        }

        // Student Details
        if(user.getStudent() != null) {
            response.put("studentId",
                    user.getStudent().getStudentId());

            response.put("rollNo",
                    user.getStudent().getRollNo());

            response.put("name",
                    user.getStudent().getName());

            response.put("email",
                    user.getStudent().getEmail());
        }

        return ResponseEntity.ok(response);
    }
}