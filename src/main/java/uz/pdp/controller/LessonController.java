package uz.pdp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.response.ApiResponse;
import uz.pdp.dto.request.LessonRequest;
import uz.pdp.dto.response.LessonResponse;
import uz.pdp.service.LessonService;

import java.util.List;

@RestController
@RequestMapping("/api/lessons")
@RequiredArgsConstructor
@Tag(name = "Lessons")
public class LessonController {

    private final LessonService lessonService;

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<LessonResponse> create(@Valid @RequestBody LessonRequest request) {
        return ApiResponse.success("Lesson created", lessonService.createLesson(request));
    }

    @GetMapping("/{id}")
    public ApiResponse<LessonResponse> getById(@PathVariable Long id) {
        return ApiResponse.success(lessonService.getLessonById(id));
    }

    @GetMapping("/group/{groupId}")
    public ApiResponse<List<LessonResponse>> byGroup(@PathVariable Long groupId) {
        return ApiResponse.success(lessonService.getLessonsByGroup(groupId));
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PutMapping("/{id}")
    public ApiResponse<LessonResponse> update(@PathVariable Long id,
                                              @Valid @RequestBody LessonRequest request) {
        return ApiResponse.success("Lesson updated", lessonService.updateLesson(id, request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        lessonService.deleteLesson(id);
    }
}
