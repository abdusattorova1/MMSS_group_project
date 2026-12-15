package uz.pdp.service.impl;
package uz.pdp.edutrack.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.edutrack.entity.Material;
import uz.pdp.edutrack.repository.MaterialRepository;
import uz.pdp.edutrack.service.MaterialService;

@Service
public class MaterialServiceImpl
        extends AbstractCrudService<Material>
        implements MaterialService {

    public MaterialServiceImpl(MaterialRepository repository) {
        super(repository);
    }
}