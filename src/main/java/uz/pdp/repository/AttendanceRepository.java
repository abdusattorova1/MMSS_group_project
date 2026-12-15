package uz.pdp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.pdp.edutrack.entity.Attendance;

public interface AttendanceRepository
        extends JpaRepository<Attendance, Long> {
}
