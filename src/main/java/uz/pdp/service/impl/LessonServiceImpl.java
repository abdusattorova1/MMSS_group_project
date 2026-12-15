package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.entity.Lesson;
import uz.pdp.repository.LessonRepository;
import uz.pdp.service.LessonService;

@Service
public class LessonServiceImpl
        extends AbstractCrudService<Lesson>
        implements LessonService {

    public LessonServiceImpl(LessonRepository repository) {
        super(repository);
    }
}
