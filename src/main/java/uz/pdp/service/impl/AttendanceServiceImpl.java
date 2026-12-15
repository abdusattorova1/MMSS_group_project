package uz.pdp.service.impl;

import org.springframework.stereotype.Service;
import uz.pdp.entity.Attendance;
import uz.pdp.repository.AttendanceRepository;
import uz.pdp.service.AttendanceService;

@Service
public class AttendanceServiceImpl
        extends AbstractCrudService<Attendance>
        implements AttendanceService {

    public AttendanceServiceImpl(AttendanceRepository repository) {
        super(repository);
    }
}
