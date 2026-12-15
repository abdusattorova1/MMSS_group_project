package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.edutrack.entity.Grade;

public interface GradeRepository
        extends JpaRepository<Grade, Long> {
}
