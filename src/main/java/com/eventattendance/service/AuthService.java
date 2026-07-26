package com.eventattendance.service;


import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import com.eventattendance.dto.LoginRequest;
import com.eventattendance.dto.LoginResponse;
import com.eventattendance.entity.User;
import com.eventattendance.repository.UserRepository;

import java.util.Optional;


@Slf4j
@Service
public class AuthService {

    private final UserRepository userRepo;

    public AuthService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    public LoginResponse login(LoginRequest req) {
        log.info("Input comes in authservice ");
        log.info("Username: " + req.getUsername());
        Optional<User> user = userRepo.findByUsername(req.getUsername());

        if (user.isPresent()) {
            System.out.println("User Found");
            System.out.println("Username: " + user.get().getUsername());
            System.out.println("Password: " + user.get().getPassword());
        }

//        User user = userRepo.findByUsername(req.getUsername()).orElse(null) ;
//
//        if (user == null) {
//            log.info("NULL USER ");
//            return null;
//        }
//
//        if (!user.getPassword().equals(req.getPassword())) {
//            return null;
//        }
//        log.info("user found ");
//        // dashboard response
        return new LoginResponse(
                user.get().getUserId(),
                user.get().getUsername(),
                user.get().getRole().name(),
                user.get().getFaculty(),
                user.get().getStudent()
        );
    }
}
