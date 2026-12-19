package uz.pdp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.response.ApiResponse;
import org.springframework.data.domain.Pageable;
import uz.pdp.dto.request.CourseRequest;
import uz.pdp.dto.response.CourseResponse;
import uz.pdp.dto.response.PageResponse;
import uz.pdp.service.CourseService;

import java.math.BigDecimal;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@Tag(name = "Courses")
public class CourseController {

    private final CourseService courseService;

    @Operation(summary = "Kurs yaratish (ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<CourseResponse> create(@Valid @RequestBody CourseRequest request) {
        return ApiResponse.success("Course created", courseService.createCourse(request));
    }

    @Operation(summary = "Kurslar ro'yxati: sahifalash, saralash (?sort=price,desc), filter")
    @GetMapping
    public ApiResponse<PageResponse<CourseResponse>> getAll(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Boolean active,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            Pageable pageable) {
        return ApiResponse.success(PageResponse.of(
                courseService.getAllCourses(name, active, minPrice, maxPrice, pageable)));
    }

    @GetMapping("/{id}")
    public ApiResponse<CourseResponse> getById(@PathVariable Long id) {
        return ApiResponse.success(courseService.getCourseById(id));
    }

    @Operation(summary = "Kursni yangilash (ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @PutMapping("/{id}")
    public ApiResponse<CourseResponse> update(@PathVariable Long id,
                                              @Valid @RequestBody CourseRequest request) {
        return ApiResponse.success("Course updated", courseService.updateCourse(id, request));
    }

    @Operation(summary = "Kursni faolsizlantirish (soft delete, ADMIN)")
    @PreAuthorize("hasRole('ADMIN')")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        courseService.deleteCourse(id);
    }
}
