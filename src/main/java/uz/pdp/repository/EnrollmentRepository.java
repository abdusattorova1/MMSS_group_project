package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import uz.pdp.entity.Enrollment;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository
        extends JpaRepository<Enrollment, Long> {

    Optional<Enrollment> findByStudentIdAndGroupId(Long studentId, Long groupId);

    boolean existsByStudentIdAndGroupIdAndActiveTrue(Long studentId, Long groupId);

    boolean existsByStudentIdAndGroupTeacherIdAndActiveTrue(Long studentId, Long teacherId);

    long countByGroupIdAndActiveTrue(Long groupId);

    List<Enrollment> findByGroupIdAndActiveTrue(Long groupId);

    List<Enrollment> findByStudentIdAndActiveTrue(Long studentId);

    /** Barcha faol yozuvlar (student, group va course bilan birga: N+1 bo'lmasligi uchun). */
    @Query("select e from Enrollment e join fetch e.student join fetch e.group g "
            + "join fetch g.course where e.active = true")
    List<Enrollment> findAllActiveWithDetails();

    /** Qatorlar: [groupId, faol o'quvchilar soni]. */
    @Query("select e.group.id, count(e) from Enrollment e "
            + "where e.group.id in :groupIds and e.active = true group by e.group.id")
    List<Object[]> countActiveByGroupIds(@Param("groupIds") Collection<Long> groupIds);

    @Query("select count(distinct e.student.id) from Enrollment e "
            + "where e.group.teacher.id = :teacherId and e.active = true")
    long countDistinctStudentsByTeacher(@Param("teacherId") Long teacherId);
}
