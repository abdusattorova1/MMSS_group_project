package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.edutrack.entity.Attendance;
import uz.pdp.edutrack.repository.AttendanceRepository;
import uz.pdp.edutrack.service.AttendanceService;

@Service
public class AttendanceServiceImpl
        extends AbstractCrudService<Attendance>
        implements AttendanceService {

    public AttendanceServiceImpl(AttendanceRepository repository) {
        super(repository);
    }
}
