package com.example.student_service.Service;

import com.example.student_service.model.Student;
import com.example.student_service.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

import static java.util.concurrent.CompletableFuture.completedFuture;

@Service
@Slf4j
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository repo;

    // ------- SLOW synchronous tasks (sequential demo) -------
    public Student getStudentSync(long id) {
        sleep(300); // simulate small work
        return repo.findById(id).orElse(new Student(id, "Unknown", "NA"));
    }

    public Student save(Student s)
    { return repo.save(s); }

    public Student findById(long id) { return repo.findById(id).orElse(null); }

    public String getGradeSync(long id) {
        sleep(1500);
        log.info("getGradeSync on {}", Thread.currentThread().getName());
        return "just passed";
    }

    public Integer getAttendanceSync(long id) {
        sleep(1000);
        log.info("getAttendanceSync on {}", Thread.currentThread().getName());
        return 48;
    }

    public List<String> getActivitiesSync(long id) {
        sleep(1200);
        log.info("getActivitiesSync on {}", Thread.currentThread().getName());
        return List.of("Cricket", "Coding");
    }

    // ------- Async versions (parallel demo) -------
    @Async("taskExecutor")
    public CompletableFuture<String> getGrade(long id) {
        sleep(1500);
        log.info("getGrade on {}", Thread.currentThread().getName());
        return completedFuture("A");
    }

    @Async("taskExecutor")
    public CompletableFuture<Integer> getAttendance(long id) {
        sleep(1000);
        log.info("getAttendance on {}", Thread.currentThread().getName());
        return completedFuture(92);
    }

    @Async("taskExecutor")
    public CompletableFuture<List<String>> getActivities(long id) {
        sleep(1200);
        log.info("getActivities on {}", Thread.currentThread().getName());
        return completedFuture(List.of("Cricket", "Coding"));
    }

    public Student getStudent(long id) {
        return getStudentSync(id); // cheap → keep sync
    }

    private void sleep(long ms) {
        try { Thread.sleep(ms); } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
