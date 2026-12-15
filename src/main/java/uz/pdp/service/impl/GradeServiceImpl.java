package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.entity.Grade;
import uz.pdp.repository.GradeRepository;
import uz.pdp.service.GradeService;

@Service
public class GradeServiceImpl
        extends AbstractCrudService<Grade>
        implements GradeService {

    public GradeServiceImpl(GradeRepository repository) {
        super(repository);
    }
}
