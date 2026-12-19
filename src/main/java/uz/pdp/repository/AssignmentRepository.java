package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.entity.Assignment;

import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

public interface AssignmentRepository
        extends JpaRepository<Assignment, Long> {

    List<Assignment> findByGroupIdOrderByDeadlineAsc(Long groupId);

    long countByGroupTeacherId(Long teacherId);

    List<Assignment> findByGroupIdInAndDeadlineAfter(Collection<Long> groupIds, LocalDateTime now);
}
