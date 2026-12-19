package uz.pdp.dto.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

/**
 * Ko'p rolli dashboard: rolga qarab faqat tegishli maydonlar to'ldiriladi (qolganlari JSON'da ko'rinmaydi).
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DashboardResponse {

    private String role;

    // ---- ADMIN ----
    private Long totalUsers;

    private Long totalStudents;

    private Long totalTeachers;

    private Long totalCourses;

    private Long totalGroups;

    private Long totalLessons;

    private Long totalAssignments;

    private Long totalPayments;

    private BigDecimal totalRevenue;

    private BigDecimal totalDebt;

    // ---- TEACHER ----
    private Long myGroups;

    private Long myStudents;

    private Long myAssignments;

    private Long pendingSubmissions;

    /** Keyingi 7 kundagi darslar soni. */
    private Long upcomingLessons;

    // ---- STUDENT ----
    private Long activeGroups;

    private Double averageGrade;

    private Double attendancePercentage;

    private BigDecimal totalExpected;

    private BigDecimal totalPaid;

    private BigDecimal debt;

    /** Muddati o'tmagan va hali topshirilmagan vazifalar soni. */
    private Long pendingAssignments;
}
