package uz.pdp.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.request.GradeRequest;
import uz.pdp.service.GradeService;

@RestController
@RequestMapping("/api/grades")
@RequiredArgsConstructor
public class GradeController {

    private final GradeService gradeService;

    @PostMapping
    public ResponseEntity<?> createGrade(
            @RequestBody GradeRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(gradeService.createGrade(request));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<?> getStudentGrades(
            @PathVariable Long studentId) {
        return ResponseEntity.ok(
                gradeService.getByStudent(studentId));
    }

    @GetMapping("/average/{studentId}")
    public ResponseEntity<?> getAverageGrade(
            @PathVariable Long studentId) {
        return ResponseEntity.ok(
                gradeService.calculateAverage(studentId));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGrade(
            @PathVariable Long id) {
        gradeService.deleteGrade(id);
        return ResponseEntity.noContent().build();
    }
}

