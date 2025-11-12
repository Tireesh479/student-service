package com.example.student_service.controller;

import com.example.student_service.dto.StudentSummary;
import com.example.student_service.model.Student;
import com.example.student_service.Service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.CompletableFuture;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@Slf4j
public class StudentController {

    private final StudentService service;

    @GetMapping("/{id}/summary/sequential")
    public StudentSummary sequential(@PathVariable long id) {
        long start = System.currentTimeMillis();

        Student s = service.getStudentSync(id);
        String grade = service.getGradeSync(id);
        Integer attendance = service.getAttendanceSync(id);
        var activities = service.getActivitiesSync(id);

        long elapsed = System.currentTimeMillis() - start;

        return StudentSummary.builder()
                .id(s.getId()).name(s.getName()).major(s.getMajor())
                .grade(grade).attendance(attendance).activities(activities)
                .elapsedMs(elapsed)
                .threadInfo("Handled by: " + Thread.currentThread().getName())
                .build();
    }

    @GetMapping("/{id}/summary/parallel")
    public StudentSummary parallel(@PathVariable long id) {
        long start = System.currentTimeMillis();

        Student s = service.getStudent(id);

        CompletableFuture<String> gradeF = service.getGrade(id);
        CompletableFuture<Integer> attendanceF = service.getAttendance(id);
        CompletableFuture<java.util.List<String>> activitiesF = service.getActivities(id);

        CompletableFuture.allOf(gradeF, attendanceF, activitiesF).join();

        long elapsed = System.currentTimeMillis() - start;

        return StudentSummary.builder()
                .id(s.getId()).name(s.getName()).major(s.getMajor())
                .grade(gradeF.join())
                .attendance(attendanceF.join())
                .activities(activitiesF.join())
                .elapsedMs(elapsed)
                .threadInfo("Request thread: " + Thread.currentThread().getName() + " | async threads used (see logs)")
                .build();
    }

    @PostMapping
    public Student create(@RequestBody Student s) {
        return service.save(s);
    }

    @GetMapping("/{id}")
    public Student one(@PathVariable long id) {
        return service.findById(id);
    }
}
