package uz.pdp.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.dto.response.DashboardResponse;
import uz.pdp.dto.response.DebtResponse;
import uz.pdp.entity.Enrollment;
import uz.pdp.entity.User;
import uz.pdp.enums.RoleName;
import uz.pdp.enums.SubmissionStatus;
import uz.pdp.exception.ResourceNotFoundException;
import uz.pdp.repository.*;
import uz.pdp.security.AccessGuard;
import uz.pdp.service.DashboardService;
import uz.pdp.service.DebtCalculator;
import uz.pdp.service.StatsCalculator;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardServiceImpl implements DashboardService {

    private final UserRepository userRepository;
    private final CourseRepository courseRepository;
    private final GroupRepository groupRepository;
    private final LessonRepository lessonRepository;
    private final AssignmentRepository assignmentRepository;
    private final PaymentRepository paymentRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final SubmissionRepository submissionRepository;
    private final StatsCalculator statsCalculator;
    private final DebtCalculator debtCalculator;
    private final AccessGuard accessGuard;

    @Override
    public DashboardResponse getAdminDashboard() {
        BigDecimal revenue = paymentRepository.sumAmountByStatuses(DebtCalculator.COUNTED_STATUSES);

        return DashboardResponse.builder()
                .role(RoleName.ADMIN.name())
                .totalUsers(userRepository.count())
                .totalStudents(userRepository.countByRolesName(RoleName.STUDENT))
                .totalTeachers(userRepository.countByRolesName(RoleName.TEACHER))
                .totalCourses(courseRepository.count())
                .totalGroups(groupRepository.countByActiveTrue())
                .totalLessons(lessonRepository.count())
                .totalAssignments(assignmentRepository.count())
                .totalPayments(paymentRepository.count())
                .totalRevenue(revenue == null ? BigDecimal.ZERO : revenue)
                .totalDebt(debtCalculator.totalDebt())
                .build();
    }

    @Override
    public DashboardResponse getTeacherDashboard(Long teacherId) {
        accessGuard.requireSelfOrAdmin(teacherId);
        User teacher = userRepository.findById(teacherId)
                .orElseThrow(() -> new ResourceNotFoundException("Teacher not found: " + teacherId));
        LocalDateTime now = LocalDateTime.now();

        return DashboardResponse.builder()
                .role(RoleName.TEACHER.name())
                .myGroups(groupRepository.countByTeacherIdAndActiveTrue(teacher.getId()))
                .myStudents(enrollmentRepository.countDistinctStudentsByTeacher(teacher.getId()))
                .myAssignments(assignmentRepository.countByGroupTeacherId(teacher.getId()))
                .pendingSubmissions(submissionRepository.countByAssignmentGroupTeacherIdAndStatusIn(
                        teacher.getId(), Set.of(SubmissionStatus.SUBMITTED, SubmissionStatus.LATE)))
                .upcomingLessons(lessonRepository.countByGroupTeacherIdAndLessonDateBetween(
                        teacher.getId(), now, now.plusDays(7)))
                .build();
    }

    @Override
    public DashboardResponse getStudentDashboard(Long studentId) {
        accessGuard.requireSelfOrAdmin(studentId);
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + studentId));

        List<Enrollment> enrollments = enrollmentRepository.findByStudentIdAndActiveTrue(studentId);
        List<Long> groupIds = enrollments.stream().map(e -> e.getGroup().getId()).toList();

        long pending = 0;
        if (!groupIds.isEmpty()) {
            pending = assignmentRepository
                    .findByGroupIdInAndDeadlineAfter(groupIds, LocalDateTime.now()).stream()
                    .filter(a -> !submissionRepository
                            .existsByAssignmentIdAndStudentId(a.getId(), studentId))
                    .count();
        }

        DebtResponse debt = debtCalculator.forStudent(student);

        return DashboardResponse.builder()
                .role(RoleName.STUDENT.name())
                .activeGroups((long) groupIds.size())
                .averageGrade(statsCalculator.averageGrade(studentId))
                .attendancePercentage(statsCalculator.overallAttendance(studentId))
                .totalExpected(debt.getExpected())
                .totalPaid(debt.getPaid())
                .debt(debt.getDebt())
                .pendingAssignments(pending)
                .build();
    }
}
