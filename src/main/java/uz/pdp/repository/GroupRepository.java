package uz.pdp.repository;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import uz.pdp.entity.Group;

import java.util.List;
import java.util.Optional;

public interface GroupRepository
        extends JpaRepository<Group, Long>, JpaSpecificationExecutor<Group> {

    List<Group> findByTeacherIdOrderByNameAsc(Long teacherId);

    boolean existsByCourseId(Long courseId);

    long countByTeacherIdAndActiveTrue(Long teacherId);

    long countByActiveTrue();

    /** Sig'imni tekshirishda poyga holatini oldini olish uchun qatorni bloklab o'qiydi. */
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select g from StudyGroup g where g.id = :id")
    Optional<Group> findByIdForUpdate(@Param("id") Long id);
}
