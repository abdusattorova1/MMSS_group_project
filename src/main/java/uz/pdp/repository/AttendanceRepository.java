package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.entity.Attendance;
import uz.pdp.enums.AttendanceStatus;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface AttendanceRepository
        extends JpaRepository<Attendance, Long> {

    List<Attendance> findByLessonId(Long lessonId);

    List<Attendance> findByStudentIdOrderByLessonLessonDateDesc(Long studentId);

    Optional<Attendance> findByLessonIdAndStudentId(Long lessonId, Long studentId);

    long countByStudentIdAndLessonGroupId(Long studentId, Long groupId);

    long countByStudentIdAndLessonGroupIdAndStatusIn(
            Long studentId, Long groupId, Collection<AttendanceStatus> statuses);

    long countByStudentId(Long studentId);

    long countByStudentIdAndStatusIn(Long studentId, Collection<AttendanceStatus> statuses);

    void deleteByLessonId(Long lessonId);
}
