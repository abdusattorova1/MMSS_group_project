package uz.pdp.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;
import uz.pdp.dto.request.SubmissionRequest;
import uz.pdp.dto.response.SubmissionResponse;
import uz.pdp.entity.Assignment;
import uz.pdp.entity.Submission;
import uz.pdp.entity.User;
import uz.pdp.enums.RoleName;
import uz.pdp.enums.SubmissionStatus;
import uz.pdp.exception.BadRequestException;
import uz.pdp.exception.ConflictException;
import uz.pdp.exception.ForbiddenException;
import uz.pdp.exception.ResourceNotFoundException;
import uz.pdp.mapper.SubmissionMapper;
import uz.pdp.repository.AssignmentRepository;
import uz.pdp.repository.EnrollmentRepository;
import uz.pdp.repository.SubmissionRepository;
import uz.pdp.security.AccessGuard;
import uz.pdp.service.FileStorageService;
import uz.pdp.service.SubmissionService;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class SubmissionServiceImpl implements SubmissionService {

    private static final String FOLDER = "submissions";

    private final SubmissionRepository submissionRepository;
    private final AssignmentRepository assignmentRepository;
    private final EnrollmentRepository enrollmentRepository;
    private final SubmissionMapper submissionMapper;
    private final FileStorageService fileStorageService;
    private final AccessGuard accessGuard;

    @Override
    public SubmissionResponse submitAssignment(SubmissionRequest request, MultipartFile file) {
        User student = accessGuard.currentUserRef();
        Long studentId = accessGuard.currentUser().getId();

        Assignment assignment = assignmentRepository.findById(request.getAssignmentId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Assignment not found: " + request.getAssignmentId()));

        if (!enrollmentRepository.existsByStudentIdAndGroupIdAndActiveTrue(
                studentId, assignment.getGroup().getId())) {
            throw new ForbiddenException("You are not enrolled in this assignment's group");
        }

        boolean hasFile = file != null && !file.isEmpty();
        boolean hasAnswer = request.getAnswer() != null && !request.getAnswer().isBlank();
        if (!hasFile && !hasAnswer) {
            throw new BadRequestException("Provide an answer text or a file");
        }

        Submission submission = submissionRepository
                .findByAssignmentIdAndStudentId(assignment.getId(), studentId)
                .orElseGet(() -> Submission.builder()
                        .assignment(assignment)
                        .student(student)
                        .build());

        if (submission.getStatus() == SubmissionStatus.REVIEWED) {
            throw new ConflictException("This submission has already been reviewed and cannot be changed");
        }

        if (hasFile) {
            FileStorageService.StoredFile stored = fileStorageService.store(file, FOLDER);
            fileStorageService.delete(FOLDER, submission.getStoredName());
            submission.setFileName(stored.originalName());
            submission.setStoredName(stored.storedName());
        }

        LocalDateTime now = LocalDateTime.now();
        boolean late = assignment.getDeadline() != null && now.isAfter(assignment.getDeadline());

        submission.setAnswer(request.getAnswer());
        submission.setSubmittedAt(now);
        submission.setStatus(late ? SubmissionStatus.LATE : SubmissionStatus.SUBMITTED);

        return submissionMapper.toResponse(submissionRepository.save(submission));
    }

    @Override
    @Transactional(readOnly = true)
    public List<SubmissionResponse> getByAssignment(Long assignmentId) {
        Assignment assignment = assignmentRepository.findById(assignmentId)
                .orElseThrow(() -> new ResourceNotFoundException("Assignment not found: " + assignmentId));
        accessGuard.requireGroupStaff(assignment.getGroup());

        return submissionRepository.findByAssignmentIdOrderBySubmittedAtAsc(assignmentId)
                .stream().map(submissionMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<SubmissionResponse> getByStudent(Long studentId) {
        accessGuard.requireStudentAccess(studentId);

        return submissionRepository.findByStudentIdOrderBySubmittedAtDesc(studentId)
                .stream().map(submissionMapper::toResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public FileStorageService.FileContent download(Long submissionId) {
        Submission submission = submissionRepository.findById(submissionId)
                .orElseThrow(() -> new ResourceNotFoundException("Submission not found: " + submissionId));

        User current = accessGuard.currentUser();
        boolean owner = submission.getStudent().getId().equals(current.getId());
        if (!owner) {
            accessGuard.requireGroupStaff(submission.getAssignment().getGroup());
        }

        if (submission.getStoredName() == null) {
            throw new ResourceNotFoundException("This submission has no file");
        }
        return fileStorageService.load(FOLDER, submission.getStoredName(), submission.getFileName());
    }
}
