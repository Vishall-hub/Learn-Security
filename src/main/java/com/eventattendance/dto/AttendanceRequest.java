package com.eventattendance.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AttendanceRequest {

    private String studentId;

    private Long subjectId;

    private String status;
}