package uz.pdp.mapper;

import org.springframework.stereotype.Component;
import uz.pdp.edutrack.entity.Attendance;

@Component
public class AttendanceMapper {

    public Attendance toEntity(Attendance entity) {
        return entity;
    }

    public Attendance toModel(Attendance entity) {
        return entity;
    }
}
