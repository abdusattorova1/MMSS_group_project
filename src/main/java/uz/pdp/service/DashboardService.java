package uz.pdp.service;

import uz.pdp.dto.response.DashboardResponse;

public interface DashboardService {

    DashboardResponse getAdminDashboard();

    DashboardResponse getTeacherDashboard(Long teacherId);

    DashboardResponse getStudentDashboard(Long studentId);
}
