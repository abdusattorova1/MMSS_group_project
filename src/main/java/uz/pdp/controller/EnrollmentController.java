package uz.pdp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.response.ApiResponse;
import uz.pdp.dto.request.EnrollmentRequest;
import uz.pdp.dto.response.EnrollmentResponse;
import uz.pdp.service.EnrollmentService;

import java.util.List;

@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
@Tag(name = "Enrollments")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @Operation(summary = "O'quvchini guruhga yozish; sig'im to'lgan bo'lsa 409 (ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<EnrollmentResponse> enroll(@Valid @RequestBody EnrollmentRequest request) {
        return ApiResponse.success("Student enrolled", enrollmentService.enrollStudent(request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping("/group/{groupId}")
    public ApiResponse<List<EnrollmentResponse>> byGroup(@PathVariable Long groupId) {
        return ApiResponse.success(enrollmentService.getStudentsByGroup(groupId));
    }

    @GetMapping("/student/{studentId}")
    public ApiResponse<List<EnrollmentResponse>> byStudent(@PathVariable Long studentId) {
        return ApiResponse.success(enrollmentService.getGroupsByStudent(studentId));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remove(@PathVariable Long id) {
        enrollmentService.removeStudent(id);
    }
}
