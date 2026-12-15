package uz.pdp.controller;



import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.request.SubmissionRequest;
import uz.pdp.service.SubmissionService;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
public class SubmissionController {

    private final SubmissionService submissionService;

    @PostMapping
    public ResponseEntity<?> submitAssignment(
            @RequestBody SubmissionRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(submissionService.submitAssignment(request));
    }

    @GetMapping("/assignment/{assignmentId}")
    public ResponseEntity<?> getAssignmentSubmissions(
            @PathVariable Long assignmentId) {
        return ResponseEntity.ok(
                submissionService.getByAssignment(assignmentId));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> getStudentSubmissions(
            @PathVariable Long studentId) {
        return ResponseEntity.ok(
                submissionService.getByStudent(studentId));
    }
}

