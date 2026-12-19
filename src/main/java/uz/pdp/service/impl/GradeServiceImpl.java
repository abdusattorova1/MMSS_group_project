package uz.pdp.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.dto.request.GradeRequest;
import uz.pdp.dto.request.GradeUpdateRequest;
import uz.pdp.dto.response.GradeResponse;
import uz.pdp.entity.Assignment;
import uz.pdp.entity.Grade;
import uz.pdp.entity.Group;
import uz.pdp.entity.User;
import uz.pdp.enums.GradeType;
import uz.pdp.enums.SubmissionStatus;
import uz.pdp.exception.BadRequestException;
import uz.pdp.exception.ResourceNotFoundException;
import uz.pdp.mapper.GradeMapper;
import uz.pdp.repository.*;
import uz.pdp.security.AccessGuard;
import uz.pdp.service.GradeService;
import uz.pdp.service.StatsCalculator;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class GradeServiceImpl implements GradeService {

    private final GradeRepository gradeRepository;
    private final UserRepository userRepository;
    private final AssignmentRepository assignmentRepository;
    private final GroupRepository groupRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final SubmissionRepository submissionRepository;
    private final GradeMapper gradeMapper;
    private final StatsCalculator statsCalculator;
    private final AccessGuard accessGuard;

    @Override
    public GradeResponse createGrade(GradeRequest request) {
        User student = userRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found: " + request.getStudentId()));
        User teacher = accessGuard.currentUserRef();
        GradeType type = request.getType() == null ? GradeType.ASSIGNMENT : request.getType();

        Grade grade;
        if (type == GradeType.ASSIGNMENT) {
            grade = gradeForAssignment(request, student);
        } else {
            grade = gradeForExam(request, student);
        }

        grade.setScore(request.getScore());
        grade.setFeedback(request.getFeedback());
        grade.setTeacher(teacher);
        grade.setGradedAt(LocalDateTime.now());

        Grade saved = gradeRepository.save(grade);

        if (type == GradeType.ASSIGNMENT) {
            submissionRepository
                    .findByAssignmentIdAndStudentId(saved.getAssignment().getId(), student.getId())
                    .ifPresent(s -> {
                        s.setStatus(SubmissionStatus.REVIEWED);
                        submissionRepository.save(s);
                    });
        }

        return gradeMapper.toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GradeResponse> getByStudent(Long studentId) {
        accessGuard.requireStudentAccess(studentId);

        return gradeRepository.findByStudentIdOrderByGradedAtDesc(studentId)
                .stream().map(gradeMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public Double calculateAverage(Long studentId) {
        accessGuard.requireStudentAccess(studentId);
        return statsCalculator.averageGrade(studentId);
    }

    @Override
    public GradeResponse updateGrade(Long id, GradeUpdateRequest request) {
        Grade grade = findGrade(id);
        accessGuard.requireGroupStaff(grade.getGroup());

        grade.setScore(request.getScore());
        grade.setFeedback(request.getFeedback());
        grade.setTeacher(accessGuard.currentUserRef());
        grade.setGradedAt(LocalDateTime.now());

        return gradeMapper.toResponse(gradeRepository.save(grade));
    }

    @Override
    public void deleteGrade(Long id) {
        Grade grade = findGrade(id);
        accessGuard.requireGroupStaff(grade.getGroup());
        gradeRepository.delete(grade);
    }

    /** Vazifa bahosi: (o'quvchi, vazifa) juftligi uchun bitta baho; qayta qo'yilsa yangilanadi. */
    private Grade gradeForAssignment(GradeRequest request, User student) {
        if (request.getAssignmentId() == null) {
            throw new BadRequestException("assignmentId is required for ASSIGNMENT grades");
        }
        Assignment assignment = assignmentRepository.findById(request.getAssignmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Assignment not found: " + request.getAssignmentId()));
        Group group = assignment.getGroup();

        accessGuard.requireGroupStaff(group);
        requireEnrolled(student, group);

        return gradeRepository
                .findByStudentIdAndAssignmentId(student.getId(), assignment.getId())
                .orElseGet(() -> Grade.builder()
                        .student(student)
                        .assignment(assignment)
                        .group(group)
                        .type(GradeType.ASSIGNMENT)
                        .build());
    }

    private Grade gradeForExam(GradeRequest request, User student) {
        if (request.getGroupId() == null) {
            throw new BadRequestException("groupId is required for EXAM grades");
        }
        Group group = groupRepository.findById(request.getGroupId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Group not found: " + request.getGroupId()));

        accessGuard.requireGroupStaff(group);
        requireEnrolled(student, group);

        String title = request.getTitle() == null || request.getTitle().isBlank()
                ? "Exam" : request.getTitle().trim();

        return Grade.builder()
                .student(student)
                .group(group)
                .type(GradeType.EXAM)
                .title(title)
                .build();
    }

    private void requireEnrolled(User student, Group group) {
        if (!enrollmentRepository.existsByStudentIdAndGroupIdAndActiveTrue(
                student.getId(), group.getId())) {
            throw new BadRequestException("Student is not enrolled in group " + group.getId());
        }
    }

    private Grade findGrade(Long id) {
        return gradeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Grade not found: " + id));
    }
}
