package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.entity.Material;
import uz.pdp.repository.MaterialRepository;
import uz.pdp.service.MaterialService;

@Service
public class MaterialServiceImpl
        extends AbstractCrudService<Material>
        implements MaterialService {

    public MaterialServiceImpl(MaterialRepository repository) {
        super(repository);
    }
}