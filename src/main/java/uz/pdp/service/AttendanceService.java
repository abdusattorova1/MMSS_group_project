package uz.pdp.service;

import uz.pdp.dto.request.AttendanceRequest;
import uz.pdp.dto.request.BulkAttendanceRequest;
import uz.pdp.dto.response.AttendanceResponse;
import uz.pdp.dto.response.AttendanceStatsResponse;

import java.util.List;

public interface AttendanceService {

    AttendanceResponse markAttendance(AttendanceRequest request);

    List<AttendanceResponse> markBulk(BulkAttendanceRequest request);

    List<AttendanceResponse> getByLesson(Long lessonId);

    List<AttendanceResponse> getByStudent(Long studentId);

    AttendanceStatsResponse calculatePercentage(Long studentId, Long groupId);
}
