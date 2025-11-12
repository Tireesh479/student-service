package com.example.student_service.dto;

import lombok.Builder;
import lombok.Data;
import java.util.List;

@Data
@Builder
public class StudentSummary {
    private Long id;
    private String name;
    private String major;
    private String grade;
    private Integer attendance;
    private List<String> activities;
    private long elapsedMs;      // how long the endpoint took to process the request
    private String threadInfo;   // which threads worked on the request
}
