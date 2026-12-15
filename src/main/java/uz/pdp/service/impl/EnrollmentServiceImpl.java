package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.edutrack.entity.Enrollment;
import uz.pdp.edutrack.repository.EnrollmentRepository;
import uz.pdp.edutrack.service.EnrollmentService;

@Service
public class EnrollmentServiceImpl
        extends AbstractCrudService<Enrollment>
        implements EnrollmentService {

    public EnrollmentServiceImpl(EnrollmentRepository repository) {
        super(repository);
    }
}
