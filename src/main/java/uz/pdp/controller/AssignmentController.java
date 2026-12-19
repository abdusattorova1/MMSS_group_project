package uz.pdp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.response.ApiResponse;
import uz.pdp.dto.request.AssignmentRequest;
import uz.pdp.dto.response.AssignmentResponse;
import uz.pdp.service.AssignmentService;

import java.util.List;

@RestController
@RequestMapping("/api/assignments")
@RequiredArgsConstructor
@Tag(name = "Assignments")
public class AssignmentController {

    private final AssignmentService assignmentService;

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<AssignmentResponse> create(@Valid @RequestBody AssignmentRequest request) {
        return ApiResponse.success("Assignment created", assignmentService.createAssignment(request));
    }

    @GetMapping("/{id}")
    public ApiResponse<AssignmentResponse> getById(@PathVariable Long id) {
        return ApiResponse.success(assignmentService.getAssignmentById(id));
    }

    @GetMapping("/group/{groupId}")
    public ApiResponse<List<AssignmentResponse>> byGroup(@PathVariable Long groupId) {
        return ApiResponse.success(assignmentService.getByGroup(groupId));
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PutMapping("/{id}")
    public ApiResponse<AssignmentResponse> update(@PathVariable Long id,
                                                  @Valid @RequestBody AssignmentRequest request) {
        return ApiResponse.success("Assignment updated", assignmentService.updateAssignment(id, request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        assignmentService.deleteAssignment(id);
    }
}
