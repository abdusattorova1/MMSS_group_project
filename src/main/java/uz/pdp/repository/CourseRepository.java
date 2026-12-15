package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.edutrack.entity.Course;

public interface CourseRepository
        extends JpaRepository<Course, Long> {
}
