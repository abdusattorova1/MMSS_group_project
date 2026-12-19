package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.entity.Lesson;

import java.time.LocalDateTime;
import java.util.List;

public interface LessonRepository
        extends JpaRepository<Lesson, Long> {

    List<Lesson> findByGroupIdOrderByLessonDateAsc(Long groupId);

    long countByGroupTeacherIdAndLessonDateBetween(
            Long teacherId, LocalDateTime from, LocalDateTime to);
}
