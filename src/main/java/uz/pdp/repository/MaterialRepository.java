package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.edutrack.entity.Material;

public interface MaterialRepository
        extends JpaRepository<Material, Long> {
}
