package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.edutrack.entity.Submission;
import uz.pdp.edutrack.repository.SubmissionRepository;
import uz.pdp.edutrack.service.SubmissionService;

@Service
public class SubmissionServiceImpl
        extends AbstractCrudService<Submission>
        implements SubmissionService {

    public SubmissionServiceImpl(SubmissionRepository repository) {
        super(repository);
    }
}
