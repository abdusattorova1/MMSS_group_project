package uz.pdp.controller;



import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.request.AssignmentRequest;
import uz.pdp.service.AssignmentService;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
public class AssignmentController {

    private final AssignmentService assignmentService;

    @PostMapping
    public ResponseEntity<?> createAssignment(
            @RequestBody AssignmentRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(assignmentService.createAssignment(request));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getAssignment(
            @PathVariable Long id) {
        return ResponseEntity.ok(
                assignmentService.getAssignmentById(id));
    }

    @GetMapping("/group/{groupId}")
    public ResponseEntity<?> getGroupAssignments(
            @PathVariable Long groupId) {
        return ResponseEntity.ok(
                assignmentService.getByGroup(groupId));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateAssignment(
            @PathVariable Long id,
            @RequestBody AssignmentRequest request) {
        return ResponseEntity.ok(
                assignmentService.updateAssignment(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteAssignment(
            @PathVariable Long id) {
        assignmentService.deleteAssignment(id);
        return ResponseEntity.noContent().build();
    }
}

