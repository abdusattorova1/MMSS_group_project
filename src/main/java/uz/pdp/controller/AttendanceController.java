package uz.pdp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.response.ApiResponse;
import uz.pdp.dto.request.AttendanceRequest;
import uz.pdp.dto.request.BulkAttendanceRequest;
import uz.pdp.dto.response.AttendanceResponse;
import uz.pdp.dto.response.AttendanceStatsResponse;
import uz.pdp.service.AttendanceService;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@RequiredArgsConstructor
@Tag(name = "Attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    @Operation(summary = "Bitta o'quvchi davomatini belgilash/yangilash (ADMIN, TEACHER)")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PostMapping
    public ApiResponse<AttendanceResponse> mark(@Valid @RequestBody AttendanceRequest request) {
        return ApiResponse.success("Attendance saved", attendanceService.markAttendance(request));
    }

    @Operation(summary = "Butun guruh davomatini bir so'rovda belgilash (ADMIN, TEACHER)")
    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @PostMapping("/bulk")
    public ApiResponse<List<AttendanceResponse>> markBulk(@Valid @RequestBody BulkAttendanceRequest request) {
        return ApiResponse.success("Attendance saved", attendanceService.markBulk(request));
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping("/lesson/{lessonId}")
    public ApiResponse<List<AttendanceResponse>> byLesson(@PathVariable Long lessonId) {
        return ApiResponse.success(attendanceService.getByLesson(lessonId));
    }

    @GetMapping("/student/{studentId}")
    public ApiResponse<List<AttendanceResponse>> byStudent(@PathVariable Long studentId) {
        return ApiResponse.success(attendanceService.getByStudent(studentId));
    }

    @Operation(summary = "Davomat foizi: (PRESENT+LATE) / belgilangan darslar * 100")
    @GetMapping("/percentage/{studentId}/{groupId}")
    public ApiResponse<AttendanceStatsResponse> percentage(@PathVariable Long studentId,
                                                           @PathVariable Long groupId) {
        return ApiResponse.success(attendanceService.calculatePercentage(studentId, groupId));
    }
}
