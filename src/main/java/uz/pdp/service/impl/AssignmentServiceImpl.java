package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.edutrack.entity.Assignment;
import uz.pdp.edutrack.repository.AssignmentRepository;
import uz.pdp.edutrack.service.AssignmentService;

@Service
public class AssignmentServiceImpl
        extends AbstractCrudService<Assignment>
        implements AssignmentService {

    public AssignmentServiceImpl(AssignmentRepository repository) {
        super(repository);
    }
}
