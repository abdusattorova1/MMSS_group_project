package uz.pdp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.response.ApiResponse;
import uz.pdp.dto.request.GradeRequest;
import uz.pdp.dto.request.GradeUpdateRequest;
import uz.pdp.dto.response.GradeResponse;
import uz.pdp.service.GradeService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/grades")
@RequiredArgsConstructor
@Tag(name = "Grades")
public class GradeController {

    private final GradeService gradeService;

    @Operation(summary = "Baho qo'yish: type=ASSIGNMENT yoki EXAM (ADMIN, TEACHER)")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<GradeResponse> create(@Valid @RequestBody GradeRequest request) {
        return ApiResponse.success("Grade saved", gradeService.createGrade(request));
    }

    @GetMapping("/student/{studentId}")
    public ApiResponse<List<GradeResponse>> byStudent(@PathVariable Long studentId) {
        return ApiResponse.success(gradeService.getByStudent(studentId));
    }

    @Operation(summary = "O'rtacha baho")
    @GetMapping("/average/{studentId}")
    public ApiResponse<Map<String, Object>> average(@PathVariable Long studentId) {
        return ApiResponse.success(Map.of(
                "studentId", studentId,
                "averageGrade", gradeService.calculateAverage(studentId)));
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PutMapping("/{id}")
    public ApiResponse<GradeResponse> update(@PathVariable Long id,
                                             @Valid @RequestBody GradeUpdateRequest request) {
        return ApiResponse.success("Grade updated", gradeService.updateGrade(id, request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        gradeService.deleteGrade(id);
    }
}
