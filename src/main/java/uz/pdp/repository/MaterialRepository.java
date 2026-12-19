package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.entity.Material;

import java.util.List;

public interface MaterialRepository
        extends JpaRepository<Material, Long> {

    List<Material> findByGroupIdOrderByCreatedAtDesc(Long groupId);
}
