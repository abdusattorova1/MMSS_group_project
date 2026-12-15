package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.edutrack.entity.Lesson;
import uz.pdp.edutrack.repository.LessonRepository;
import uz.pdp.edutrack.service.LessonService;

@Service
public class LessonServiceImpl
        extends AbstractCrudService<Lesson>
        implements LessonService {

    public LessonServiceImpl(LessonRepository repository) {
        super(repository);
    }
}
