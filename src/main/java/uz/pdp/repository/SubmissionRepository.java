package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.entity.Submission;

public interface SubmissionRepository
        extends JpaRepository<Submission, Long> {
}
