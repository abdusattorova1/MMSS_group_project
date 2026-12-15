package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.entity.Enrollment;
import uz.pdp.repository.EnrollmentRepository;
import uz.pdp.service.EnrollmentService;

@Service
public class EnrollmentServiceImpl
        extends AbstractCrudService<Enrollment>
        implements EnrollmentService {

    public EnrollmentServiceImpl(EnrollmentRepository repository) {
        super(repository);
    }
}
