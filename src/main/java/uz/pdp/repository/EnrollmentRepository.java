package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.edutrack.entity.Enrollment;

public interface EnrollmentRepository
        extends JpaRepository<Enrollment, Long> {
}
