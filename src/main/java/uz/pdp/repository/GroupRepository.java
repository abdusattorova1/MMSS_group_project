package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.edutrack.entity.Group;

public interface GroupRepository
        extends JpaRepository<Group, Long> {
}
