package uz.pdp.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.dto.request.EnrollmentRequest;
import uz.pdp.dto.response.EnrollmentResponse;
import uz.pdp.entity.Enrollment;
import uz.pdp.entity.Group;
import uz.pdp.entity.User;
import uz.pdp.enums.RoleName;
import uz.pdp.exception.BadRequestException;
import uz.pdp.exception.ConflictException;
import uz.pdp.exception.ResourceNotFoundException;
import uz.pdp.mapper.EnrollmentMapper;
import uz.pdp.repository.EnrollmentRepository;
import uz.pdp.repository.GroupRepository;
import uz.pdp.repository.UserRepository;
import uz.pdp.security.AccessGuard;
import uz.pdp.service.EnrollmentService;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final UserRepository userRepository;
    private final GroupRepository groupRepository;
    private final EnrollmentMapper enrollmentMapper;
    private final AccessGuard accessGuard;

    @Override
    public EnrollmentResponse enrollStudent(EnrollmentRequest request) {
        User student = userRepository.findById(request.getStudentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Student not found: " + request.getStudentId()));
        if (!accessGuard.hasRole(student, RoleName.STUDENT)) {
            throw new BadRequestException("User " + student.getId() + " is not a student");
        }
        if (!student.isEnabled()) {
            throw new BadRequestException("Student account is disabled");
        }

        // Sig'imni tekshirishda poyga holati bo'lmasligi uchun guruh qatorini bloklaymiz
        Group group = groupRepository.findByIdForUpdate(request.getGroupId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Group not found: " + request.getGroupId()));
        if (!group.isActive()) {
            throw new BadRequestException("Group is not active");
        }

        Enrollment existing = enrollmentRepository
                .findByStudentIdAndGroupId(student.getId(), group.getId())
                .orElse(null);
        if (existing != null && existing.isActive()) {
            throw new ConflictException("Student is already enrolled in this group");
        }

        long current = enrollmentRepository.countByGroupIdAndActiveTrue(group.getId());
        if (current >= group.getMaxStudents()) {
            throw new ConflictException(
                    "Group is full (max " + group.getMaxStudents() + " students)");
        }

        Enrollment enrollment = existing != null ? existing : Enrollment.builder()
                .student(student)
                .group(group)
                .build();
        enrollment.setEnrollmentDate(LocalDate.now());
        enrollment.setActive(true);

        return enrollmentMapper.toResponse(enrollmentRepository.save(enrollment));
    }

    @Override
    @Transactional(readOnly = true)
    public List<EnrollmentResponse> getStudentsByGroup(Long groupId) {
        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new ResourceNotFoundException("Group not found: " + groupId));
        accessGuard.requireGroupStaff(group);

        return enrollmentRepository.findByGroupIdAndActiveTrue(groupId)
                .stream().map(enrollmentMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<EnrollmentResponse> getGroupsByStudent(Long studentId) {
        accessGuard.requireStudentAccess(studentId);

        return enrollmentRepository.findByStudentIdAndActiveTrue(studentId)
                .stream().map(enrollmentMapper::toResponse).toList();
    }

    @Override
    public void removeStudent(Long id) {
        Enrollment enrollment = enrollmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Enrollment not found: " + id));
        // soft delete: unique(student, group) cheklovi va tarix saqlanadi
        enrollment.setActive(false);
        enrollmentRepository.save(enrollment);
    }
}
