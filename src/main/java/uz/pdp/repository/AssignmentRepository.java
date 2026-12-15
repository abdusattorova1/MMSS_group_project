package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.entity.Assignment;

public interface AssignmentRepository
        extends JpaRepository<Assignment, Long> {
}