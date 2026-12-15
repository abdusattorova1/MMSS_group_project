package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.edutrack.entity.Course;
import uz.pdp.edutrack.repository.CourseRepository;
import uz.pdp.edutrack.service.CourseService;

@Service
public class CourseServiceImpl
        extends AbstractCrudService<Course>
        implements CourseService {

    public CourseServiceImpl(CourseRepository repository) {
        super(repository);
    }
}
