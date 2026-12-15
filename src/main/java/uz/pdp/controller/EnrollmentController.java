package uz.pdp.controller;



import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.request.EnrollmentRequest;
import uz.pdp.service.EnrollmentService;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @PostMapping
    public ResponseEntity<?> enrollStudent(
            @RequestBody EnrollmentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(enrollmentService.enrollStudent(request));
    }

    @GetMapping("/group/{groupId}")
    public ResponseEntity<?> getGroupStudents(
            @PathVariable Long groupId) {
        return ResponseEntity.ok(
                enrollmentService.getStudentsByGroup(groupId));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> getStudentGroups(
            @PathVariable Long studentId) {
        return ResponseEntity.ok(
                enrollmentService.getGroupsByStudent(studentId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> removeStudent(
            @PathVariable Long id) {
        enrollmentService.removeStudent(id);
        return ResponseEntity.noContent().build();
    }
}

