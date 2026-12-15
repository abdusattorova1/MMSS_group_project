package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.edutrack.entity.Submission;

@Component
public class SubmissionMapper {

    public Submission toEntity(Submission entity) {
        return entity;
    }

    public Submission toModel(Submission entity) {
        return entity;
    }
}
