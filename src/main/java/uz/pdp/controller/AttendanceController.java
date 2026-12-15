package uz.pdp.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.request.AttendanceRequest;
import uz.pdp.service.AttendanceService;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PostMapping
    public ResponseEntity<?> markAttendance(
            @RequestBody AttendanceRequest request) {
        return ResponseEntity.ok(
                attendanceService.markAttendance(request));
    }

    @GetMapping("/lesson/{lessonId}")
    public ResponseEntity<?> getLessonAttendance(
            @PathVariable Long lessonId) {
        return ResponseEntity.ok(
                attendanceService.getByLesson(lessonId));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> getStudentAttendance(
            @PathVariable Long studentId) {
        return ResponseEntity.ok(
                attendanceService.getByStudent(studentId));
    }

    @GetMapping("/percentage/{studentId}/{groupId}")
    public ResponseEntity<?> getAttendancePercentage(
            @PathVariable Long studentId,
            @PathVariable Long groupId) {
        return ResponseEntity.ok(
                attendanceService.calculatePercentage(
                        studentId, groupId));
    }
}

