package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import uz.pdp.entity.Grade;

import java.util.List;
import java.util.Optional;

public interface GradeRepository
        extends JpaRepository<Grade, Long> {

    List<Grade> findByStudentIdOrderByGradedAtDesc(Long studentId);

    Optional<Grade> findByStudentIdAndAssignmentId(Long studentId, Long assignmentId);

    @Query("select avg(g.score) from Grade g where g.student.id = :studentId")
    Double findAverageScoreByStudentId(@Param("studentId") Long studentId);

    @Query("select avg(g.score) from Grade g "
            + "where g.student.id = :studentId and g.group.id = :groupId")
    Double findAverageScoreByStudentIdAndGroupId(@Param("studentId") Long studentId,
                                                 @Param("groupId") Long groupId);

    @Query("select avg(g.score) from Grade g where g.group.id = :groupId")
    Double findAverageScoreByGroupId(@Param("groupId") Long groupId);

    void deleteByAssignmentId(Long assignmentId);
}
