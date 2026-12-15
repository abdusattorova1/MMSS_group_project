package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.entity.Submission;
import uz.pdp.repository.SubmissionRepository;
import uz.pdp.service.SubmissionService;

@Service
public class SubmissionServiceImpl
        extends AbstractCrudService<Submission>
        implements SubmissionService {

    public SubmissionServiceImpl(SubmissionRepository repository) {
        super(repository);
    }
}
