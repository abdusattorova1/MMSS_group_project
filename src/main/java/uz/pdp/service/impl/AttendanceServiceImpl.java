package uz.pdp.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.dto.request.AttendanceRequest;
import uz.pdp.dto.request.BulkAttendanceRequest;
import uz.pdp.dto.response.AttendanceResponse;
import uz.pdp.dto.response.AttendanceStatsResponse;
import uz.pdp.entity.Attendance;
import uz.pdp.entity.Group;
import uz.pdp.entity.Lesson;
import uz.pdp.entity.User;
import uz.pdp.enums.AttendanceStatus;
import uz.pdp.exception.BadRequestException;
import uz.pdp.exception.ResourceNotFoundException;
import uz.pdp.mapper.AttendanceMapper;
import uz.pdp.repository.AttendanceRepository;
import uz.pdp.repository.EnrollmentRepository;
import uz.pdp.repository.GroupRepository;
import uz.pdp.repository.LessonRepository;
import uz.pdp.repository.UserRepository;
import uz.pdp.security.AccessGuard;
import uz.pdp.service.AttendanceService;
import uz.pdp.service.StatsCalculator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
@Transactional
public class AttendanceServiceImpl implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final LessonRepository lessonRepository;
    private final UserRepository userRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final GroupRepository groupRepository;
    private final AttendanceMapper attendanceMapper;
    private final StatsCalculator statsCalculator;
    private final AccessGuard accessGuard;

    @Override
    public AttendanceResponse markAttendance(AttendanceRequest request) {
        Lesson lesson = findLesson(request.getLessonId());
        accessGuard.requireGroupStaff(lesson.getGroup());

        return attendanceMapper.toResponse(
                upsert(lesson, request.getStudentId(), request.getStatus(), request.getComment()));
    }

    @Override
    public List<AttendanceResponse> markBulk(BulkAttendanceRequest request) {
        Lesson lesson = findLesson(request.getLessonId());
        accessGuard.requireGroupStaff(lesson.getGroup());

        Set<Long> seen = new HashSet<>();
        for (BulkAttendanceRequest.Item item : request.getRecords()) {
            if (!seen.add(item.getStudentId())) {
                throw new BadRequestException("Duplicate student in request: " + item.getStudentId());
            }
        }

        return request.getRecords().stream()
                .map(item -> upsert(lesson, item.getStudentId(), item.getStatus(), item.getComment()))
                .map(attendanceMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AttendanceResponse> getByLesson(Long lessonId) {
        Lesson lesson = findLesson(lessonId);
        accessGuard.requireGroupStaff(lesson.getGroup());

        return attendanceRepository.findByLessonId(lessonId)
                .stream().map(attendanceMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<AttendanceResponse> getByStudent(Long studentId) {
        accessGuard.requireStudentAccess(studentId);

        return attendanceRepository.findByStudentIdOrderByLessonLessonDateDesc(studentId)
                .stream().map(attendanceMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public AttendanceStatsResponse calculatePercentage(Long studentId, Long groupId) {
        accessGuard.requireStudentAccess(studentId);

        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new ResourceNotFoundException("Group not found: " + groupId));
        return statsCalculator.attendanceStats(studentId, group.getId());
    }

    /** Bir dars + bir o'quvchi uchun bitta yozuv: mavjud bo'lsa yangilanadi. */
    private Attendance upsert(Lesson lesson, Long studentId, AttendanceStatus status, String comment) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found: " + studentId));

        if (!enrollmentRepository.existsByStudentIdAndGroupIdAndActiveTrue(
                studentId, lesson.getGroup().getId())) {
            throw new BadRequestException(
                    "Student " + studentId + " is not enrolled in this lesson's group");
        }

        Attendance attendance = attendanceRepository
                .findByLessonIdAndStudentId(lesson.getId(), studentId)
                .orElseGet(() -> Attendance.builder().lesson(lesson).student(student).build());

        attendance.setStatus(status);
        attendance.setComment(comment);

        return attendanceRepository.save(attendance);
    }

    private Lesson findLesson(Long id) {
        return lessonRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Lesson not found: " + id));
    }
}
