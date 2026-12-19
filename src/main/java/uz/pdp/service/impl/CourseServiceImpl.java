package uz.pdp.service.impl;

import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.dto.request.CourseRequest;
import uz.pdp.dto.response.CourseResponse;
import uz.pdp.entity.Course;
import uz.pdp.exception.ConflictException;
import uz.pdp.exception.ResourceNotFoundException;
import uz.pdp.mapper.CourseMapper;
import uz.pdp.repository.CourseRepository;
import uz.pdp.service.CourseService;
import uz.pdp.util.QueryUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    @Override
    public CourseResponse createCourse(CourseRequest request) {
        if (courseRepository.existsByNameIgnoreCase(request.getName().trim())) {
            throw new ConflictException("Course with this name already exists");
        }
        Course course = courseMapper.toEntity(request);
        return courseMapper.toResponse(courseRepository.save(course));
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CourseResponse> getAllCourses(String name, Boolean active,
                                              BigDecimal minPrice, BigDecimal maxPrice,
                                              Pageable pageable) {
        Specification<Course> spec = (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (QueryUtils.hasText(name)) {
                predicates.add(cb.like(cb.lower(root.get("name")), QueryUtils.contains(name), '\\'));
            }
            if (active != null) {
                predicates.add(cb.equal(root.get("active"), active));
            }
            if (minPrice != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("price"), minPrice));
            }
            if (maxPrice != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), maxPrice));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
        return courseRepository.findAll(spec, pageable).map(courseMapper::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public CourseResponse getCourseById(Long id) {
        return courseMapper.toResponse(findCourse(id));
    }

    @Override
    public CourseResponse updateCourse(Long id, CourseRequest request) {
        Course course = findCourse(id);
        if (courseRepository.existsByNameIgnoreCaseAndIdNot(request.getName().trim(), id)) {
            throw new ConflictException("Course with this name already exists");
        }
        courseMapper.updateEntity(course, request);
        return courseMapper.toResponse(courseRepository.save(course));
    }

    @Override
    public void deleteCourse(Long id) {
        Course course = findCourse(id);
        course.setActive(false);
        courseRepository.save(course);
    }

    private Course findCourse(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Course not found: " + id));
    }
}
