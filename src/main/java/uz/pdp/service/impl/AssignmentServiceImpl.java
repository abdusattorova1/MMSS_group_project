package uz.pdp.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.pdp.dto.request.AssignmentRequest;
import uz.pdp.dto.response.AssignmentResponse;
import uz.pdp.entity.Assignment;
import uz.pdp.entity.Group;
import uz.pdp.exception.BadRequestException;
import uz.pdp.exception.ConflictException;
import uz.pdp.exception.ResourceNotFoundException;
import uz.pdp.mapper.AssignmentMapper;
import uz.pdp.repository.AssignmentRepository;
import uz.pdp.repository.GradeRepository;
import uz.pdp.repository.GroupRepository;
import uz.pdp.repository.SubmissionRepository;
import uz.pdp.security.AccessGuard;
import uz.pdp.service.AssignmentService;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AssignmentServiceImpl implements AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final GroupRepository groupRepository;
    private final SubmissionRepository submissionRepository;
    private final GradeRepository gradeRepository;
    private final AssignmentMapper assignmentMapper;
    private final AccessGuard accessGuard;

    @Override
    public AssignmentResponse createAssignment(AssignmentRequest request) {
        Group group = findGroup(request.getGroupId());
        accessGuard.requireGroupStaff(group);

        Assignment assignment = Assignment.builder()
                .title(request.getTitle().trim())
                .description(request.getDescription())
                .group(group)
                .teacher(accessGuard.currentUserRef())
                .deadline(request.getDeadline())
                .build();

        return assignmentMapper.toResponse(assignmentRepository.save(assignment));
    }

    @Override
    @Transactional(readOnly = true)
    public AssignmentResponse getAssignmentById(Long id) {
        Assignment assignment = findAssignment(id);
        accessGuard.requireGroupAccess(assignment.getGroup());
        return assignmentMapper.toResponse(assignment);
    }

    @Override
    @Transactional(readOnly = true)
    public List<AssignmentResponse> getByGroup(Long groupId) {
        accessGuard.requireGroupAccess(findGroup(groupId));
        return assignmentRepository.findByGroupIdOrderByDeadlineAsc(groupId)
                .stream().map(assignmentMapper::toResponse).toList();
    }

    @Override
    public AssignmentResponse updateAssignment(Long id, AssignmentRequest request) {
        Assignment assignment = findAssignment(id);
        accessGuard.requireGroupStaff(assignment.getGroup());

        if (!assignment.getGroup().getId().equals(request.getGroupId())) {
            throw new BadRequestException("Assignment's group cannot be changed");
        }

        assignment.setTitle(request.getTitle().trim());
        assignment.setDescription(request.getDescription());
        assignment.setDeadline(request.getDeadline());

        return assignmentMapper.toResponse(assignmentRepository.save(assignment));
    }

    @Override
    public void deleteAssignment(Long id) {
        Assignment assignment = findAssignment(id);
        accessGuard.requireGroupStaff(assignment.getGroup());

        if (submissionRepository.existsByAssignmentId(id)) {
            throw new ConflictException("Assignment already has submissions and cannot be deleted");
        }

        gradeRepository.deleteByAssignmentId(id);
        assignmentRepository.delete(assignment);
    }

    private Assignment findAssignment(Long id) {
        return assignmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found: " + id));
    }

    private Group findGroup(Long id) {
        return groupRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Group not found: " + id));
    }
}
