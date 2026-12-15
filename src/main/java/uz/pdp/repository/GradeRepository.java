package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.entity.Grade;

public interface GradeRepository
        extends JpaRepository<Grade, Long> {
}
