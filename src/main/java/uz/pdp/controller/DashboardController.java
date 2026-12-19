package uz.pdp.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import uz.pdp.dto.response.ApiResponse;
import uz.pdp.dto.response.DashboardResponse;
import uz.pdp.enums.RoleName;
import uz.pdp.entity.User;
import uz.pdp.security.AccessGuard;
import uz.pdp.service.DashboardService;

@RestController
@RequestMapping("/api/dashboard")
@RequiredArgsConstructor
@Tag(name = "Dashboard")
public class DashboardController {

    private final DashboardService dashboardService;
    private final AccessGuard accessGuard;

    @Operation(summary = "Joriy foydalanuvchi roliga mos dashboard")
    @GetMapping
    public ApiResponse<DashboardResponse> mine() {
        User user = accessGuard.currentUser();
        if (accessGuard.hasRole(user, RoleName.ADMIN)) {
            return ApiResponse.success(dashboardService.getAdminDashboard());
        }
        if (accessGuard.hasRole(user, RoleName.TEACHER)) {
            return ApiResponse.success(dashboardService.getTeacherDashboard(user.getId()));
        }
        return ApiResponse.success(dashboardService.getStudentDashboard(user.getId()));
    }

    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin")
    public ApiResponse<DashboardResponse> admin() {
        return ApiResponse.success(dashboardService.getAdminDashboard());
    }

    @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
    @GetMapping("/teacher/{teacherId}")
    public ApiResponse<DashboardResponse> teacher(@PathVariable Long teacherId) {
        return ApiResponse.success(dashboardService.getTeacherDashboard(teacherId));
    }

    @GetMapping("/student/{studentId}")
    public ApiResponse<DashboardResponse> student(@PathVariable Long studentId) {
        return ApiResponse.success(dashboardService.getStudentDashboard(studentId));
    }
}
