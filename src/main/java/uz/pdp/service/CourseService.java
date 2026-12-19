package uz.pdp.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import uz.pdp.dto.request.CourseRequest;
import uz.pdp.dto.response.CourseResponse;

import java.math.BigDecimal;

public interface CourseService {

    CourseResponse createCourse(CourseRequest request);

    Page<CourseResponse> getAllCourses(String name, Boolean active,
                                       BigDecimal minPrice, BigDecimal maxPrice,
                                       Pageable pageable);

    CourseResponse getCourseById(Long id);

    CourseResponse updateCourse(Long id, CourseRequest request);

    /** Kursni faolsizlantiradi (soft delete). */
    void deleteCourse(Long id);
}
