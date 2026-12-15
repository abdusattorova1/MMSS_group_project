package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.edutrack.entity.Grade;
import uz.pdp.edutrack.repository.GradeRepository;
import uz.pdp.edutrack.service.GradeService;

@Service
public class GradeServiceImpl
        extends AbstractCrudService<Grade>
        implements GradeService {

    public GradeServiceImpl(GradeRepository repository) {
        super(repository);
    }
}
