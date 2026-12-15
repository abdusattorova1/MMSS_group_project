package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.edutrack.entity.Submission;

public interface SubmissionRepository
        extends JpaRepository<Submission, Long> {
}
