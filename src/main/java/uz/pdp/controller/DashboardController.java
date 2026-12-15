package uz.pdp.controller;



import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.response.DashboardResponse;
import uz.pdp.service.DashboardService;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
public class DashboardController {

    private final DashboardService dashboardService;

    @GetMapping("/admin")
    public ResponseEntity<DashboardResponse> adminDashboard() {
        return ResponseEntity.ok(
                dashboardService.getAdminDashboard());
    }

    @GetMapping("/teacher/{teacherId}")
    public ResponseEntity<DashboardResponse> teacherDashboard(
            @PathVariable Long teacherId) {
        return ResponseEntity.ok(
                dashboardService.getTeacherDashboard(teacherId));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<DashboardResponse> studentDashboard(
            @PathVariable Long studentId) {
        return ResponseEntity.ok(
                dashboardService.getStudentDashboard(studentId));
    }
}

