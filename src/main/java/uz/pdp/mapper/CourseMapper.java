package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.dto.request.CourseRequest;
import uz.pdp.dto.response.CourseResponse;
import uz.pdp.entity.Course;

import java.math.BigDecimal;

@Component
public class CourseMapper {

    public Course toEntity(CourseRequest request) {
        Course course = new Course();
        updateEntity(course, request);
        return course;
    }

    public void updateEntity(Course course, CourseRequest request) {
        course.setName(request.getName().trim());
        course.setDescription(request.getDescription());
        course.setPrice(request.getPrice());
        course.setDurationInMonths(request.getDurationInMonths());
    }

    public CourseResponse toResponse(Course course) {
        return CourseResponse.builder()
                .id(course.getId())
                .name(course.getName())
                .description(course.getDescription())
                .price(course.getPrice())
                .durationInMonths(course.getDurationInMonths())
                .totalPrice(course.getPrice()
                        .multiply(BigDecimal.valueOf(course.getDurationInMonths())))
                .active(course.isActive())
                .createdAt(course.getCreatedAt())
                .updatedAt(course.getUpdatedAt())
                .build();
    }
}
