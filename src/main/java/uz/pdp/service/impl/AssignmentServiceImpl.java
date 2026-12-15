package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.entity.Assignment;
import uz.pdp.repository.AssignmentRepository;
import uz.pdp.service.AssignmentService;

@Service
public class AssignmentServiceImpl
        extends AbstractCrudService<Assignment>
        implements AssignmentService {

    public AssignmentServiceImpl(AssignmentRepository repository) {
        super(repository);
    }
}
