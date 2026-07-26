package com.eventattendance.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class EventAttendance {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Event event;

    @ManyToOne
    private Student student;

    @ManyToOne
    private Faculty markedBy;

    private boolean present;

    private boolean verified;
    
    private LocalDateTime markedAt;
    
    public enum Role {
        ADMIN,
        FACULTY,
        STUDENT
    }
  }
