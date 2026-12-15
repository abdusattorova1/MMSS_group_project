package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.entity.Course;
import uz.pdp.repository.CourseRepository;
import uz.pdp.service.CourseService;

@Service
public class CourseServiceImpl
        extends AbstractCrudService<Course>
        implements CourseService {

    public CourseServiceImpl(CourseRepository repository) {
        super(repository);
    }
}
