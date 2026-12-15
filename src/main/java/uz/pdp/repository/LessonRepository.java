package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.entity.Lesson;

public interface LessonRepository
        extends JpaRepository<Lesson, Long> {
}
