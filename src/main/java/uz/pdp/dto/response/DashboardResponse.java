package uz.pdp.dto.response;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DashboardResponse {

    private Long totalUsers;

    private Long totalStudents;

    private Long totalTeachers;

    private Long totalCourses;

    private Long totalGroups;

    private Long totalLessons;

    private Long totalAssignments;

    private Long totalPayments;

    private Double totalRevenue;

    private Double totalDebt;
}
