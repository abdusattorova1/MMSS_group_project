package uz.pdp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.response.ApiResponse;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.dto.request.SubmissionRequest;
import uz.pdp.dto.response.SubmissionResponse;
import uz.pdp.service.FileStorageService;
import uz.pdp.service.SubmissionService;

import java.nio.charset.StandardCharsets;
import java.util.List;

@RestController
@RequestMapping("/api/submissions")
@RequiredArgsConstructor
@Tag(name = "Submissions")
public class SubmissionController {

    private final SubmissionService submissionService;

    @Operation(summary = "Vazifa topshirish: multipart/form-data (assignmentId, answer, file) (STUDENT)")
    @PreAuthorize("hasRole('STUDENT')")
    @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<SubmissionResponse> submit(
            @Valid @ModelAttribute SubmissionRequest request,
            @RequestPart(value = "file", required = false) MultipartFile file) {
        return ApiResponse.success("Submitted", submissionService.submitAssignment(request, file));
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping("/assignment/{assignmentId}")
    public ApiResponse<List<SubmissionResponse>> byAssignment(@PathVariable Long assignmentId) {
        return ApiResponse.success(submissionService.getByAssignment(assignmentId));
    }

    @GetMapping("/student/{studentId}")
    public ApiResponse<List<SubmissionResponse>> byStudent(@PathVariable Long studentId) {
        return ApiResponse.success(submissionService.getByStudent(studentId));
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> download(@PathVariable Long id) {
        return fileResponse(submissionService.download(id));
    }

    static ResponseEntity<Resource> fileResponse(FileStorageService.FileContent content) {
        return ResponseEntity.ok()
                .contentType(content.mediaType())
                .header(HttpHeaders.CONTENT_DISPOSITION, ContentDisposition.attachment()
                        .filename(content.fileName(), StandardCharsets.UTF_8).build().toString())
                .header("X-Content-Type-Options", "nosniff")
                .body(content.resource());
    }
}
